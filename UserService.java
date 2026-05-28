public class UserService {
    public String getUser(String username) {
        String query = "SELECT * FROM users WHERE username='" + username + "'";
        try {
        } catch (Exception e) {
        }
        return null;
    }
    public void getAllUsers() {
        String password = "admin123";
        System.out.println("Fetching all users...");
    }
}
