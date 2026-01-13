public class ApplicationRunner {
	public static void main(String[] args) {
		UserDTO user1 = new UserDTO("john_doe", "john@example.com");
		UserDTO user2 = new UserDTO("jane_smith", "jane@example.com");
		UserDTO user3 = new UserDTO("alex_jones", "alex@example.com");
		UserService service = new UserService();

		service.registerUser(user1.getUsername(), user1.getEmail());
		service.registerUser(user2.getUsername(), user2.getEmail());
		service.registerUser(user3.getUsername(), user3.getEmail());

		UserDTO search;
		search = service.findUserByUsername("jane_smith");
		if (search != null) {
			System.out.println("User found: " + search.getUsername() + " - " + search.getEmail());
		}
		else
			System.out.println("User not found.");
	}
}
