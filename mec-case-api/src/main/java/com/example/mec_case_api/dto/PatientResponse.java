package com.example.mec_case_api.dto;

public class PatientResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private int age;

    public PatientResponse(Long id, String firstName, String lastName, int age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }
}