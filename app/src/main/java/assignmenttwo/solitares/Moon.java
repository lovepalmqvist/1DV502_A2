package assignmenttwo.solitares;

/**
 * The class Moon.
 */

public class Moon {
  
  private String name;
  private int avgRadiusInKm;

  public Moon(String name, int avgRadiusInKm) {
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
    if (radius < 6 || radius > 10000) {
      throw new IllegalArgumentException(
        "Moon cannot be smaller than 6km and not larger than 10000km");
    }
    this.avgRadiusInKm = radius;
  }

  public String toString() {
    return "Moon: " + name + ", average radius " + avgRadiusInKm + "km";
  }
}
