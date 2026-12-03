package gg.securityx.guard;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Guard SecurityX anti-VPN client.
 *
 * <p>Java client for the Guard SecurityX check API
 * (<a href="https://guard.securityx.sbs">https://guard.securityx.sbs</a>).</p>
 *
 * <p>Usage:</p>
 * <pre>{@code
 * GuardSecurityX guard = new GuardSecurityX("gx_your-developer-key");
 * CheckResponse res = guard.check("1.1.1.1");
 * List<ProviderInfo> providers = guard.listProviders();
 * }</pre>
 *
 * <p>Requests carry {@code Authorization: Bearer <apiKey>} when a key is set.
 * The platform answers <code>429 cooldown_active</code> when the per-key 10s
 * cooldown is still active; that surfaces as a {@link CooldownException}.</p>
 */
public final class GuardSecurityX {

  public static final String DEFAULT_BASE_URL = "https://guard.securityx.sbs";

  private static final ObjectMapper MAPPER = new ObjectMapper();

  private final String baseUrl;
  private final String apiKey;
  private final int timeoutMs;
  private final HttpClient client;

  public GuardSecurityX(String apiKey) {
    this(DEFAULT_BASE_URL, apiKey, 30_000);
  }

  public GuardSecurityX(String baseUrl, String apiKey, int timeoutMs) {
    this.baseUrl = baseUrl;
    this.apiKey = apiKey;
    this.timeoutMs = timeoutMs;
    this.client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build();
  }

  /** Checks a single IP. Full request: providers are included in the answer. */
  public CheckResponse check(String ip) throws Exception {
    return check(ip, true);
  }

  /**
   * Checks a single IP.
   *
   * @param ip             IPv4 or IPv6 address to check.
   * @param includeProviders true → append {@code providers[]} with per-match detail.
   * @throws CooldownException      when the per-key 10s cooldown is active.
   * @throws InvalidApiKeyException when the developer API key is unknown/revoked/suspended.
   */
  public CheckResponse check(String ip, boolean includeProviders) throws Exception {
    String query = "ip=" + URLEncoder.encode(ip, StandardCharsets.UTF_8) + "&all=" + (includeProviders ? "true" : "false");
    HttpRequest.Builder builder = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/v1/check?" + query))
        .timeout(Duration.ofMillis(timeoutMs))
        .header("Accept", "application/json")
        .header("User-Agent", "GuardSecurityX-Java/1.0");
    if (apiKey != null && !apiKey.trim().isEmpty()) {
      builder.header("Authorization", "Bearer " + apiKey.trim());
    }
    HttpResponse<String> response = client.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    if (response.statusCode() == 429) {
      int retryAfter = 10;
      try {
        retryAfter = (int) Math.max(1L, MAPPER.readTree(response.body()).path("retry_after").asLong());
      } catch (Exception ignored) {
        // keep the default
      }
      throw new CooldownException("cooldown_active: retry in " + retryAfter + "s", retryAfter);
    }
    if (response.statusCode() == 401) {
      throw new InvalidApiKeyException("invalid_api_key");
    }
    if (response.statusCode() == 403) {
      throw new InvalidApiKeyException("api_key_state");
    }
    return MAPPER.readValue(response.body(), CheckResponse.class);
  }

  /** Lists the public provider catalogue used by the check engine. */
  public List<ProviderInfo> listProviders() throws Exception {
    HttpRequest.Builder builder = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/v1/check/providers"))
        .timeout(Duration.ofMillis(timeoutMs))
        .header("Accept", "application/json")
        .header("User-Agent", "GuardSecurityX-Java/1.0");
    if (apiKey != null && !apiKey.trim().isEmpty()) {
      builder.header("Authorization", "Bearer " + apiKey.trim());
    }
    HttpResponse<String> response = client.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    JsonNode root = MAPPER.readTree(response.body());
    List<ProviderInfo> out = new ArrayList<>();
    for (JsonNode node : root.path("providers")) {
      out.add(MAPPER.treeToValue(node, ProviderInfo.class));
    }
    return out;
  }

  public String getBaseUrl() { return baseUrl; }
  public String getApiKey() { return apiKey; }
  public int getTimeoutMs() { return timeoutMs; }
}
