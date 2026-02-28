import java.util.Scanner;

// =================== ABSTRACT BOOKING ===================
abstract class Booking {
    Scanner sc = new Scanner(System.in);
    String from, to, date;
    int numPass;
    double baseFare;

    void collectDetails() {
        System.out.print("Enter Source: ");
        from = sc.nextLine();
        System.out.print("Enter Destination: ");
        to = sc.nextLine();
        System.out.print("Enter Travel Date (DD-MM-YYYY): ");
        date = sc.nextLine();
        System.out.print("Enter Number of Passengers: ");
        numPass = sc.nextInt();
        sc.nextLine();
    }

    abstract void bookTicket(DB dbobj);

    // Common method to print billing in rectangle box
    void printBill(String name, int age, String seat, double base, double gst, double sc, double finalFare) {
        System.out.println("======================================================");
        System.out.printf("| Name: %-15s | Age: %-3d | Seat: %-10s |\n", name, age, seat);
        System.out.println("------------------------------------------------------");
        System.out.printf("| Base Fare      : %-10.2f |\n", base);
        System.out.printf("| GST            : %-10.2f |\n", gst);
        System.out.printf("| Service Charge : %-10.2f |\n", sc);
        System.out.printf("| Final Fare     : %-10.2f |\n", finalFare);
        System.out.println("======================================================\n");
    }

    // Overload for Car & Bike (no seat column)
    void printBill(String name, int age, double base, double gst, double sc, double finalFare) {
        System.out.println("======================================================");
        System.out.printf("| Name: %-15s | Age: %-3d |\n", name, age);
        System.out.println("------------------------------------------------------");
        System.out.printf("| Base Fare      : %-10.2f |\n", base);
        System.out.printf("| GST            : %-10.2f |\n", gst);
        System.out.printf("| Service Charge : %-10.2f |\n", sc);
        System.out.printf("| Final Fare     : %-10.2f |\n", finalFare);
        System.out.println("======================================================\n");
    }
}

// =================== BUS ===================
class BusBooking extends Booking {
    double gstRate = 0.18;
    double serviceCharge = 50;

    void bookTicket(DB dbobj) {
        System.out.println("\nAvailable Bus Routes:");
        System.out.println("1. Hyderabad → Vijayawada   600");
        System.out.println("2. Hyderabad → Bangalore    700");
        System.out.println("3. Hyderabad → Chennai      1000");
        System.out.println("4. Vijayawada → Vizag       650");
        System.out.println("5. Bangalore → Mysore       300");
        System.out.println("6. Chennai → Coimbatore     680");
        System.out.println("7. Vizag → Arunachalam      750");
        System.out.println("8. Pune → Mumbai            500");

        collectDetails();

        if (from.equals("Hyderabad") && to.equals("Vijayawada"))
            baseFare = 600;
        else if (from.equals("Hyderabad") && to.equals("Bangalore"))
            baseFare = 700;
        else if (from.equals("Hyderabad") && to.equals("Chennai"))
            baseFare = 1000;
        else if (from.equals("Vijayawada") && to.equals("Vizag"))
            baseFare = 650;
        else if (from.equals("Bangalore") && to.equals("Mysore"))
            baseFare = 300;
        else if (from.equals("Chennai") && to.equals("Coimbatore"))
            baseFare = 680;
        else if (from.equals("Vizag") && to.equals("Arunachalam"))
            baseFare = 750;
        else if (from.equals("Pune") && to.equals("Mumbai"))
            baseFare = 500;
        else {
            System.out.println("Invalid route! Please try again.");
            return;
        }

        double totalFare = 0;
        System.out.println("\n================ BUS BOOKING SUMMARY ================");
        System.out.println("From: " + from + " | To: " + to + " | Date: " + date);
        System.out.println("======================================================");

        for (int i = 1; i <= numPass; i++) {
            System.out.println("Passenger " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Seat Preference (Window/Normal): ");
            String seat = sc.nextLine();

            double fare = baseFare;
            if (age > 60) fare *= 0.75;
            double gstAmount = fare * gstRate;
            fare += gstAmount;
            fare += serviceCharge;

            totalFare += fare;

            printBill(name, age, seat, baseFare, gstAmount, serviceCharge, fare);
        }

        // Balance check
        if (dbobj.getBalance() >= totalFare) {
            dbobj.setBalance(dbobj.getBalance()-totalFare);
            System.out.printf("TOTAL FARE: %.2f\n", totalFare);
            System.out.printf("  Amount Deducted. Remaining Balance: %.2f\n", dbobj.getBalance());
            System.out.println("  Your bus booking is confirmed!\n");
        } else {
            System.out.printf("  Insufficient Balance! Your Balance: %.2f | Required: %.2f\n", dbobj.getBalance(), totalFare);
        }
    }
}

// =================== TRAIN ===================
class TrainBooking extends Booking {
    double gstRate = 0.18;
    double serviceCharge = 60;

    void bookTicket(DB dbobj) {
        System.out.println("\nAvailable Train Routes:");
        System.out.println("1. Hyderabad → Vijayawada   400");
        System.out.println("2. Hyderabad → Bangalore    640");
        System.out.println("3. Hyderabad → Chennai      710");
        System.out.println("4. Vijayawada → Vizag       600");
        System.out.println("5. Bangalore → Mysore       400");
        System.out.println("6. Chennai → Coimbatore     560");
        System.out.println("7. Vizag → Arunachalam      590");
        System.out.println("8. Pune → Mumbai            450");

        collectDetails();

        if (from.equals("Hyderabad") && to.equals("Vijayawada"))
            baseFare = 400;
        else if (from.equals("Hyderabad") && to.equals("Bangalore"))
            baseFare = 640;
        else if (from.equals("Hyderabad") && to.equals("Chennai"))
            baseFare = 710;
        else if (from.equals("Vijayawada") && to.equals("Vizag"))
            baseFare = 600;
        else if (from.equals("Bangalore") && to.equals("Mysore"))
            baseFare = 400;
        else if (from.equals("Chennai") && to.equals("Coimbatore"))
            baseFare = 560;
        else if (from.equals("Vizag") && to.equals("Arunachalam"))
            baseFare = 590;
        else if (from.equals("Pune") && to.equals("Mumbai"))
            baseFare = 450;
        else {
            System.out.println("Invalid route! Please try again.");
            return;
        }

        double totalFare = 0;
        System.out.println("\n================ TRAIN BOOKING SUMMARY ================");
        System.out.println("From: " + from + " | To: " + to + " | Date: " + date);
        System.out.println("======================================================");

        for (int i = 1; i <= numPass; i++) {
            System.out.println("Passenger " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Seat Preference (Window/Normal): ");
            String seat = sc.nextLine();

            double fare = baseFare;
            double gstAmount = fare * gstRate;
            fare += gstAmount;
            fare += serviceCharge;

            totalFare += fare;

            printBill(name, age, seat, baseFare, gstAmount, serviceCharge, fare);
        }

        // Balance check
        if (dbobj.getBalance() >= totalFare) {
            dbobj.setBalance(dbobj.getBalance()-totalFare);
            System.out.printf("TOTAL FARE: %.2f\n", totalFare);
            System.out.printf("  Amount Deducted. Remaining Balance: %.2f\n", dbobj.getBalance());
            System.out.println("  Your train booking is confirmed!\n");
        } else {
            System.out.printf("  Insufficient Balance! Your Balance: %.2f | Required: %.2f\n", dbobj.getBalance(), totalFare);
        }
    }
}

// =================== FLIGHT ===================
class FlightBooking extends Booking {
    double gstRate = 0.18;
    double serviceCharge = 100;

    void bookTicket(DB dbobj) {
        System.out.println("\nAvailable Flight Routes:");
        System.out.println("1. Hyderabad → Vijayawada   2400");
        System.out.println("2. Hyderabad → Bangalore    4000");
        System.out.println("3. Hyderabad → Chennai      3000");
        System.out.println("4. Vijayawada → Vizag       2800");
        System.out.println("5. Bangalore → Mysore       2300");
        System.out.println("6. Chennai → Coimbatore     2500");
        System.out.println("7. Vizag → Arunachalam      2300");
        System.out.println("8. Pune → Mumbai            2900");

        collectDetails();

        if (from.equals("Hyderabad") && to.equals("Vijayawada"))
            baseFare = 2400;
        else if (from.equals("Hyderabad") && to.equals("Bangalore"))
            baseFare = 4000;
        else if (from.equals("Hyderabad") && to.equals("Chennai"))
            baseFare = 3000;
        else if (from.equals("Vijayawada") && to.equals("Vizag"))
            baseFare = 2800;
        else if (from.equals("Bangalore") && to.equals("Mysore"))
            baseFare = 2300;
        else if (from.equals("Chennai") && to.equals("Coimbatore"))
            baseFare = 2500;
        else if (from.equals("Vizag") && to.equals("Arunachalam"))
            baseFare = 2300;
        else if (from.equals("Pune") && to.equals("Mumbai"))
            baseFare = 2900;
        else {
            System.out.println("Invalid route! Please try again.");
            return;
        }

        double totalFare = 0;
        System.out.println("\n================ FLIGHT BOOKING SUMMARY ================");
        System.out.println("From: " + from + " | To: " + to + " | Date: " + date);
        System.out.println("======================================================");

        for (int i = 1; i <= numPass; i++) {
            System.out.println("Passenger " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Seat Preference (Window/Normal): ");
            String seat = sc.nextLine();

            double fare = baseFare;
            double gstAmount = fare * gstRate;
            fare += gstAmount;
            fare += serviceCharge;

            totalFare += fare;

            printBill(name, age, seat, baseFare, gstAmount, serviceCharge, fare);
        }

        // Balance check
        if (dbobj.getBalance() >= totalFare) {
            dbobj.setBalance(dbobj.getBalance()-totalFare);
            System.out.printf("TOTAL FARE: %.2f\n", totalFare);
            System.out.printf("  Amount Deducted. Remaining Balance: %.2f\n", dbobj.getBalance());
            System.out.println("  Your flight booking is confirmed!\n");
        } else {
            System.out.printf("  Insufficient Balance! Your Balance: %.2f | Required: %.2f\n", dbobj.getBalance(), totalFare);
        }
    }
}

// =================== CAR ===================
class CarBooking extends Booking {
    double gstRate = 0.12;
    double serviceCharge = 80;

    void bookTicket(DB dbobj) {
        System.out.println("\nAvailable Car Routes:");
        System.out.println("1. Hyderabad → Vijayawada   2000");
        System.out.println("2. Hyderabad → Bangalore    3500");
        System.out.println("3. Hyderabad → Chennai      4000");
        System.out.println("4. Pune → Mumbai            1800");

        collectDetails();

        if (from.equals("Hyderabad") && to.equals("Vijayawada"))
            baseFare = 2000;
        else if (from.equals("Hyderabad") && to.equals("Bangalore"))
            baseFare = 3500;
        else if (from.equals("Hyderabad") && to.equals("Chennai"))
            baseFare = 4000;
        else if (from.equals("Pune") && to.equals("Mumbai"))
            baseFare = 1800;
        else {
            System.out.println("Invalid route! Please try again.");
            return;
        }

        double totalFare = 0;
        System.out.println("\n================ CAR BOOKING SUMMARY ================");
        System.out.println("From: " + from + " | To: " + to + " | Date: " + date);
        System.out.println("======================================================");

        for (int i = 1; i <= numPass; i++) {
            System.out.println("Passenger " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            double fare = baseFare;
            double gstAmount = fare * gstRate;
            fare += gstAmount;
            fare += serviceCharge;

            totalFare += fare;

            printBill(name, age, baseFare, gstAmount, serviceCharge, fare);
        }

        // Balance check
        if (dbobj.getBalance() >= totalFare) {
            dbobj.setBalance(dbobj.getBalance()-totalFare);
            System.out.printf("TOTAL FARE: %.2f\n", totalFare);
            System.out.printf("  Amount Deducted. Remaining Balance: %.2f\n", dbobj.getBalance());
            System.out.println("  Your car booking is confirmed!\n");
        } else {
            System.out.printf("  Insufficient Balance! Your Balance: %.2f | Required: %.2f\n", dbobj.getBalance(), totalFare);
        }
    }
}

// =================== BIKE ===================
class BikeBooking extends Booking {
    double gstRate = 0.05;
    double serviceCharge = 30;

    void bookTicket(DB dbobj) {
        System.out.println("\nAvailable Bike Routes:");
        System.out.println("1. Hyderabad → Vijayawada   500");
        System.out.println("2. Hyderabad → Bangalore    800");
        System.out.println("3. Pune → Mumbai            450");

        collectDetails();

        if (from.equals("Hyderabad") && to.equals("Vijayawada"))
            baseFare = 500;
        else if (from.equals("Hyderabad") && to.equals("Bangalore"))
            baseFare = 800;
        else if (from.equals("Pune") && to.equals("Mumbai"))
            baseFare = 450;
        else {
            System.out.println("Invalid route! Please try again.");
            return;
        }

        double totalFare = 0;
        System.out.println("\n================ BIKE BOOKING SUMMARY ================");
        System.out.println("From: " + from + " | To: " + to + " | Date: " + date);
        System.out.println("======================================================");

        for (int i = 1; i <= numPass; i++) {
            System.out.println("Rider " + i + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            double fare = baseFare;
            double gstAmount = fare * gstRate;
            fare += gstAmount;
            fare += serviceCharge;

            totalFare += fare;

            printBill(name, age, baseFare, gstAmount, serviceCharge, fare);
        }

        // Balance check
        if (dbobj.getBalance() >= totalFare) {
            dbobj.setBalance(dbobj.getBalance()-totalFare);
            System.out.printf("TOTAL FARE: %.2f\n", totalFare);
            System.out.printf("  Amount Deducted. Remaining Balance: %.2f\n", dbobj.getBalance());
            System.out.println("  Your bike booking is confirmed!\n");
        } else {
            System.out.printf("  Insufficient Balance! Your Balance: %.2f | Required: %.2f\n", dbobj.getBalance(), totalFare);
        }
    }
}

// =================== MAIN ===================
class BookingApp {
    //static double balance = 1000;  // Added Balance
    static DB dbobj;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("WELCOME TO BOOKING.COM!!!");
        System.out.printf("  Your Wallet Balance: %.2f\n", dbobj.getBalance());

        Booking booking;
        while (true) {
            System.out.println("\n============================= Booking.com =============================");
            System.out.println("Welcome ! Choose your booking module:");
            System.out.println("1. Bus Booking");
            System.out.println("2. Train Booking");
            System.out.println("3. Flight Booking");
            System.out.println("4. Car Booking");
            System.out.println("5. Bike Booking");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1)
                booking = new BusBooking();
            else if (choice == 2)
                booking = new TrainBooking();
            else if (choice == 3)
                booking = new FlightBooking();
            else if (choice == 4)
                booking = new CarBooking();
            else if (choice == 5)
                booking = new BikeBooking();
            else if (choice == 6) {
                User.menu();
                System.out.println("  Thank you for using Booking.com. Have a Safe Journey!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            booking.bookTicket(dbobj);
        }
    }
}
