package com.ltc.codepoliscitestlearning.service;

import com.ltc.codepoliscitestlearning.dto.StudentRequestDto;
import com.ltc.codepoliscitestlearning.dto.StudentResponseDto;
import com.ltc.codepoliscitestlearning.entity.StudentEntity;
import com.ltc.codepoliscitestlearning.mapper.StudentMapper;
import com.ltc.codepoliscitestlearning.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private  final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponseDto create(StudentRequestDto request){
        StudentEntity student = studentMapper.toEntity(request);
        return  studentMapper.toDto(studentRepository.save(student));

//        StudentEntity save = studentRepository.save(student);

    }

    public StudentResponseDto findById(Long id) {
        StudentEntity student = studentRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Student not found!")
        );

        return studentMapper.toDto(student);
    }

    public List<StudentResponseDto> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .toList();

//        List<StudentEntity> all = studentRepository.findAll();
//        return all.stream().map(studentMapper::toDto).toList();
    }

    public StudentResponseDto updateById(Long id,StudentRequestDto request){
        StudentEntity student = studentRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Student not found!")
        );

        studentMapper.update(request,student);

        return studentMapper.toDto(studentRepository.save(student));
    }

    public void deleteById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new RuntimeException("Student not found!");
        }
        studentRepository.deleteById(id);
    }

}
