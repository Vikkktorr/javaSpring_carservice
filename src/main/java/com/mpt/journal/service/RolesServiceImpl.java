//// Service:
//
//package com.mpt.journal.service;
//
//import com.mpt.journal.model.RolesModel;
//import com.mpt.journal.repository.RolesRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class RolesServiceImpl implements RolesService {
//
//    private final RolesRepository rolesRepository;
//
//    @Autowired
//    public RolesServiceImpl(RolesRepository rolesRepository) {
//        this.rolesRepository = rolesRepository;
//    }
//
//    public List<RolesModel> findAllRoles() {
//        return rolesRepository.findAll();
//    }
//
//    public RolesModel findRoleById(int id) {
//        return rolesRepository.findById(id).orElse(null);
//    }
//
//    public RolesModel addRole(RolesModel role) {
//        return rolesRepository.save(role);
//    }
//
//    public RolesModel updateRole(RolesModel role) {
//        return rolesRepository.save(role);
//    }
//
//    public void deleteRole(int id) {
//        rolesRepository.deleteById(id);
//    }
//
//    public List<RolesModel> findRolesByTitle(String title) {
//        return rolesRepository.findByTitleContainingIgnoreCase(title);
//    }
//
//    public RolesModel findRoleByTitle(String title) { return rolesRepository.findByTitle(title);}
//}
