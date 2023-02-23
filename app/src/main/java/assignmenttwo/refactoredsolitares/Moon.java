package assignmenttwo.refactoredsolitares;

/**
 * The class Moon.
 */

public class Moon extends HeavenlyBody {

  /**
   * Sets values for name and avgRadiusInKm.
   */

  public Moon(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  /**
   * Checks if value for avgRadiusInKm is within accepted range.
   */

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 6 || radius > 10000) {
      throw new IllegalArgumentException(
        "Moon cannot be smaller than 6km and not larger than 10000km");
    }
  }

  /**
   * Converts to string and returns.
   */

  public String toString() {
    return "Moon: " + super.toString();
  }
}