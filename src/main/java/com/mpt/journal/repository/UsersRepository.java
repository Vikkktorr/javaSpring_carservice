package com.mpt.journal.repository;

import com.mpt.journal.model.UsersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsersRepository extends JpaRepository<UsersModel, Integer> {
    UsersModel findByEmail(String email);
    List<UsersModel> findBySurnameContainingIgnoreCase(String surname);
    List<UsersModel> findByNameContainingIgnoreCase(String name);
    List<UsersModel> findByRoleId(int roleId);
}
