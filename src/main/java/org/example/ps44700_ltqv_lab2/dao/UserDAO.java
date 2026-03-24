package org.example.ps44700_ltqv_lab2.dao;

import org.example.ps44700_ltqv_lab2.entity.User; // Đã đổi lại thành User Entity của bạn
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDAO extends JpaRepository<User, String> {
}