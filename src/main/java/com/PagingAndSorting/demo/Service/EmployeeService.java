package com.PagingAndSorting.demo.Service;

import com.PagingAndSorting.demo.Model.EmployeeExmp;
import com.PagingAndSorting.demo.Repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmpRepository repository;
    public List<EmployeeExmp> getAllEmployee(Pageable pageable,String search)
    {
        if(search == null)
        {

        return repository.findAll(pageable).getContent();
        }
        else {
            return repository.findByName(search,pageable).getContent();
        }
    }
}
