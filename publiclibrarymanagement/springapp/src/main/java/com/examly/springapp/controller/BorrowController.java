package com.examly.springapp.controller;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    
    @PostMapping
    public ResponseEntity<Borrow> createBorrow(@RequestBody Borrow borrow) {
        return new ResponseEntity<>(borrowService.addBorrow(borrow), HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<Borrow>> getAllBorrows() {
        return new ResponseEntity<>(borrowService.getAllBorrows(), HttpStatus.OK);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Borrow> getBorrowById(@PathVariable Long id) {
        return new ResponseEntity<>(borrowService.getBorrowById(id), HttpStatus.OK);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Borrow> updateBorrow(
            @PathVariable Long id,
            @RequestBody Borrow borrow) {
        return new ResponseEntity<>(borrowService.updateBorrow(id, borrow), HttpStatus.OK);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorrow(@PathVariable Long id) {
        borrowService.deleteBorrow(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
