package LAB_1_;

public class Hall {
    public static final int SEAT_COUNT = 10;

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

    public boolean isSeatEmpty(int seatNo) {
        return !((seatNo < 1 || seatNo > SEAT_COUNT) || this.seats[seatNo - 1] != null);
    }

    public boolean buyTicket(User u, int seatNo, int option) {
        if (seatNo < 1 || seatNo > SEAT_COUNT) {
            System.out.println("Invalid seat choice.");
            return false;
        }

        if (option < 1 || option > 4) {
            System.out.println("Invalid option choice.");
            return false;
        }

        if (!isSeatEmpty(seatNo)) {
            String msg = "Seat " + seatNo + "is already taken.";
            System.out.println(msg);
            return false;
        }

        if (option == 4 && u.getAge() < 65) {
            String msg = u.getName() + " is " + u.getAge() + " years old and cannot get senior discount.";
            System.out.println(msg);
            return false;
        }

        Ticket newTicket = new Ticket(u, seatNo, option);
        System.out.println("Ticket purchased -> Seat " + seatNo + ": " + newTicket.getInfo());
        this.seats[seatNo - 1] = newTicket;
        return true;
    }

    public boolean cancelTicket(int seatNo) {
        if (seatNo < 1 || seatNo > SEAT_COUNT || isSeatEmpty(seatNo)) {
            return false;
        }
        this.seats[seatNo - 1] = null;
        return true;
    }

    public void printSeats() {
        System.out.println("=== Hall " + this.hallNo + " - " + this.movieName + " ===");
        for (int i = 0; i < SEAT_COUNT; i++) {
            Ticket t = this.seats[i];
            if (t == null) {
                System.out.println("Seat " + (i + 1) + ": EMPTY");
            } else {
                System.out.println("Seat " + t.getSeatNo() + ": " + t.getInfo());
            }
        }
    }

    public int getEmptySeatCount() {
        int emptyCount = 0;
        for (Ticket t : this.seats) {
            if (t == null) {
                emptyCount++;
            }
        }
        return emptyCount;
    }

    public double getTotalIncome() {
        double totalIncome = 0;
        for (Ticket t : this.seats) {
            if (t != null) {
                totalIncome += t.getPrice();
            }
        }

        return totalIncome;
    }

    public double getAveragePrice() {
        if (getEmptySeatCount() == SEAT_COUNT) {
            return 0.0;
        }
        return getTotalIncome() / (SEAT_COUNT - getEmptySeatCount());
    }

    public int getSeniorCount() {
        int seniorCount = 0;
        for (Ticket t : this.seats) {
            if (t != null && t.getUser().getAge() >= 65) {
                seniorCount++;
            }
        }

        return seniorCount;
    }
}
