package org.example.ps44700_ltqv_lab2.dao;


import org.example.ps44700_ltqv_lab2.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleDAO extends JpaRepository<UserRole, Long> {
}