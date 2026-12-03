# Guard SecurityX API (Java client)

[![JitPack](https://img.shields.io/badge/JitPack-gh-181717?style=flat-square)](https://jitpack.io) [![](https://jitpack.io/v/ub01root/GSX-Library.svg)](https://jitpack.io/#ub01root/GSX-Library)


Java client for the [Guard SecurityX](https://guard.securityx.sbs) anti-VPN check API
(System Anti-VPN Global).

- Check engine: `GET /v1/check`
- Public provider catalogue: `GET /v1/check/providers`

## Install (JitPack)

```xml
<repositories>
  <repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
  </repository>
</repositories>

<dependency>
  <groupId>gg.securityx</groupId>
  <artifactId>securityx-guard-api</artifactId>
  <version>1.0.0</version>
</dependency>
```

Gradle:

```kotlin
implementation("gg.securityx:securityx-guard-api:1.0.0")
```

## Usage

```java
import gg.securityx.guard.*;

GuardSecurityX guard = new GuardSecurityX("gx_your-developer-key");

CheckResponse response = guard.check("1.1.1.1");
if (response.getFlags() != null && !response.getFlags().isEmpty()) {
  System.out.println("blocked: " + response.getFlags());
}

List<ProviderInfo> providers = guard.listProviders();
```

## Behaviour

- `check(ip)` sends `GET {baseUrl}/v1/check?ip=...&all=true` with
  `Authorization: Bearer <apiKey>` when a key is set.
- Per-key cooldown: the platform enforces **10 seconds per API key** per full
  check to protect the CPU of external provider enrichment. When exceeded the
  API answers `429` with `retry_after`; the client throws a `CooldownException`
  carrying `retryAfterSeconds`.
- Unknown / revoked / suspended keys throw `InvalidApiKeyException` (`401` / `403`).
- `listProviders()` fetches the public provider list used by the check engine.

## License

Guard SecurityX is a moderation / anti-VPN product. This client is provided as-is.
