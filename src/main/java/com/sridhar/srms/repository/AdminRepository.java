package com.sridhar.srms.repository;

import com.sridhar.srms.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link Admin}, with a derived query used
 * to validate login credentials.
 */
@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByUsernameAndPassword(String username, String password);

    boolean existsByUsername(String username);
}
