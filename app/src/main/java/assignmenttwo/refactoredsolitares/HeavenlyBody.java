package assignmenttwo.refactoredsolitares;

/**
 * The class HeavenlyBody.
 */

abstract class HeavenlyBody {
  
  private String name;
  private int avgRadiusInKm;

  /**
   * Sets values for name and avgRadiusInKm.
   */

  protected HeavenlyBody(String name, int avgRadiusInKm) {
    setName(name);
    setAvgRadiusInKm(avgRadiusInKm);
  }

  /**
   * Returns name.
   */

  public String getName() {
    return name;
  }

  /**
   * Checks if name is null or empty. Throws exception if true.
   */

  private void setName(String newName) {
    if (newName == null || newName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be null or empty");
    }
    this.name = newName;
  }

  /**
   * Returns the average radius in km.
   */

  public int getAvgRadiusInKm() {
    return avgRadiusInKm;
  }

  /**
   * Checks if value for avgRadiusInKm is within accepted range by calling checkAvgRadiusInKm.
   */

  private void setAvgRadiusInKm(int radius) {
    checkAvgRadiusInKm(radius);
    this.avgRadiusInKm = radius;
  }

  /**
   * Self explanatory.
   */

  protected abstract void checkAvgRadiusInKm(int radius);

  /**
   * Converts to a string and returns it.
   */

  public String toString() {
    return name + ", average radius " + avgRadiusInKm + "km";
  }
}
