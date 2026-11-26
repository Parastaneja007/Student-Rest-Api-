package com.codewithparas.LearningRESTApis.controller;

import com.codewithparas.LearningRESTApis.DTO.ADDStudentRequestDTO;
import com.codewithparas.LearningRESTApis.DTO.StudentDTO;
import com.codewithparas.LearningRESTApis.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class studentController {

    private final StudentService studentService ;
    @GetMapping("/students")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return  ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }
    @GetMapping("/students/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id ){
        return  ResponseEntity.ok(studentService.getStudentById(id)) ;
    }
    @PostMapping("/students")
    public ResponseEntity<StudentDTO> createNewStudent (@RequestBody
    ADDStudentRequestDTO addStudentRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build() ;
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent (@PathVariable Long id , @RequestBody ADDStudentRequestDTO addStudentRequestDTO){
        return ResponseEntity.ok(studentService.updateStudent(id , addStudentRequestDTO));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updatePartialStudent (@PathVariable Long id ,
                                                            @RequestBody Map<String , Object> updates) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));

    }
}