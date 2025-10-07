package com.trex.Caching;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@Slf4j
public class Service {
    @Autowired
    Repository repository;

    @CachePut(value = "Phone", key = "#result.id")
    public Model addPhone(PhoneDao dao) {
        Model model= new Model();
        model.setName(dao.getName());
        model.setPrice(dao.getPrice());

        return repository.save(model);
    }

    public List<Model> addPhoneBulk(List<PhoneDao> dao) {
        return dao.stream()
                .map(phone -> {
                    Model model = new Model();
                    model.setName(phone.getName());
                    model.setPrice(phone.getPrice());
                    return repository.save(model);   // return the saved model
                })
                .collect(Collectors.toList());       // collect into a list
    }

    public List<Model> getAllPhones() {
        //log.info(repository.findAll().toString());
        return repository.findAll();
    }
    @Cacheable(value = "Phone" , key = "#id")
    public Model getPhoneById(long id) {
        log.info("Get Phone data using db");
        return repository.findById(id).orElse(new Model());
    }

    @CachePut(value = "Phone" , key = "#id")
    @Transactional
    public Model updatePhoneById(PhoneDao dao,long id) {
        Model phone = repository.findById(id).orElse(null);

        phone.setName(dao.getName());
        phone.setPrice(dao.getPrice());

        return repository.save(phone);
    }

    @CacheEvict(value = "Phone" , key = "#id")
    @Transactional
    public String deletePhoneById(long id) {
        repository.deleteById(id);
        return "Deleted :" + id;
    }
}
