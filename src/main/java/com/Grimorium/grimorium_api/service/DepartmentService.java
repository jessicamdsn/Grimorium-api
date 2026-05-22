package com.Grimorium.grimorium_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Grimorium.grimorium_api.entity.Department;
import com.Grimorium.grimorium_api.repository.DepartmentRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department creatDepartment(Department newDepartment){
        Department department = new Department();
        department.setName(newDepartment.getName());
        department.setDescription(newDepartment.getDescription());
        department.setActive(newDepartment.isActive());
        return departmentRepository.save(department);
    }

    public List<Department> findAllDepartments(){
        return departmentRepository.findAll();
    }

    public Department findOneDepartment(int id){
        if(departmentRepository.findById(id).isPresent()){
           return departmentRepository.findById(id).get(); 
        }else{
            return null;
        }
    }

    public Department updateDepartment(Department departmentUpdated){
        Department department = findOneDepartment(departmentUpdated.getId());
        department.setName(departmentUpdated.getName());
        department.setDescription(departmentUpdated.getDescription());
        department.setActive(departmentUpdated.isActive());
        return departmentRepository.save(department);
    }

    public void deleteDepartments(int departmentId){
        departmentRepository.deleteById(departmentId);
    }
}
