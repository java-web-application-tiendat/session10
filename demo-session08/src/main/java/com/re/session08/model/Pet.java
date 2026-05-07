package com.re.session08.model;

public class Pet {
    private int id;
    private String petName;
    private int age;
    private String petCode;

    public Pet(int id, String petName, int age, String petCode) {
        this.id = id;
        this.petName = petName;
        this.age = age;
        this.petCode = petCode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPetCode() {
        return petCode;
    }

    public void setPetCode(String petCode) {
        this.petCode = petCode;
    }
}
