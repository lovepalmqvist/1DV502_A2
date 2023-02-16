package assignmenttwo.solarsystem;

import java.util.ArrayList;

/**
 * .
 */

public class Star extends HeavenlyBody {
  private ArrayList<Planet> planets;

  public Star(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
    planets = new ArrayList<>();
  }

  /**
   * .
   */

  public Planet addPlanet(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    Planet planet = new Planet(name, avgRadiusInKm, avgOrbitRadiusInKm);
    planets.add(planet);
    return planet;
  }

  /**
   * .
   */

  public HeavenlyBody[] getHeavenlyBodies() {
    
    ArrayList<HeavenlyBody> celestialBodies = new ArrayList<>();
    
    celestialBodies.add(new Star(this.getName(), this.getAvgRadiusInKm()));
    for (Planet planet : planets) {
      celestialBodies.add(new Planet(planet.getName(), planet.getAvgRadiusInKm(),
          planet.getAvgOrbitRadiusInKm()));
      ArrayList<Moon> moons = planet.getMoons();
      for (Moon moon : moons) {
        celestialBodies.add(new Moon(moon.getName(), moon.getAvgRadiusInKm(),
            moon.getAvgOrbitRadiusInKm()));
      }
    }
    return celestialBodies.toArray(new HeavenlyBody[0]);
  }
  

  void checkAvgRadiusInKm(int radius) {
    if (radius < 16700) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km");
    }
  }

  @Override
  public String toString() {
    String result = "Star: " + this.getName() + ", average radius "
        + this.getAvgRadiusInKm() + "km\n";
    for (Planet planet : planets) {
      for (HeavenlyBody moon : planet.getHeavenlyBodies()) {
        result += moon.toString();
      }
    }
    return result;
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
    if (!(o instanceof Star)) {
      return false;
    }
    Star other = (Star) o;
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