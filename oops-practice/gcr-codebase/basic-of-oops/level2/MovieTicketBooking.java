public class MovieTicketBooking {
    String movieName;
    String seatNumber;
    double price;

    public MovieTicketBooking(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not booked";
        this.price = 0;
    }

    public void bookTicket(String seatNumber, double price) {
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public void displayTicketDetails() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        MovieTicketBooking ticket = new MovieTicketBooking("Inception");
        ticket.bookTicket("B12", 250);
        ticket.displayTicketDetails();
    }
}