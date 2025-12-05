package es.cesguiro.testReactive.domain.service.impl;


import es.cesguiro.testReactive.domain.model.User;
import es.cesguiro.testReactive.domain.repository.UserRepository;
import es.cesguiro.testReactive.domain.service.UserService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Flux<User> getAll() {
        return userRepository.getAll();
    }
}
