package com.toc.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.toc.entities.User;

public interface UserRepository extends JpaRepository<User,Long> {

	Optional<User> getByUsername(String username);

}
