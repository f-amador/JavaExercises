import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileProductLoader {
	public static void main(String[] args) {
		File input = new File("products.txt");
		List<Product> result = new ArrayList<Product>();
		try (Scanner myScanner = new Scanner(input)) {
			while (myScanner.hasNextLine()) {
				String line = myScanner.nextLine();
				String[] list = line.split(",");
				result.add(new Product(Integer.parseInt(list[0]), list[1], Double.parseDouble(list[2])));
			}
			for (Product item : result) {
				System.out.println("Product [ID: " + item.getId() + ", Name: " + item.getName() + ", Price: $" + item.getPrice() + "]");
			}
			System.out.println("Loaded " + result.size() + " products from file.");
		} catch (Exception e) {
			System.out.println("An error occurred");
			e.printStackTrace();
		}
	}
}
