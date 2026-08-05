package org.river.oem.repository;

import org.river.oem.entity.User;
import org.river.oem.enums.ROLE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String username);

    Optional<User> findByPhoneNumber(String phoneNumber);

    boolean existsByRole(ROLE role);

    List<User> findByParentId(Long parentId);
}