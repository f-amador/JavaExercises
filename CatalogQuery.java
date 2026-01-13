import java.util.ArrayList;
import java.util.List;

public class CatalogQuery {
	public static List<Product> findProductsAbovePrice(List<Product> catalog, double minPrice) {
		List<Product> result = new ArrayList<Product>();

		for (Product item : catalog) {
			if (item.getPrice() > minPrice) {
				result.add(item);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		ArrayList<Product> catalog = new ArrayList<Product>();
		List<Product> result;
		catalog.add(new Product(1, "Wireless Headphones", 99.99));
		catalog.add(new Product(2, "USB-C Cable" , 19.50));
		catalog.add(new Product(3, "Portable Charger", 45.80));
		result = findProductsAbovePrice(catalog, 30.0);
		for (Product item : result) {
			System.out.println("Product [ID: " + item.getId() + ", Name: " + item.getName() + ", Price: $" + item.getPrice() + "]");
		}
		System.out.println("Found " + result.size() + " product(s) above $30.0");
	}
}
