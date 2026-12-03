package gg.securityx.guard;

/**
 * Thrown when the developer API key is unknown, revoked or suspended.
 */
public final class InvalidApiKeyException extends GuardSecurityXException {

  public InvalidApiKeyException(String message) {
    super(message);
  }
}
