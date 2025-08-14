package com.pluralsight.jobportal.repository;

import com.pluralsight.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
