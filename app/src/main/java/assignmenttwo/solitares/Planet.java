package assignmenttwo.solitares;

/**
 * The class Planet.
 */

public class Planet {
  
  private String name;
  private int avgRadiusInKm;

  public Planet(String name, int avgRadiusInKm) {
    setName(name);
    setAvgRadiusInKm(avgRadiusInKm);
  }

  public String getName() {
    return name;
  }

  private void setName(String newName) {
    if (newName == null || newName.isEmpty()) {
      throw new IllegalArgumentException("Name must not be null or empty");
    }
    this.name = newName;
  }

  public int getAvgRadiusInKm() {
    return avgRadiusInKm;
  }

  private void setAvgRadiusInKm(int radius) {
    if (radius < 2000 || radius > 200000) {
      throw new IllegalArgumentException(
        "Planet cannot be smaller than 2000km and not larger than 200000km");
    }
    this.avgRadiusInKm = radius;
  }

  public String toString() {
    return "Planet: " + name + ", average radius " + avgRadiusInKm + "km";
  }
}

