import java.util.ArrayList;

public class InventoryManager {
	public static void main(String[] args) {
		ArrayList<String> inventory = new ArrayList<String>();
		inventory.add("Laptop");
		inventory.add("Mouse");
		inventory.add("Keyboard");
		inventory.add("Monitor");
		for (String item : inventory) {
			System.out.println(item);
		}
		System.out.println("Total products in inventory: " + inventory.size());
	}
}
