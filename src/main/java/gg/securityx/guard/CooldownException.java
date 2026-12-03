package gg.securityx.guard;

/**
 * Thrown when the per-key cooldown (10s) is still active for the caller.
 */
public final class CooldownException extends GuardSecurityXException {

  private final int retryAfterSeconds;

  public CooldownException(String message, int retryAfterSeconds) {
    super(message);
    this.retryAfterSeconds = retryAfterSeconds;
  }

  public int getRetryAfterSeconds() {
    return retryAfterSeconds;
  }
}
