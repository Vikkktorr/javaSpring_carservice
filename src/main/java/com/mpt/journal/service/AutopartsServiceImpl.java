package com.mpt.journal.service;

import com.mpt.journal.model.AutopartsModel;
import com.mpt.journal.repository.AutopartsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutopartsServiceImpl implements AutopartsService {

    private final AutopartsRepository autopartsRepository;

    @Autowired
    public AutopartsServiceImpl(AutopartsRepository autopartsRepository) {
        this.autopartsRepository = autopartsRepository;
    }

    public List<AutopartsModel> findAllAutoparts() {
        return autopartsRepository.findAll();
    }

    public AutopartsModel findAutopartById(int id) {
        return autopartsRepository.findById(id).orElse(null);
    }

    public AutopartsModel addAutopart(AutopartsModel autopart) {
        return autopartsRepository.save(autopart);
    }

    public AutopartsModel updateAutopart(AutopartsModel autopart) {
        return autopartsRepository.save(autopart);
    }

    public void deleteAutopart(int id) {
        autopartsRepository.deleteById(id);
    }

    public List<AutopartsModel> findAutopartsByTitle(String title) {
        return autopartsRepository.findByTitleContainingIgnoreCase(title);
    }
}