package com.examly.springapp.controller;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    @PostMapping
    public ResponseEntity<Fine> createFine(@RequestBody Fine fine) {
        return new ResponseEntity<>(fineService.addFine(fine), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        return new ResponseEntity<>(fineService.getAllFines(), HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        return new ResponseEntity<>(fineService.getFineById(id), HttpStatus.OK);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Fine> updateFine(
            @PathVariable Long id,
            @RequestBody Fine fine) {
        return new ResponseEntity<>(fineService.updateFine(id, fine), HttpStatus.OK);
    }

 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable Long id) {
        fineService.deleteFine(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
