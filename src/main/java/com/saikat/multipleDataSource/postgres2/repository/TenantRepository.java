package com.saikat.multipleDataSource.postgres2.repository;

import com.saikat.multipleDataSource.postgres2.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant,Integer> {
}
