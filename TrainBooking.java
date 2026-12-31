
import java.util.Scanner;

class Train {
    private int seat[] = new int[5];
    private String name[] = new String[5];
    private int ticket[] = new int[5];
    private int count = 1;

    public void book(String n, int s) {
        if (s < 1 || s > 5) {
            System.out.println("Invalid Seat");
        }
        else if (seat[s-1] == 1) {
            System.out.println("Seat Not Available");
        }
        else {
            seat[s-1] = 1;
            name[s-1] = n;
            ticket[s-1] = count++;

            System.out.println("Ticket Booked Successfully");
            System.out.println("Ticket ID: " + ticket[s-1]);
            System.out.println("Name: " + n);
            System.out.println("Seat No: " + s);
        }
    }

    public void cancel(int s) {
        if (s >= 1 && s <= 5 && seat[s-1] == 1) {
            seat[s-1] = 0;

            System.out.println("Ticket Cancelled");
            System.out.println("Cancellation Charge: Rs.50");
            System.out.println("Seat Available: " + s);
        }
        else {
            System.out.println("Ticket Not Found");
        }
    }

    public void display() {
        System.out.println("\nSeat Details:");

        for (int i = 0; i < 5; i++) {
            if (seat[i] == 1)
                System.out.println("Seat " + (i+1) + " Booked");
            else
                System.out.println("Seat " + (i+1) + " Available");
        }
    }
}

class TrainBooking{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Train t = new Train();

        int ch, s;
        String n;

        do {
            System.out.println("\n1.Book Ticket");
            System.out.println("2.Cancel Ticket");
            System.out.println("3.Display Seats");
            System.out.println("4.Exit");

            System.out.print("Enter Choice: ");
            ch = sc.nextInt();

            switch(ch) {
                case 1:
                    System.out.print("Enter Name: ");
                    n = sc.next();

                    System.out.print("Enter Seat No: ");
                    s = sc.nextInt();

                    t.book(n, s);
                    break;

                case 2:
                    System.out.print("Enter Seat No: ");
                    s = sc.nextInt();

                    t.cancel(s);
                    break;

                case 3:
                    t.display();
                    break;

                case 4:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while(ch != 4);

        sc.close();
    }
}
