package com.codewithparas.LearningRESTApis.service.Impl;

import com.codewithparas.LearningRESTApis.DTO.ADDStudentRequestDTO;
import com.codewithparas.LearningRESTApis.DTO.StudentDTO;
import com.codewithparas.LearningRESTApis.entity.Student;
import com.codewithparas.LearningRESTApis.repository.StudentRepository;
import com.codewithparas.LearningRESTApis.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository ;
    private final ModelMapper modelMapper ;

    @Override
    public StudentDTO createNewStudent(ADDStudentRequestDTO addStudentRequestDTO) {
        Student newStudent = modelMapper.map(addStudentRequestDTO , Student.class);
        Student student =  studentRepository.save(newStudent);
        return modelMapper.map(student , StudentDTO.class);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDTO> studentDTOList = students
                .stream()
                .map(student -> new StudentDTO(
                        (int) student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .toList();
        return studentDTOList;
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id  ));
        StudentDTO studentDTO = modelMapper.map(student , StudentDTO.class) ;
        return modelMapper.map(student , StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exist by id ");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(Long id, ADDStudentRequestDTO addStudentRequestDTO) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not find with id" + id ));
        modelMapper.map(addStudentRequestDTO , student);
        student = studentRepository.save(student);
        return modelMapper.map(student , StudentDTO.class);

    }

    @Override
    public StudentDTO updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student not find with id" + id ));
        updates.forEach((field , value)->{
            switch (field){
                case "name" : student.setName((String) value);
                break;
                case "email": student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("FEILD IS NOT SUPPORTED");

            }
        });
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent , StudentDTO.class);

    }

}
