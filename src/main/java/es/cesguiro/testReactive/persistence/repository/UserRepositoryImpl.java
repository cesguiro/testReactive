package es.cesguiro.testReactive.persistence.repository;


import es.cesguiro.testReactive.domain.model.User;
import es.cesguiro.testReactive.domain.repository.UserRepository;
import es.cesguiro.testReactive.persistence.dao.UserDao;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public Flux<User> getAll() {
        return Mono.fromCallable(userDao::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }
}
