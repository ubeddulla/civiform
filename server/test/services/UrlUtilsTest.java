package services;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(JUnitParamsRunner.class)
public class UrlUtilsTest {

  @Test
  public void checkIsRelativeUrl_allowsBlank() {
    assertEquals("", UrlUtils.checkIsRelativeUrl(""));
  }

  @Test
  @Parameters({"/", "/programs", "/applicants/1/edit?key=value", "relative/path"})
  public void checkIsRelativeUrl_allowsRelativeUrls(String value) {
    assertEquals(value, UrlUtils.checkIsRelativeUrl(value));
  }

  @Test
  @Parameters({
    "https://evil.com",
    "//evil.com",
    "///evil.com",
    "//evil.com/path?x=1",
    "\\\\evil.com",
    "/\\evil.com",
    "javascript:alert(1)"
  })
  public void checkIsRelativeUrl_rejectsOffSiteUrls(String value) {
    assertThrows(RuntimeException.class, () -> UrlUtils.checkIsRelativeUrl(value));
  }
}
