package com.taskuserservice.repository;

import com.taskuserservice.userModel.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<User,String> {
    @Query("{email : ?0}")
    User findByEmail(String email);

}
