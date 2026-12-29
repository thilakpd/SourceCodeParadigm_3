public class Procedural {
    static final double INSPECTION_FEE = 700;
    static final double DISCOUNT_LIMIT = 25000;
    static final double DISCOUNT_RATE = 0.10;

    // Each row holds the service charges chosen for one device
    static double calculateSubtotal(double[][] deviceCharges) {
        double subtotal = 0;
        for (double[] charges : deviceCharges) {
            subtotal += INSPECTION_FEE;
            for (double charge : charges) {
                subtotal += charge;
            }
        }
        return subtotal;
    }

    static double calculateDiscount(double subtotal) {
        return subtotal > DISCOUNT_LIMIT ? subtotal * DISCOUNT_RATE : 0;
    }

    static void displayBill(double subtotal, double discount, double total) {
        System.out.printf("Subtotal: LKR %.2f%n", subtotal);
        System.out.printf("Discount: LKR %.2f%n", discount);
        System.out.printf("Total   : LKR %.2f%n", total);
    }

    public static void main(String[] args) {
        double[][] devices = { {18000, 6000}, {4500} };
        double subtotal = calculateSubtotal(devices);
        double discount = calculateDiscount(subtotal);
        displayBill(subtotal, discount, subtotal - discount);
    }
}
