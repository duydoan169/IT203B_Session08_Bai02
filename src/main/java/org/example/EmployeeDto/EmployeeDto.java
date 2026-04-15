package org.example.EmployeeDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDto {
    @NotBlank(message = "Tên nhân viên không được để trống")
    private String name;

    @NotNull(message = "Vui lòng nhập tuổi")
    @Min(value = 18, message = "Nhân viên phải từ 18 tuổi trở lên")
    private Integer age;


    public EmployeeDto() {}

    public EmployeeDto(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}