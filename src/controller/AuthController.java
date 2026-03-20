package controller;

import dao.UserDAO;
import model.User;

public class AuthController {
    private final UserDAO userDAO = new UserDAO();

    public User login(String usernameOrEmail, String password, String role) {
        return userDAO.login(usernameOrEmail, password, role);
    }

    public boolean register(User user) {
        return userDAO.register(user);
    }
}
