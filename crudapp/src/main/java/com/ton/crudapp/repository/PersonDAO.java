package com.ton.crudapp.repository;

import com.ton.crudapp.entity.Person;

import java.util.List;

public interface PersonDAO {
    void save(Person person);
    void delete(Integer id);
    Person findUser(Integer id);
    List<Person> getAll();
    void update(Person person);
}
