import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Movie extends DB {
    static DB dbobj;


    static Scanner sc = new Scanner(System.in);

    static ArrayList<String> ml = new ArrayList<>();
    static ArrayList<String> mT = new ArrayList<>();
    static String[] timings = {"10.40AM", "01.25PM", "04.15PM", "07.30PM", "10.00PM"};
    static String red = "\u001B[31m";
    static String reset = "\u001B[0m";
    static String yellow = "\u001B[33m";

    // movie -> theater -> date -> time -> seats
    static HashMap<String, HashMap<String, HashMap<String, HashMap<String, HashMap<String, Boolean>>>>> seatMap = new HashMap<>();

    static {
       
        ml.add("Kingdom");
        ml.add("Om Shanti Shanti Shantihi");
        ml.add("VD 14");
        ml.add("Aakasamlo Oka Tara");
        ml.add("World of Euphoria");

        
        mT.add("AMB Cinemas : Gachibowli");
        mT.add("Prasad Multiplex : Hyderabad");
        mT.add("PVR : Nexus, Kukatpally");
        mT.add("Aparna Cinemas : Nallagonda");
        mT.add("AAA Cinemas : Ameerpet");
        mT.add("Cinepolis : Lulu, Hyderabad");

        
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        ArrayList<String> dates = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            dates.add(today.plusDays(i).format(formatter));
        }

        
        for (int i = 0; i < ml.size(); i++) {
            String movie = ml.get(i);
            seatMap.put(movie, new HashMap<>());

            for (int j = 0; j < mT.size(); j++) {
                String theater = mT.get(j);
                seatMap.get(movie).put(theater, new HashMap<>());

                for (int d = 0; d < dates.size(); d++) {
                    String date = dates.get(d);
                    seatMap.get(movie).get(theater).put(date, new HashMap<>());

                    for (int t = 0; t < timings.length; t++) {
                        String time = timings[t];
                        HashMap<String, Boolean> seats = new HashMap<>();
                        for (char row = 'M'; row >= 'A'; row--) {
                            for (int col = 1; col <= 21; col++) {
                                seats.put(row + String.valueOf(col), false);
                            }
                        }
                        seatMap.get(movie).get(theater).get(date).put(time, seats);
                    }
                }
            }
        }
    }

    // Define ANSI color codes for design
final String RESET = "\u001B[0m";
final String RED = "\u001B[31m";
final String GREEN = "\u001B[32m";
final String YELLOW = "\u001B[33m";
final String BLUE = "\u001B[34m";
final String CYAN = "\u001B[36m";
final String PURPLE = "\u001B[35m";
final String WHITE_BG = "\u001B[47m";
final String BLACK = "\u001B[30m";

// Example in your methods:

void moviebooking() {
    System.out.println(CYAN + "==============================================" + RESET);
    System.out.println(PURPLE + "\t\t  Welcome to Movie Booking  " + RESET);
    System.out.println(CYAN + "==============================================" + RESET);

    // Step 1: Select movie
    System.out.println(GREEN + "--- Movie List ---" + RESET);
    movielist();
    System.out.print(YELLOW + " Select any one of the movies: " + RESET);
    int movieIndex = sc.nextInt() - 1;
    String selectedMovie = ml.get(movieIndex);

    // Step 2: Date & Time
    String selectedDate = null;
    String selectedTime = null;
    int choiceCounter = 1;
    HashMap<Integer, String[]> dateTimeMap = new HashMap<>();

    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    System.out.println("\n\n" + GREEN + "--- Select Date & Time ---" + RESET);
    for (int i = 0; i < 4; i++) {
        String date = today.plusDays(i).format(formatter);
        System.out.println(BLUE + date + RESET);
        System.out.print("   ");
        for (int t = 0; t < timings.length; t++) {
            System.out.print(choiceCounter + ". " + YELLOW + timings[t] + RESET + "\t");
            dateTimeMap.put(choiceCounter, new String[]{date, timings[t]});
            choiceCounter++;
        }
        System.out.println();
    }

    System.out.print(CYAN + " Enter your choice (1-" + (choiceCounter - 1) + "): " + RESET);
    int dateTimeChoice = sc.nextInt();
    selectedDate = dateTimeMap.get(dateTimeChoice)[0];
    selectedTime = dateTimeMap.get(dateTimeChoice)[1];

    // Step 3: Theater
    System.out.println("\n\n" + GREEN + "--- Select Theater ---" + RESET);
    theatersList();
    System.out.print(YELLOW + " \n\nChoose the Theater: " + RESET);
    int theaterIndex = sc.nextInt() - 1;
    String selectedTheater = mT.get(theaterIndex);

    // Step 4: Seats
    System.out.print(CYAN + "\n\nHow many Seats? (1-6): " + RESET);
    int count = sc.nextInt();
    ArrayList<String> ams = new ArrayList<>();

    for (int i = 1; i <= count; ) {
        seatLayout(selectedMovie, selectedTheater, selectedDate, selectedTime, ams);
        System.out.print(YELLOW + " \n\nEnter Seat Number (A1-M21): " + RESET);
        String seat = sc.next().toUpperCase();
        HashMap<String, Boolean> currentSeats = seatMap.get(selectedMovie).get(selectedTheater).get(selectedDate).get(selectedTime);

        if (!currentSeats.containsKey(seat)) {
            System.out.println(RED + " Invalid Seat...." + RESET);
        } else if (currentSeats.get(seat) || ams.contains(seat)) {
            System.out.println(RED + " Seat Already Booked, please try another..." + RESET);
        } else {
            ams.add(seat);
            System.out.println(GREEN + " Successfully selected seat...." + RESET);
            i++;
        }
    }

    // Step 5: Payment & Receipt
    int cart = count * 250;
    if (dbobj.getBalance() >= cart) {
        double b = dbobj.getBalance() - cart;
        dbobj.setBalance(b);
        System.out.println(GREEN + "\n\n Tickets booked Successfully......" + RESET);

        HashMap<String, Boolean> currentSeats = seatMap.get(selectedMovie).get(selectedTheater).get(selectedDate).get(selectedTime);
        for (String s : ams) {
            currentSeats.put(s, true);
        }

        printReceipt(selectedMovie, selectedTheater, selectedDate, selectedTime, ams, cart);
    } else {
        System.out.println(RED + " Insufficient Funds, please try again....." + RESET);
    }

}

void seatLayout(String movie, String theater, String date, String time, ArrayList<String> ams) {
    HashMap<String, Boolean> currentSeats = seatMap.get(movie).get(theater).get(date).get(time);

    System.out.println("\n\n\n\t\t" + PURPLE + "=========================================  "+ RED+"Seat Layout"+PURPLE +"  =========================================\n" + RESET);
    for (char i = 'M'; i >= 'A'; i--) {
        System.out.print("\t" + i + "\t");
        for (int j = 1; j <= 21; j++) {
            String seat = i + String.valueOf(j);
            if (ams.contains(seat)) {
                System.out.print(YELLOW + "[" + j + "] " + RESET);
            } else if (currentSeats.get(seat)) {
                System.out.print(RED + "[" + j + "] " + RESET);
            } else {
                System.out.print(GREEN + "[" + j + "] " + RESET);
            }
        }
        System.out.println();
    }

    System.out.println(PURPLE + "\n\t\t=============================================================================================" + RESET);
    System.out.println(CYAN + "\t\t\t\t\t\t\t Screen This Side " + RESET);
    System.out.println(PURPLE + "\t\t=============================================================================================" + RESET);
}

    void printReceipt(String movie, String theater, String date, String time, ArrayList<String> seats, int totalPrice) {
        System.out.println("\n\n");
        String borderTop = CYAN + "+------------------------------------------------------+" + RESET;
    String borderBottom = CYAN + "+------------------------------------------------------+" + RESET;
    String borderMid = CYAN + "|------------------------------------------------------|" + RESET;

    System.out.println("\n" + borderTop);
    System.out.println(PURPLE + "|\t\t   MOVIE BOOKING RECEIPT             \t|" + RESET);
    System.out.println(borderMid);

    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Movie", movie);
    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Theater", theater);
    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Date", date);
    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Time", time);
    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Seats", seats);
    System.out.printf(GREEN + "|  %-10s : %-35s    |\n" + RESET, "Price",  totalPrice);

    System.out.println(borderMid);
    System.out.println(YELLOW + "|     Thank you for booking with us! Enjoy Show        |" + RESET);
    System.out.println(borderBottom + "\n\n");
    }

    void movielist() {
        for (int i = 0; i < ml.size(); i++) {
            System.out.println((i + 1) + ". " + ml.get(i));
        }
    }

    void theatersList() {
        for (int i = 0; i < mT.size(); i++) {
            System.out.println((i + 1) + ". " + mT.get(i));
        }
    }

    public static void main(String[] args) {
        Movie m= new Movie();
            m.moviebooking();
            User.menu();

        
    }
}
