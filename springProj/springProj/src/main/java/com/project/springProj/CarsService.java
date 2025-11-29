package com.project.springProj;

import com.project.springProj.repo.CarsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class CarsService {
    @Autowired
    private CarsRepo repo;

    public List<Cars> getAllCars(){return repo.findAll();}

    public Cars getCarsById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Cars addCars(Cars cars, MultipartFile imageFile) throws IOException {
        cars.setImageName(imageFile.getOriginalFilename());  // ✅ capital I
        cars.setImageType(imageFile.getContentType());       // ✅ capital I
        cars.setImageData(imageFile.getBytes());             // ✅ capital I
        return repo.save(cars);
    }
}
