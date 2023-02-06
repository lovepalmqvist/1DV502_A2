package assignmenttwo.refactoredsolitares;

public class Star extends HeavenlyBody {

  public Star(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
  }

  void checkAvgRadiusInKm(int radius) {
    if (radius < 16700) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km");
    }
  }

  public String toString() {
    return "Star: " + super.toString();
  }
}
