package mk.ukim.finki.wp2026.service.impl;

import mk.ukim.finki.wp2026.model.User;
import mk.ukim.finki.wp2026.model.exceptions.InvalidArgumentsException;
import mk.ukim.finki.wp2026.model.exceptions.InvalidUserCredentialsException;
import mk.ukim.finki.wp2026.model.exceptions.PasswordsDoNotMatchException;
import mk.ukim.finki.wp2026.repository.UserRepository;
import mk.ukim.finki.wp2026.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new InvalidArgumentsException("Username or password is invalid!");
        }
        return userRepository.findByUsernameAndPassword(username, password)
                .orElseThrow(InvalidUserCredentialsException::new);
    }

    @Override
    public User register(String username, String password, String repeatPassword, String name, String surname) {
        if (username == null || username.isBlank() ||
                password == null || password.isBlank() ||
                repeatPassword == null || repeatPassword.isBlank() ||
                name == null || name.isBlank() ||
                surname == null || surname.isBlank()) {
            throw new InvalidArgumentsException("Username or password are invalid or repeat password failed!");
        }
        if (!password.equals(repeatPassword)) {
            throw new PasswordsDoNotMatchException();
        }
        return userRepository.save(new User(username, password, name, surname));
    }
}
