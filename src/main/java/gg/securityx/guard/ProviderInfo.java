package gg.securityx.guard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * A provider that Guard SecurityX uses (or used) for anti-VPN detection.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public final class ProviderInfo {

  @JsonProperty("id")
  private final String id;

  private final String name;

  private final String category;

  @JsonProperty("enabled")
  private final boolean enabled;

  @JsonProperty("sources")
  private final List<SourceInfo> sources;

  public ProviderInfo(String id, String name, String category, boolean enabled, List<SourceInfo> sources) {
    this.id = id;
    this.name = name;
    this.category = category;
    this.enabled = enabled;
    this.sources = sources;
  }

  public String getId() { return id; }
  public String getName() { return name; }
  public String getCategory() { return category; }
  public boolean isEnabled() { return enabled; }
  public List<SourceInfo> getSources() { return sources; }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof ProviderInfo)) return false;
    ProviderInfo that = (ProviderInfo) o;
    return java.util.Objects.equals(id, that.id)
        && java.util.Objects.equals(name, that.name)
        && java.util.Objects.equals(category, that.category)
        && enabled == that.enabled
        && java.util.Objects.equals(sources, that.sources);
  }

  @Override
  public int hashCode() {
    return java.util.Objects.hash(id, name, category, enabled, sources);
  }

  @Override
  public String toString() {
    return "ProviderInfo{id=" + id + ", name=" + name + ", category=" + category + ", enabled=" + enabled + ", sources=" + sources + "}";
  }
}
