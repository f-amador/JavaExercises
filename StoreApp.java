import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StoreApp {
	private static List<Product> loadProductsFromFile(String filename) throws IOException {
		List<Product> database;	
		try {
			File input = new File(filename);
			Scanner myScanner = new Scanner(input);
			database = new ArrayList<Product>();
			while (myScanner.hasNextLine()) {
				String line = myScanner.nextLine();
				String[] res = line.split(",");
				if (res.length != 3) {
					myScanner.close();
					throw new IllegalArgumentException("Invalid line format: " + line);
				}
				database.add(new Product(Integer.parseInt(res[0]), res[1], Double.parseDouble(res[2])));
			}
			myScanner.close();
		}
		catch (Exception e) {
			System.err.println("ERROR: Couldn't load DataBase");
			return null;
		}
		return database;
	}



	public static void main(String[] args) {
		try {
			List<Product>  database = loadProductsFromFile("products.txt");
			while (true) {
			Scanner myScanner = new Scanner(System.in);
			System.out.println("==== Store Console ====");
			System.out.println("1. List all products");
			System.out.println("2. Find products above a price");
			System.out.println("3. Exit");
			String input = myScanner.nextLine();
			switch (Integer.getInteger(input)) {
				case 1:
					//List database;
					break;
				case 2:
					System.out.println("Enter minimum price: ");
					input = myScanner.nextLine();
					CatalogQuery.findProductsAbovePrice(database, Double.parseDouble(input));
				default:
					break;
			}

		}
		} catch (Exception e) {
			System.err.println("ERROR: " + e);
			return ;
		}
		
	}
}
