package assignmenttwo.refactoredsolitares;

/**
 * The class Star.
 */

public class Star extends HeavenlyBody {

  /**
   * Sets values for name and avgRadiusInKm.
   */

  public Star(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  /**
   * Checks if value for avgRadiusInKm is within accepted range.
   */

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 16700) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km");
    }
  }

  /**
   * Converts to string and returns.
   */

  public String toString() {
    return "Star: " + super.toString();
  }
}
