package JackRamosAirportInformation;
import java.util.Scanner;


public class AirportTest {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       // Prompt the user to enter the first set of coordinates (Latitude and Longitude in degrees)
        System.out.println("Enter the first set of coordinates (Latitude and Longitude in degrees, separated by a space):");

        double lat1 = scanner.nextDouble();

        double lon1 = scanner.nextDouble();

       // Prompt the user to enter the second set of coordinates (Latitude and Longitude in degrees)
        System.out.println("Enter the second set of coordinates (Latitude and Longitude in degrees, separated by a space):");

        double lat2 = scanner.nextDouble();

        double lon2 = scanner.nextDouble();

         // Calculate the great circle distance between the two coordinates
        double distanceNm = Airport.calcDistance(lat1, lon1, lat2, lon2);
         // Convert the distance from nautical miles to statute miles
        double distanceSm = distanceNm * 1.15; // Convert nautical miles to statute miles
            
        // Print the distance between the two coordinates in nautical miles and statute miles

        System.out.printf("The distance between the two coordinates is %.1f nautical miles (%.1f statute miles).%n", distanceNm, distanceSm);

        
        
      
    }
    }
