package es.cesguiro.testReactive.domain.service;

import es.cesguiro.testReactive.domain.model.User;
import reactor.core.publisher.Flux;

public interface UserService {

    Flux<User> getAll();
}
