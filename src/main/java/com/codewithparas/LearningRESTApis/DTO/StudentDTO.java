package com.codewithparas.LearningRESTApis.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor// it automatically creates constructor and getter setter and many more and reduce boilerplate code
@NoArgsConstructor
public class StudentDTO {
    private int id;
    private String name;
    private String email;

}
