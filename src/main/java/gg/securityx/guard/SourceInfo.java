package gg.securityx.guard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * A data source behind a provider (e.g. a VPN vendor feed or an open list).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class SourceInfo {

  @JsonProperty("url")
  private final String url;

  @JsonProperty("format")
  private final String format;

  public SourceInfo(String url, String format) {
    this.url = url;
    this.format = format;
  }

  public String getUrl() { return url; }
  public String getFormat() { return format; }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof SourceInfo)) return false;
    SourceInfo that = (SourceInfo) o;
    return java.util.Objects.equals(url, that.url) && java.util.Objects.equals(format, that.format);
  }

  @Override
  public int hashCode() {
    return java.util.Objects.hash(url, format);
  }

  @Override
  public String toString() {
    return "SourceInfo{url=" + url + ", format=" + format + "}";
  }
}
