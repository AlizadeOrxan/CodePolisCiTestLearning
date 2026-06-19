package com.ltc.codepoliscitestlearning.controller;

import com.ltc.codepoliscitestlearning.dto.StudentRequestDto;
import com.ltc.codepoliscitestlearning.dto.StudentResponseDto;
import com.ltc.codepoliscitestlearning.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping("/create")
    public ResponseEntity<StudentResponseDto> create(@RequestBody StudentRequestDto request){
        return ResponseEntity.ok(studentService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.findById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<StudentResponseDto>> getAll(){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(studentService.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@RequestParam Long id){
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentResponseDto> update(@PathVariable Long id,@RequestBody StudentRequestDto request){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(studentService.updateById(id,request));
    }

}
