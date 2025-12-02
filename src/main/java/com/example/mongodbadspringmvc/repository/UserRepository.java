package com.example.mongodbadspringmvc.repository;


import com.example.mongodbadspringmvc.domain.User;
import com.example.mongodbadspringmvc.filter.FilterableRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String>,
        FilterableRepository<User> {

    @Query("{name: {$eq: ?0}}")
    List<User> filterByName(String name);

    @Query("{ $or: [{ city: ?0 }, { age: { $lt: ?1 } }] }")
    List<User> filter(String city, Integer age);

}