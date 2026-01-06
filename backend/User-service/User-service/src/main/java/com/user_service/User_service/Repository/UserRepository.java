package com.user_service.User_service.Repository;

import com.user_service.User_service.Model.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Page findAll(Pageable pageable);

    @Query("""
       SELECT u FROM User u
       WHERE lower(u.firstname) LIKE lower(concat('%', :query, '%'))
          OR lower(u.lastname) LIKE lower(concat('%', :query, '%'))
          OR lower(u.email) LIKE lower(concat('%', :query, '%'))
       """)
    Page searchUsers(@Param("query") String query, Pageable pageable);

}
