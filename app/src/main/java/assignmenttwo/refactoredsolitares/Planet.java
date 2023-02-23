package assignmenttwo.refactoredsolitares;

/**
 * The class Planet.
 */

public class Planet extends HeavenlyBody {

  /**
   * Sets values for name and avgRadiusInKm.
   */

  public Planet(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  /**
   * Checks if value for avgRadiusInKm is within accepted range.
   */

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 2000 || radius > 200000) {
      throw new IllegalArgumentException(
        "Planet cannot be smaller than 2000km and not larger than 200000km");
    }
  }

  /**
   * Converts to string and returns.
   */

  public String toString() {
    return "Planet: " + super.toString();
  }
}
