import java.util.*;

class Reservation {
    int id;
    String guest;
    int days;
    double rate;

    Reservation(int id, String guest, int days, double rate) {
        this.id = id;
        this.guest = guest;
        this.days = days;
        this.rate = rate;
    }

    double getBill() {
        return days * rate;
    }

    public String toString() {
        return id + " - " + guest + " | Days: " + days +
                " | Rate: " + rate + " | Bill: " + getBill();
    }
}

public class HotelManager {
    public static void main(String[] args) {

        ArrayList<Reservation> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.Cancel  3.Show All  4.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Reservation ID: ");
                    int id = sc.nextInt(); sc.nextLine();

                    System.out.print("Guest Name: ");
                    String name = sc.nextLine();

                    System.out.print("Days: ");
                    int days = sc.nextInt();

                    System.out.print("Rate per day: ");
                    double rate = sc.nextDouble();

                    list.add(new Reservation(id, name, days, rate));
                    System.out.println("Reservation Added!");
                    break;

                case 2:
                    System.out.print("Enter ID to Cancel: ");
                    int cid = sc.nextInt();
                    list.removeIf(r -> r.id == cid);
                    System.out.println("Cancelled (if existed)");
                    break;

                case 3:
                    System.out.println("\n--- All Reservations ---");
                    for (Reservation r : list)
                        System.out.println(r);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
