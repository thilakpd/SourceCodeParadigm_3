import java.util.ArrayList;
import java.util.List;

class RepairService {
    private final String name;
    private final double charge;

    RepairService(String name, double charge) {
        this.name = name;
        this.charge = charge;
    }

    double getCharge() { return charge; }
}

class Device {
    private final String model;
    private final List<RepairService> services = new ArrayList<>();

    Device(String model) { this.model = model; }

    void addService(RepairService service) { services.add(service); }

    double getServiceTotal() {
        double total = 0;
        for (RepairService s : services) {
            total += s.getCharge();
        }
        return total;
    }
}

class RepairBill {
    private static final double INSPECTION_FEE = 700;
    private static final double DISCOUNT_LIMIT = 25000;
    private static final double DISCOUNT_RATE = 0.10;

    private final List<Device> devices = new ArrayList<>();

    void addDevice(Device device) { devices.add(device); }

    double getSubtotal() {
        double subtotal = 0;
        for (Device d : devices) {
            subtotal += INSPECTION_FEE + d.getServiceTotal();
        }
        return subtotal;
    }

    double getDiscount() {
        double subtotal = getSubtotal();
        return subtotal > DISCOUNT_LIMIT ? subtotal * DISCOUNT_RATE : 0;
    }

    double getTotal() { return getSubtotal() - getDiscount(); }
}

public class OOP {
    public static void main(String[] args) {
        Device phone = new Device("Smartphone");
        phone.addService(new RepairService("Screen replacement", 18000));
        phone.addService(new RepairService("Battery replacement", 6000));

        Device tablet = new Device("Tablet");
        tablet.addService(new RepairService("Charging port repair", 4500));

        RepairBill bill = new RepairBill();
        bill.addDevice(phone);
        bill.addDevice(tablet);

        System.out.printf("Subtotal: LKR %.2f%n", bill.getSubtotal());
        System.out.printf("Discount: LKR %.2f%n", bill.getDiscount());
        System.out.printf("Total   : LKR %.2f%n", bill.getTotal());
    }
}