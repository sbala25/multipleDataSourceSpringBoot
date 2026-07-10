package com.saikat.multipleDataSource.controller;

import com.saikat.multipleDataSource.mysql.entity.Student;
import com.saikat.multipleDataSource.postgres2.entity.Tenant;
import com.saikat.multipleDataSource.postgres2.service.TenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tenants")
public class TenantController {

    @Autowired
    private TenantService tenantService;

    @GetMapping
    public List<Tenant> getAll(){
        return tenantService.getAll();
    }

    @GetMapping("/{id}")
    public Tenant getById(@PathVariable int id){
        return tenantService.getById(id);
    }

    @PostMapping
    public Tenant save(@RequestBody Tenant tenant){
        return tenantService.save(tenant);
    }

    @PutMapping("/{id}")
    public Tenant update(@PathVariable Integer id, @RequestBody Tenant tenant){
        return tenantService.update(id, tenant);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        tenantService.delete(id);
    }
}
