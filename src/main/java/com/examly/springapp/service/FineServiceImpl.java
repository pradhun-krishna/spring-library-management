package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FineServiceImpl implements FineService {
    
    @Autowired
    private FineRepo fineRepo;

    @Override
    public Fine save(Fine fine) {
        return fineRepo.save(fine);
    }

    @Override
    public List<Fine> findAll() {
        return fineRepo.findAll();
    }

    @Override
    public Fine findById(Long id) {
        return fineRepo.findById(id).orElse(null);
    }

    @Override
    public Fine update(Long id, Fine fine) {
        if (fineRepo.existsById(id)) {
            fine.setFineId(id);
            return fineRepo.save(fine);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        fineRepo.deleteById(id);
    }
}