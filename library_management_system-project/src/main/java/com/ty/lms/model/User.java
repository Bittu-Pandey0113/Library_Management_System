package com.ty.lms.model;

public class User {

    private int id;
    private String name;
    private String email;
    private String contact;
    private String gender;
    private String role;
    private String password;

    public User() {
    }

    public User(String name,String email,String contact,String gender,String role,String password) {
       
    	this.name = name;
        this.email = email;
        this.contact = contact;
        this.gender = gender;
        this.role = role;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getContact() {
        return contact;
    }

    public String getGender() {
        return gender;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }
}