package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepo borrowRepo;

    @Override
    public Borrow addBorrow(Borrow borrow) {
        return borrowRepo.save(borrow);
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepo.findAll();
    }

    @Override
    public Borrow getBorrowById(Long id) {
        return borrowRepo.findById(id).orElseThrow();
    }

    @Override
    public Borrow updateBorrow(Long id, Borrow borrow) {
        Borrow existing = getBorrowById(id);
        existing.setBook(borrow.getBook());
        existing.setMember(borrow.getMember());
        existing.setBorrowDate(borrow.getBorrowDate());
        existing.setReturnDate(borrow.getReturnDate());
        return borrowRepo.save(existing);
    }

    @Override
    public void deleteBorrow(Long id) {
        borrowRepo.deleteById(id);
    }
}
