public class Hall {
    /*
    + SEAT_COUNT : int = 10 {static, final}
    - hallNo : int
    - movieName : String
    - seats : Ticket[]
    */

    final static int SEAT_COUNT = 10;

    private int hallNo;
    private String movieName;
    private Ticket[] seats;

    public Hall(int hallNo, String movieName) {
        this.hallNo = hallNo;
        this.movieName = movieName;
        this.seats = new Ticket[SEAT_COUNT];
    }

    public int getHallNo() {
        return this.hallNo;
    }

    public void setHallNo(int hallNo) {
        this.hallNo = hallNo;
    }

    public String getMovieName() {
        return this.movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public Ticket[] getSeats() {
        return this.seats;
    }
     public boolean isSeatEmpty(int seatNo) {
       return this.seats[seatNo-1] == null;
    }

    public boolean buyTicket(User u, int seatNo, int option) {
        if (seatNo < 1 || seatNo > 10) {
            System.out.println("Error: Seat number must be between 1 and 10.");
            return false;
        }

        if (option < 1 || option > 4) {
            System.out.println("Error: Option must be between 1 and 4.");
            return false;
        }

        if (!this.isSeatEmpty(seatNo)) {
            System.out.println("Error: Seat " + seatNo + " is already taken.");
            return false;
        }

        // Error: Mehmet is under 65 and cannot choose option 4.

        if (option == 4 && u.getAge() < 65) {
            System.out.println("Error: " + u.getName() +" is under 65 and cannot choose option 4.");
            return false;
        }

        Ticket nt = new Ticket(u, seatNo, option);
        this.seats[seatNo-1] = nt;

        // Ticket purchased -> Seat 3: Elif Sahin (age 40) | Without Popcorn | 100.0 TL
        System.out.println("Ticket purchased -> Seat " + seatNo + ": " + nt.getInfo());

        return true;
    }

    // Makes the seat empty and returns true. Returns false if the number is invalid or the seat is already empty.
    public boolean cancelTicket(int seatNo) {
      if (seatNo < 1 || seatNo > 10) {
            return false;
        }

        if (this.isSeatEmpty(seatNo)) {
            return false;
        }

        this.seats[seatNo-1] = null;
        return true;
    }

    /*
    Format of printSeats():

    === Hall 1 - Interstellar ===
    Seat 1: Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
    Seat 2: EMPTY
    */
    public void printSeats() {
       System.out.println("=== Hall " + this.hallNo + " - " + this.movieName + " ===");

       for (int i = 0; i < SEAT_COUNT; i++) {
           Ticket t = this.seats[i];
           String info;

           if (t != null) info = t.getInfo();
           else info = "EMPTY";

           int sn = i+1;

           System.out.println("Seat " + sn + ": " + info);
       }
    }

    public Ticket findByUserName(String name) {
        for (int i = 0; i < SEAT_COUNT; i++) {
            Ticket t = this.seats[i];

            if (t != null && t.getUser().getName().equals(name)) {
                return t;
            }
        }

        return null;
    }

    public int getEmptySeatCount() {
        int count = 0;

        for (int i = 0; i < SEAT_COUNT; i++) {
            if (this.seats[i] == null) count++;
        }

        return count;
    }

    public double getTotalIncome() {
        double total = 0;

        for (int i = 0; i < SEAT_COUNT; i++) {
            if (this.seats[i] != null) total += this.seats[i].getPrice();
        }

        return total;
    }

    public double getAveragePrice() {
        int seats = SEAT_COUNT - this.getEmptySeatCount();

        return this.getTotalIncome() / seats;
    }

    public int getSeniorTicketCount() {
        int count = 0;

        for (int i = 0; i < SEAT_COUNT; i++) {
            if (this.seats[i] != null && this.seats[i].getOption() == 4) count++;
        }

        return count;
    }
}
