package src.repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import src.model.*;

public class UserRepository {
    private final Map<String, User> userStorage = new HashMap<>();

    public void createAccount(User user){
        userStorage.putIfAbsent(user.getLogin(), user);
    }
    public Optional<User> findByLogin (String login){
        return Optional.ofNullable(userStorage.get(login));
    }
}
