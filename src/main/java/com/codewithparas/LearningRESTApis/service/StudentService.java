package com.codewithparas.LearningRESTApis.service;

import com.codewithparas.LearningRESTApis.DTO.ADDStudentRequestDTO;
import com.codewithparas.LearningRESTApis.DTO.StudentDTO;

import java.util.List;
import java.util.Map;

public interface StudentService {
     StudentDTO createNewStudent(ADDStudentRequestDTO addStudentRequestDTO);

    List<StudentDTO> getAllStudents();
     StudentDTO getStudentById(Long id);


    void deleteStudentById(Long id);

    StudentDTO updateStudent(Long id, ADDStudentRequestDTO addStudentRequestDTO);

    StudentDTO updatePartialStudent(Long id, Map<String, Object> updates);
}


