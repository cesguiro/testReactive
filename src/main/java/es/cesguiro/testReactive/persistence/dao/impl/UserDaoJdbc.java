package es.cesguiro.testReactive.persistence.dao.impl;

import es.cesguiro.testReactive.domain.model.User;
import es.cesguiro.testReactive.persistence.dao.UserDao;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserDaoJdbc implements UserDao {

    List<User> users = List.of(
            new User(1L, "user1", "user1@mail.com", "user1"),
            new User(2L, "user2", "user2@mail.com", "user2"),
            new User(3L, "user3", "user3@mail.com", "user3"),
            new User(4L, "user4", "user4@mail.com", "user4"),
            new User(5L, "user5", "user5@mail.com", "user5")
    );

    @Override
    public List<User> findAll(){
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            System.out.println("Exception");
        }
        return users;
    }
}
