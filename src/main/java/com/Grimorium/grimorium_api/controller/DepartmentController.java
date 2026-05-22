package com.Grimorium.grimorium_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Grimorium.grimorium_api.entity.Department;
import com.Grimorium.grimorium_api.models.response.MessageResponse;
import com.Grimorium.grimorium_api.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/create")
    public ResponseEntity<Object> createUser(@RequestBody Department newDepartment ){
        Department department = departmentService.creatDepartment(newDepartment);
        return ResponseEntity.ok().body(department);
    }

    @GetMapping("/all")
    public ResponseEntity<Object> findAllDepartments(){
        List<Department> department = departmentService.findAllDepartments();
        return ResponseEntity.ok().body(department);
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<Object> findOneDepartment(@PathVariable("departmentId") int departmentId){
        Department department = departmentService.findOneDepartment(departmentId);
        return ResponseEntity.ok().body(department);
    }

    @PutMapping("/update")
    public ResponseEntity<Object> updateDepartment(@RequestBody Department departmentUpdated){
        Department department = departmentService.updateDepartment(departmentUpdated);
        return ResponseEntity.ok().body(department);
    }
    @DeleteMapping("/delete/{departmentId}")
    public ResponseEntity<Object> deleteDepartments(@PathVariable("departmentId")int departmentId){
        departmentService.deleteDepartments(departmentId);
        return ResponseEntity.ok(new MessageResponse("Excluido!"));
    }
}
