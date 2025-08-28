package com.mpt.journal.service;

import com.mpt.journal.model.UsersModel;
import com.mpt.journal.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersServiceImpl implements UsersService {

    private final UsersRepository usersRepository;

    @Autowired
    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public List<UsersModel> findAllUsers() {
        return usersRepository.findAll();
    }

    public UsersModel findUserById(int id) {
        return usersRepository.findById(id).orElse(null);
    }

    public UsersModel addUser(UsersModel user) {
        return usersRepository.save(user);
    }

    public UsersModel updateUser(UsersModel user) {
        return usersRepository.save(user);
    }

    public void deleteUser(int id) {
        usersRepository.deleteById(id);
    }

    public UsersModel findUserByEmail(String email) {
        return usersRepository.findByEmail(email);
    }

    public List<UsersModel> findUsersBySurname(String surname) {
        return usersRepository.findBySurnameContainingIgnoreCase(surname);
    }

    public List<UsersModel> findUsersByName(String name) {
        return usersRepository.findByNameContainingIgnoreCase(name);
    }

    public List<UsersModel> findUsersByRoleId(int roleId) {
        return usersRepository.findByRoleId(roleId);
    }
}
