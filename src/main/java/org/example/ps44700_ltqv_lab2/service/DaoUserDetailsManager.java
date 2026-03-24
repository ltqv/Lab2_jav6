package org.example.ps44700_ltqv_lab2.service;


import org.example.ps44700_ltqv_lab2.dao.UserDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class DaoUserDetailsManager implements UserDetailsService {

    @Autowired
    UserDAO dao;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Lấy thông tin User từ Database thông qua DAO
        org.example.ps44700_ltqv_lab2.entity.User user = dao.findById(username).get();
        String password = user.getPassword();

        // Lấy danh sách các role (cắt bỏ chữ ROLE_ ở đầu nếu có theo cấu trúc dữ liệu bài lab)
        String[] roles = user.getUserRoles().stream()
                .map(ur -> ur.getRole().getId().substring(5))
                .toList().toArray(String[]::new);

        return org.springframework.security.core.userdetails.User
                .withUsername(username)
                .password(password)
                .roles(roles)
                .build();
    }
}