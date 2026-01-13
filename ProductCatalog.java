import java.util.ArrayList;

public class ProductCatalog {
	public static void main(String[] args) {
		ArrayList<Product> catalog = new ArrayList<Product>();
		double total = 0;
		catalog.add(new Product(1, "Wireless Headphones", 99.99));
		catalog.add(new Product(2, "USB-C Cable" , 19.50));
		catalog.add(new Product(3, "Portable Charger", 45.80));
		for (Product item : catalog) {
			System.out.println("Product [ID: " + item.getId() + ", Name: " + item.getName() + ", Price: $" + item.getPrice() + "]");
			total += item.getPrice();
		}
		System.out.println("Total catalog value: $" + total);
	}
}
