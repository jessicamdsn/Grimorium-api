package com.Grimorium.grimorium_api.models.response;

import com.Grimorium.grimorium_api.entity.Users;

public class CreateUserResponseDto {

    private String name;
    private String email;
    private String password;
    private String departmentName;

    public CreateUserResponseDto(String name, String email, String password, String departmentName) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.departmentName = departmentName;
    }

    public CreateUserResponseDto(Users User) {

        this.name = User.getName();
        this.email = User.getEmail();
        this.password = User.getPassword();
        this.departmentName = User.getDepartment().getName();
    }

    public CreateUserResponseDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

}
