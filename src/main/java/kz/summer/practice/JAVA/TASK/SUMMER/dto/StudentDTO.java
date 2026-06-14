package kz.summer.practice.JAVA.TASK.SUMMER.dto; // Проверьте, чтобы пакет соответствовал вашей структуре

import lombok.Data;

@Data
public class StudentDTO {
    private Integer id;
    private String name;
    private int age;

    public StudentDTO(Integer id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}