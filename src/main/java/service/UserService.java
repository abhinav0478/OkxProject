package service;

import org.springframework.stereotype.Service;

import dao.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public boolean login(
            String username,
            String password) {

        return repository.findByUsername(username)
                .map(user ->
                        user.getPassword()
                                .equals(password))
                .orElse(false);
    }
}