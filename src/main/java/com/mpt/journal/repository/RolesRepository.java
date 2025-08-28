//// Repository:
//
//package com.mpt.journal.repository;
//
//import com.mpt.journal.model.RolesModel;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface RolesRepository extends JpaRepository<RolesModel, Integer> {
//    List<RolesModel> findByTitleContainingIgnoreCase(String title);
//    RolesModel findByTitle(String title);
//}
