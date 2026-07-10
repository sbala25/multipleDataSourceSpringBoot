package com.saikat.multipleDataSource.postgres2.service;

import com.saikat.multipleDataSource.postgres2.entity.Tenant;
import com.saikat.multipleDataSource.postgres2.repository.TenantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    @Autowired
    private TenantRepository tenantRepository;

    public List<Tenant> getAll(){
        return tenantRepository.findAll();
    }

    public Tenant getById(Integer id) {
        return tenantRepository.findById(id).orElseThrow(() -> new RuntimeException("Tenant not found"));
    }

    public Tenant save(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public Tenant update(Integer id, Tenant tenant) {
        Tenant t = tenantRepository.findById(id).orElseThrow(() -> new RuntimeException("Tenant not found"));
        t.setName(tenant.getName());
        t.setEmail(tenant.getEmail());
        return tenantRepository.save(t);
    }

    public void delete(Integer id) {
        tenantRepository.deleteById(id);
    }
}
