package com.user_service.User_service.Repository;

import com.user_service.User_service.Model.User;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Page findAll(Pageable pageable);

    Page searchUsers(String query, Pageable pageable);
}
