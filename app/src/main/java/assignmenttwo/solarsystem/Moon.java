package assignmenttwo.solarsystem;

/**
 * .
 */

public class Moon extends HeavenlyBody {
  private double avgOrbitRadiusInKm;

  /**
   * .
   */

  public Moon(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    super(name, avgRadiusInKm);
    if (avgOrbitRadiusInKm < 60) {
      throw new IllegalArgumentException("Minimum orbit radius of a Moon is 60km");
    }
    this.avgOrbitRadiusInKm = avgOrbitRadiusInKm;
  }

  void checkAvgRadiusInKm(int radius) {
    if (radius < 6 || radius > 10000) {
      throw new IllegalArgumentException(
        "Moon cannot be smaller than 6km and not larger than 10000km");
    }
  }

  public String toString() {
    return "    Moon: " + super.toString() + ", average orbit radius "
      + getAvgOrbitRadiusInKm() + "km\n";
  }

  public double getAvgOrbitRadiusInKm() {
    return avgOrbitRadiusInKm;
  }

  /**
   * .
   */

  public int compareTo(HeavenlyBody comp) {
    int cmp = Double.compare(this.getAvgRadiusInKm(), comp.getAvgRadiusInKm());
    if (cmp == 0) {
      cmp = this.getName().compareTo(comp.getName());
    }
    return cmp;
  }

  /*
   * Added because codeQuality fails otherwise.
   */

  @Override
  public boolean equals(Object o) {
    if (o == this) {
      return true;
    }
    if (!(o instanceof Moon)) {
      return false;
    }
    Moon other = (Moon) o;
    return this.getName().equals(other.getName());
  }

  /*
   * Added because codeQuality fails otherwise. Copied from gradle via terminal.
   */

  public int hashCode() { 
    assert false : "hashCode not designed"; 
    return 42; // any arbitrary constant will do 
  }
}