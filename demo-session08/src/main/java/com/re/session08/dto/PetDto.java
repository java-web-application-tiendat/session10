package com.re.session08.dto;

import com.re.session08.validator.PetCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PetDto {
    private int id;

    @NotBlank(message = "Tên thú cưng không được để trống")
    @Size(min = 2, max = 30, message = "Tên thú cưng phải từ 2 đến 30 ký tự")
    private String petName;

    @Min(value = 0, message = "Tuổi thú cưng phải >= 0")
    private int age;

    @NotBlank(message = "Mã thú cưng không được để trống")
    @PetCode
    private String petCode;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPetCode() { return petCode; }
    public void setPetCode(String petCode) { this.petCode = petCode; }
}
