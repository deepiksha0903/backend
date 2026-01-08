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
    public Fine addFine(Fine fine) {
        return fineRepo.save(fine);
    }

    @Override
    public List<Fine> getAllFines() {
        return fineRepo.findAll();
    }

    @Override
    public Fine getFineById(Long id) {
        return fineRepo.findById(id).orElseThrow();
    }

    @Override
    public Fine updateFine(Long id, Fine fine) {
        Fine existing = getFineById(id);
        existing.setBorrow(fine.getBorrow());
        existing.setAmount(fine.getAmount());
        existing.setPaid(fine.getPaid());
        return fineRepo.save(existing);
    }

    @Override
    public void deleteFine(Long id) {
        fineRepo.deleteById(id);
    }
}
