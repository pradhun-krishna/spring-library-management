package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import java.util.List;

public interface FineService {
    Fine save(Fine fine);
    List<Fine> findAll();
    Fine findById(Long id);
    Fine update(Long id, Fine fine);
    void deleteById(Long id);
}