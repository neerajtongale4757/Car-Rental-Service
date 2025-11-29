package com.project.springProj.controller;


import com.project.springProj.Cars;
import com.project.springProj.CarsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CarsController {

    @Autowired
    private CarsService service;

    @GetMapping("/cars")
    public ResponseEntity<List<Cars>> getAllCars(){
       return new ResponseEntity<>(service.getAllCars(), HttpStatus.OK) ;
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Cars> getProduct(@PathVariable int id) {

        Cars car = service.getCarsById(id);
        if (car != null) {
            return new ResponseEntity<>(car, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("product")
    public ResponseEntity<?> addProduct(@RequestPart Cars cars,
                                        @RequestPart MultipartFile imageFile){
        try {
            Cars cars1 = service.addCars(cars, imageFile);
            return new ResponseEntity<>(cars1, HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
