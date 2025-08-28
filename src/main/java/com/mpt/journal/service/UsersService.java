package com.mpt.journal.service;

import com.mpt.journal.model.UsersModel;

import java.util.List;

public interface UsersService {
    List<UsersModel> findAllUsers();
    UsersModel findUserById(int id);
    UsersModel addUser(UsersModel user);
    UsersModel updateUser(UsersModel user);
    void deleteUser(int id);
    UsersModel findUserByEmail(String email);
    List<UsersModel> findUsersBySurname(String surname);
    List<UsersModel> findUsersByName(String name);
    List<UsersModel> findUsersByRoleId(int roleId);
}