package com.petmatch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petmatch.model.User;

public interface UserRepository extends JpaRepository<User, Long> {}
