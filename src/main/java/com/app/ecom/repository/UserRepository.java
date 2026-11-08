package com.app.ecom.repository;
import com.app.ecom.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
// Provides CRUD operations (save, findById, findAll, etc.) for User, backed by Spring Data JPA

public interface UserRepository extends JpaRepository<User, Long> {//Give Entity and PRIMARY KEY Type

}

