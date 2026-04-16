package model;

import utils.IdGenerator;

import java.time.LocalDate;


public abstract class User {
    private String userId;
    private String name;
    private String gender;
    private LocalDate age;
    private String phnNo;
    private String emailId;
    private String password;
    private Role role;
    public enum Role{
        ADMIN,
        DOCTOR,
        NURSE,
        PATIENT,
        RECEPTIONIST
    };

    public User(String name, String gender, LocalDate age, String phnNo, String emailId, String password){
        this.userId = IdGenerator.generateUserId();
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phnNo =phnNo;
        this.emailId = emailId;
        this.password = password;
        this.role = Role.PATIENT;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getAge() {
        return age;
    }

    public String getPhnNo() {
        return phnNo;
    }

    public void setPhnNo(String phnNo) {
        this.phnNo = phnNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    @Override
    public String toString() {
        return userId+" | "+name+" | "+age+" | "+gender+" | "+ phnNo;
    }

}


