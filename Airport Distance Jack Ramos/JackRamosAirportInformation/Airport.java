package JackRamosAirportInformation;

/**

 * Represents an airport with its identifier, latitude, longitude, magnetic variation, and elevation.

 *

 * @author Jack Ramos

 * @version 2/14/2024

 */public class Airport {
    
    //The identifier of the airport (e.g., "SAN" for San Diego International Airport).

    private String identifier;
    //lattitude of the airport
    private double latitude;
    //longitude of the airport
    private double longitude;
    //magnetic variation of the airport
    private double magneticVariation;
    //elevation of the airport
    private double elevation;

/**

     * Creates a new Airport object with the specified identifier, latitude, longitude, magnetic variation, and elevation.

     *

     * @param identifier The identifier of the airport.

     * @param latitude The latitude of the airport in degrees.

     * @param longitude The longitude of the airport in degrees.

     * @param magneticVariation The magnetic variation of the airport in degrees.

     * @param elevation The elevation of the airport in meters.

     */
    
    public Airport(String identifier, double latitude, double longitude, double magneticVariation, double elevation) {

        this.identifier = identifier;

        this.latitude = latitude;

        this.longitude = longitude;

        this.magneticVariation = magneticVariation;

        this.elevation = elevation;

    }
/**

     * Returns the identifier of the airport.

     *

     * @return The identifier of the airport.

     */

    public String getIdentifier() {

        return identifier;

    }
/**

     * Sets the identifier of the airport.

     *

     * @param identifier The new identifier of the airport.

     */

    public void setIdentifier(String identifier) {

        this.identifier = identifier;

    }
/**

     * Returns the latitude of the airport in degrees.

     *

     * @return The latitude of the airport in degrees.

     */

    public double getLatitude() {

        return latitude;

    }
/**

     * Sets the latitude of the airport in degrees.

     *

     * @param latitude The new latitude of the airport in degrees.

     * @throws IllegalArgumentException If the latitude is not between -90 and 90 degrees.

     */

    public void setLatitude(double latitude) {

        if (latitude >= -90 && latitude <= 90) {

            this.latitude = latitude;

        } else {

            throw new IllegalArgumentException("Latitude must be between -90 and 90 degrees");

        }

    }
/**

     * Returns the longitude of the airport in degrees.

     *

     * @return The longitude of the airport in degrees.

     */

    public double getLongitude() {

        return longitude;

    }
/**

     * Sets the longitude of the airport in degrees.

     *

     * @param longitude The new longitude of the airport in degrees.

     * @throws IllegalArgumentException If the longitude is not between -180 and 180 degrees.

     */

    public void setLongitude(double longitude) {

        if (longitude >= -180 && longitude <= 180) {

            this.longitude = longitude;

        } else {

            throw new IllegalArgumentException("Longitude must be between -180 and 180 degrees");

        }

    }

/**

     * Returns the magnetic variation of the airport in degrees.

     *

     * @return The magnetic variation of the airport in degrees.

     */
    public double getMagneticVariation() {

        return magneticVariation;

    }
 /**

     * Sets the magnetic variation of the airport in degrees.

     *

     * @param magneticVariation The new magnetic variation of the airport in degrees.

     * @throws IllegalArgumentException If the magnetic variation is not between -180 and 180 degrees.

     */

    public void setMagneticVariation(double magneticVariation) {

        this.magneticVariation = magneticVariation;

    }
/**

     * Returns the elevation of the airport in meters.

     *

     * @return The elevation of the airport in meters.

     */

    public double getElevation() {

        return elevation;

    }

/**

     * Sets the elevation of the airport in meters.

     *

     * @param elevation The new elevation of the airport in meters.

     * @throws IllegalArgumentException If the elevation is negative.

     */
    public void setElevation(double elevation) {

        this.elevation = elevation;

    }


    @Override

    public String toString() {

        return "Airport{" +

                "identifier='" + identifier + '\'' +

                ", latitude=" + latitude +

                ", longitude=" + longitude +

                ", magneticVariation=" + magneticVariation +

                ", elevation=" + elevation +

                '}';

    }
 /**

     * Calculates the great circle distance between two sets of coordinates in nautical miles.

     *

     * @param lat1 The latitude of the first coordinate in degrees.

     * @param lon1 The longitude of the first coordinate in degrees.

     * @param lat2 The latitude of the second coordinate in degrees.

     * @param lon2 The longitude of the second coordinate in degrees.

     * @return The great circle distance between the two coordinates in nautical miles.

     */

    public static double calcDistance(double lat1, double lon1, double lat2, double lon2) {

        final double RADIUS_OF_EARTH_NM = 10800 / Math.PI; // Radius of the Earth in nautical miles


        // Convert degrees to radians

        lat1 = Math.toRadians(lat1);

        lon1 = Math.toRadians(lon1);

        lat2 = Math.toRadians(lat2);

        lon2 = Math.toRadians(lon2);


        double deltaLat = lat2 - lat1;

        double deltaLon = lon2 - lon1;


        double a = Math.pow(Math.sin(deltaLat / 2), 2) +

                Math.pow(Math.sin(deltaLon / 2), 2) *

                Math.cos(lat1) * Math.cos(lat2);


        double c = 2 * Math.asin(Math.sqrt(a));


        return RADIUS_OF_EARTH_NM * c;

    }
}
       
