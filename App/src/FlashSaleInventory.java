import java.util.*;

public class FlashSaleInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();
    private LinkedHashMap<Integer, Integer> waitingList = new LinkedHashMap<>();
    private int waitPosition = 1;

    public FlashSaleInventory() {
        inventory.put("IPHONE15_256GB", 100);
    }

    public void checkStock(String productId) {
        int stock = inventory.getOrDefault(productId, 0);

        if (stock > 0) {
            System.out.println("checkStock(\"" + productId + "\") → " + stock + " units available");
        } else {
            System.out.println("checkStock(\"" + productId + "\") → Out of stock");
        }
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int stock = inventory.getOrDefault(productId, 0);

        if (stock > 0) {
            stock--;
            inventory.put(productId, stock);
            return "purchaseItem(\"" + productId + "\", userId=" + userId +
                    ") → Success, " + stock + " units remaining";
        } else {
            waitingList.put(waitPosition, userId);
            String result = "purchaseItem(\"" + productId + "\", userId=" + userId +
                    ") → Added to waiting list, position #" + waitPosition;
            waitPosition++;
            return result;
        }
    }

    public static void main(String[] args) {

        FlashSaleInventory manager = new FlashSaleInventory();

        manager.checkStock("IPHONE15_256GB");

        System.out.println(manager.purchaseItem("IPHONE15_256GB", 12345));
        System.out.println(manager.purchaseItem("IPHONE15_256GB", 67890));

        for (int i = 0; i < 98; i++) {
            manager.purchaseItem("IPHONE15_256GB", 10000 + i);
        }

        System.out.println(manager.purchaseItem("IPHONE15_256GB", 99999));
    }
}