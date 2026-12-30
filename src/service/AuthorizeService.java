package src.service;

import java.util.Optional;
import src.model.User;

import src.repository.UserRepository;

public class AuthorizeService {
    private final UserRepository userStor;

    public AuthorizeService(UserRepository userStor){
        this.userStor = userStor;
    }

    public Optional<User> login (String login, String password){
        Optional<User> user = userStor.findByLogin(login);
        return user.filter(us -> us.checkPassword(password));
    }
}
