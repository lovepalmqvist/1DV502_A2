package assignmenttwo.refactoredsolitares;

public class Moon extends HeavenlyBody {

  public Moon(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  void checkAvgRadiusInKm(int radius) {
    if (radius < 6 || radius > 10000) {
      throw new IllegalArgumentException("Moon cannot be smaller than 6km and not larger than 10000km");
    }
  }

  public String toString() {
    return "Moon: " + super.toString();
  }
}