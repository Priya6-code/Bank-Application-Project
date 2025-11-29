package com.demo.bank.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.bank.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	 Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}

