import java.util.*;

class CurrencyConverter {
    private Map<String, Double> rates = new HashMap<>();

    public CurrencyConverter() {
        rates.put("USD", 1.0);
        rates.put("EUR", 0.85);
        rates.put("GBP", 0.73);
        rates.put("INR", 83.0);
    }

    public double convert(String from, String to, double amount) {
        return amount * rates.get(to) / rates.get(from);
    }

    public static void main(String[] args) {
        CurrencyConverter conv = new CurrencyConverter();
        Scanner sc = new Scanner(System.in);
        System.out.print("From: ");
        String from = sc.next();
        System.out.print("To: ");
        String to = sc.next();
        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        System.out.printf("%.2f %s = %.2f %s%n", amt, from, conv.convert(from, to, amt), to);
    }
}
