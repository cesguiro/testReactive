package es.cesguiro.testReactive.domain.repository;

import es.cesguiro.testReactive.domain.model.User;
import reactor.core.publisher.Flux;

public interface UserRepository {

    Flux<User> getAll();
}
