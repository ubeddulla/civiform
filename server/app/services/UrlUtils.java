package services;

import java.net.URI;

/** Contains helpers related to parsing and validating URLs. */
public final class UrlUtils {
  private UrlUtils() {}

  public static String checkIsRelativeUrl(String value) {
    if (value.isBlank()) {
      return value;
    }
    // Browsers treat backslashes in the authority component the same as forward slashes, so
    // normalize them before inspecting the prefix.
    String normalized = value.replace('\\', '/');
    // A leading "//" is a scheme-relative URL (e.g. "//evil.com") that navigates to another host
    // even though URI.isAbsolute() reports false for it because it carries no scheme.
    boolean schemeRelative = normalized.startsWith("//");
    boolean absolute;
    try {
      absolute = URI.create(value).isAbsolute();
    } catch (IllegalArgumentException e) {
      throw new RuntimeException("Invalid URL. Only relative URLs are allowed.");
    }
    if (absolute || schemeRelative) {
      throw new RuntimeException("Invalid absolute URL. Only relative URLs are allowed.");
    }
    return value;
  }
}
