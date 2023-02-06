package assignmenttwo.refactoredsolitares;

public class Planet extends HeavenlyBody {

  public Planet(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  void checkAvgRadiusInKm(int radius) {
    if (radius < 2000 || radius > 200000) {
      throw new IllegalArgumentException("Planet cannot be smaller than 2000km and not larger than 200000km");
    }
  }

  public String toString() {
    return "Planet: " + super.toString();
  }
}
