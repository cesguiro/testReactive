package es.cesguiro.testReactive.persistence.dao;

import es.cesguiro.testReactive.domain.model.User;

import java.util.List;

public interface UserDao {

    List<User> findAll();
}
