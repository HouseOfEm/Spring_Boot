package com.codewithmosh.store;
import com.codewithmosh.store.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public UserService(UserRepository userRepository, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public void registerUser(User user) throws IllegalStateException {
        if(userRepository.findByEmail(user.getEmail()) != null) {
            throw new IllegalStateException("User with email " + user.getEmail() + "already exists.");
        }

        userRepository.save(user);
        notificationService.send("You registered successfully!", user.getEmail());
    }
}
