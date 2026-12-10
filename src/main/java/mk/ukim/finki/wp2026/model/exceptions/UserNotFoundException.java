package mk.ukim.finki.wp2026.model.exceptions;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String username) {
        super(String.format("User with username %s does not exist.", username));
    }
}
