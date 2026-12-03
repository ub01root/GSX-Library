package gg.securityx.guard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Verdict of a single Guard SecurityX check.
 *
 * Mirrors the JSON returned by <code>GET /v1/check</code>:
 *
 * <pre>{@code
 * {
 *   "ip": "1.1.1.1",
 *   "version": 4,
 *   "vpn": false,
 *   "proxy": false,
 *   "abuse": false,
 *   "tor": false,
 *   "hosting": false,
 *   "flags": [],
 *   "providers": []
 * }
 * }</pre>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class CheckResponse {

  @JsonProperty("ip")
  private final String ip;

  @JsonProperty("version")
  private final Integer version;

  @JsonProperty("vpn")
  private final Boolean vpn;

  @JsonProperty("proxy")
  private final Boolean proxy;

  @JsonProperty("abuse")
  private final Boolean abuse;

  @JsonProperty("tor")
  private final Boolean tor;

  @JsonProperty("hosting")
  private final Boolean hosting;

  @JsonProperty("flags")
  private final java.util.List<String> flags;

  @JsonProperty("providers")
  private final java.util.List<ProviderHit> providers;

  public CheckResponse(String ip, Integer version, Boolean vpn, Boolean proxy, Boolean abuse, Boolean tor, Boolean hosting, java.util.List<String> flags, java.util.List<ProviderHit> providers) {
    this.ip = ip;
    this.version = version;
    this.vpn = vpn;
    this.proxy = proxy;
    this.abuse = abuse;
    this.tor = tor;
    this.hosting = hosting;
    this.flags = flags;
    this.providers = providers;
  }

  public String getIp() { return ip; }
  public Integer getVersion() { return version; }
  public Boolean getVpn() { return vpn; }
  public Boolean getProxy() { return proxy; }
  public Boolean getAbuse() { return abuse; }
  public Boolean getTor() { return tor; }
  public Boolean getHosting() { return hosting; }
  public java.util.List<String> getFlags() { return flags; }
  public java.util.List<ProviderHit> getProviders() { return providers; }

  /** True when no anti-VPN category matched. */
  public boolean isClean() {
    return flags == null || flags.isEmpty();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof CheckResponse)) return false;
    CheckResponse that = (CheckResponse) o;
    return java.util.Objects.equals(ip, that.ip)
        && java.util.Objects.equals(version, that.version)
        && java.util.Objects.equals(vpn, that.vpn)
        && java.util.Objects.equals(proxy, that.proxy)
        && java.util.Objects.equals(abuse, that.abuse)
        && java.util.Objects.equals(tor, that.tor)
        && java.util.Objects.equals(hosting, that.hosting)
        && java.util.Objects.equals(flags, that.flags)
        && java.util.Objects.equals(providers, that.providers);
  }

  @Override
  public int hashCode() {
    return java.util.Objects.hash(ip, version, vpn, proxy, abuse, tor, hosting, flags, providers);
  }

  @Override
  public String toString() {
    return "CheckResponse{ip=" + ip + ", version=" + version + ", vpn=" + vpn + ", proxy=" + proxy
        + ", abuse=" + abuse + ", tor=" + tor + ", hosting=" + hosting + ", flags=" + flags + ", providers=" + providers + "}";
  }
}
