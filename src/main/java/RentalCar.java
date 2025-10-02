import java.util.Scanner;

public class RentalCar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter pickup date (YYYY-MM-DD): ");
        String pickupDate = sc.nextLine();

        System.out.print("For how long would you like to rent the car?");
        int days = sc.nextInt();

        System.out.print("Do you want an electronic toll tag at ($3.95 /day )? (yes/no): ");
        String tag = sc.next();

        System.out.print("Do you want a GPS at $2.95/day (yes/No): ");
        String gps = sc.next();

        System.out.println( "Do you want roadside assistance at $3.95/day(yes/No)");
        String assist = sc.next();

        System.out.println("Enter your age" );
        int age = sc.nextInt();

        // step 2 constance
        final double dailyRate = 29.99;
         //  Basic rental calculator
        double basicRental =days*dailyRate;

      System.out.println( "\n---RENTAL SUMMERY---" );
      System.out.println( "Days: " + days);
      System.out.println( "Age: " + age);
      System.out.println( "GPS: " + gps);
      System.out.println( "Roadside assistance: " + assist);
      System.out.printf( "basic car rental:$%.2f%n", basicRental);






    }
}
