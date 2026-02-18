package user;

import java.util.ArrayList;

public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public void registerUser(String username, String password, String role) {
        users.add(new User(username, password, role));
        System.out.println("User Registered Successfully");
    }

    public User login(String username, String password) {

        for (User user : users) {
            if (user.getUsername().equals(username) &&
                user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }
}
