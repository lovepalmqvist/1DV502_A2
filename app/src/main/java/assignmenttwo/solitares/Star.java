package assignmenttwo.solitares;

/**
* The class Star.
*/

public class Star {
  
  private String name;
  private int avgRadiusInKm;

  public Star(String name, int avgRadiusInKm) {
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
    if (radius < 16700) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km");
    }
    this.avgRadiusInKm = radius;
  }

  public String toString() {
    return "Star: " + name + ", average radius " + avgRadiusInKm + "km";
  }
}
