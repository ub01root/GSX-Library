package gg.securityx.guard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A single provider hit: which provider matched which category for an IP.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ProviderHit {

  @JsonProperty("provider_id")
  private final String providerId;

  @JsonProperty("category")
  private final String category;

  @JsonProperty("match")
  private final String match;

  public ProviderHit(String providerId, String category, String match) {
    this.providerId = providerId;
    this.category = category;
    this.match = match;
  }

  public String getProviderId() { return providerId; }
  public String getCategory() { return category; }
  public String getMatch() { return match; }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof ProviderHit)) return false;
    ProviderHit that = (ProviderHit) o;
    return java.util.Objects.equals(providerId, that.providerId)
        && java.util.Objects.equals(category, that.category)
        && java.util.Objects.equals(match, that.match);
  }

  @Override
  public int hashCode() {
    return java.util.Objects.hash(providerId, category, match);
  }

  @Override
  public String toString() {
    return "ProviderHit{providerId=" + providerId + ", category=" + category + ", match=" + match + "}";
  }
}
