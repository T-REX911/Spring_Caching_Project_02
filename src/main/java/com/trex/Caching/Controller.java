package com.trex.Caching;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/phones")
//@CrossOrigin(origins = "http://localhost:4200")
public class Controller {
    @Autowired
    Service service;
    @PostMapping("/add")
    public Model addPhone(@RequestBody PhoneDao dao){
        return service.addPhone(dao);
    }

    @PostMapping("/BulkAdd")
    public List<Model> addPhoneBulk(@RequestBody List<PhoneDao> dao){
        return service.addPhoneBulk(dao);
    }

    @GetMapping("/get")
    public List<Model> getAllPhones(){
        return service.getAllPhones();
    }

    @GetMapping("/get/{id}")
    public Model getPhoneById(@PathVariable long id){
        return service.getPhoneById(id);
    }

    @PutMapping("/update/{id}")
    public Model updatePhoneById(@RequestBody PhoneDao dao,@PathVariable long id){
        return service.updatePhoneById(dao,id);
    }

    @DeleteMapping("/delete/{id}")
    public String deletePhoneById(@PathVariable long id){
        return service.deletePhoneById(id);
    }
}
