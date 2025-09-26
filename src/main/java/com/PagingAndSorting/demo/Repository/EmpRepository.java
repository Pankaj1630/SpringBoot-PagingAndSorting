package com.PagingAndSorting.demo.Repository;

import com.PagingAndSorting.demo.Model.EmployeeExmp;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepository extends JpaRepository<EmployeeExmp, Integer> {
    Page<EmployeeExmp> findByName(String name, Pageable pageable);
}
