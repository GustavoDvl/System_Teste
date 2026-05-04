package com.gustavosystem.system.repositories;

import com.gustavosystem.system.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
