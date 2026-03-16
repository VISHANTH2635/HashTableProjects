import java.util.*;

class ParkingSpot {
    String plate;
    long entryTime;

    ParkingSpot(String plate) {
        this.plate = plate;
        this.entryTime = System.currentTimeMillis();
    }
}

public class ParkingLot {

    private ParkingSpot[] table = new ParkingSpot[500];

    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % table.length;
    }

    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index] != null) {
            index = (index + 1) % table.length;
            probes++;
        }

        table[index] = new ParkingSpot(plate);

        System.out.println("Assigned spot #" + index + " (" + probes + " probes)");
    }

    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index] != null) {

            if (table[index].plate.equals(plate)) {

                long duration = (System.currentTimeMillis() - table[index].entryTime)/60000;
                table[index] = null;

                System.out.println("Spot #" + index + " freed, Duration: " + duration + " min");
                return;
            }

            index = (index + 1) % table.length;
        }
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        lot.parkVehicle("ABC-1234");
        lot.parkVehicle("ABC-1235");
        lot.exitVehicle("ABC-1234");
    }
}