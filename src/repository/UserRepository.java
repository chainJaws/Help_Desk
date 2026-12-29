package src.repository;

import java.util.HashMap;
import java.util.Map;

import src.model.*;

public class UserRepository {
    private final Map<String, User> userStorage = new HashMap<>();

    public boolean findRegisterUsers(String login, String password){
        for(User us: userStorage.values()){
            if(us.getLogin().toLowerCase().equals(login) || us.getPassword().toLowerCase().equals(password)){
                return true;
            }
        }
        return false;
    }
    public void createAccount(User user){
        userStorage.putIfAbsent(user.getLogin(), user);
    }
}
