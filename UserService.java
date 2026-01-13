import java.util.ArrayList;
import java.util.List;

public class UserService {
	private final List<UserDTO> userDatabase;

	public UserService() {
		this.userDatabase = new ArrayList<UserDTO>();
	}

	public UserDTO registerUser(String username, String email) {
		UserDTO user = new UserDTO(username, email);
		userDatabase.add(user);
		return user;
	}

	public UserDTO findUserByUsername(String username)
	{
		for (UserDTO user : userDatabase) {
			if (username.equals(user.getUsername())) {
				return user; 
			}
		}
		return null;
	}
}
