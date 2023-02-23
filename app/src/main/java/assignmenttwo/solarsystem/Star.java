package assignmenttwo.solarsystem;

import java.util.ArrayList;

/**
 * The class Star.
 */

public class Star extends HeavenlyBody {
  private ArrayList<Planet> planets;

  /**
   * Constructor for Star.
   */

  public Star(String name, int avgRadiusInKm) {
    super(name, avgRadiusInKm);
    planets = new ArrayList<>();
  }

  /**
   * Adds all planets which belong to the star.
   */

  public Planet addPlanet(String name, int avgRadiusInKm, double avgOrbitRadiusInKm) {
    Planet planet = new Planet(name, avgRadiusInKm, avgOrbitRadiusInKm);
    planets.add(planet);
    return planet;
  }

  /**
   * Returns array with all stars, planets and moons.
   */

  public HeavenlyBody[] getHeavenlyBodies() {
    ArrayList<HeavenlyBody> celestialBodies = new ArrayList<>();
    
    celestialBodies.add(new Star(this.getName(), this.getAvgRadiusInKm()));
    for (Planet planet : planets) {
      for (HeavenlyBody body : planet.getHeavenlyBodies()) {
        celestialBodies.add(body);
      }
    }
    return celestialBodies.toArray(new HeavenlyBody[0]);
  }
  

  protected void checkAvgRadiusInKm(int radius) {
    if (radius < 16700) {
      throw new IllegalArgumentException("Star cannot be smaller than 16700km");
    }
  }

  /**
   * Returns print in a string of all objects.
   */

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
}