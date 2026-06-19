package com.ltc.codepoliscitestlearning.service;

import com.ltc.codepoliscitestlearning.dto.StudentRequestDto;
import com.ltc.codepoliscitestlearning.dto.StudentResponseDto;
import com.ltc.codepoliscitestlearning.entity.StudentEntity;
import com.ltc.codepoliscitestlearning.mapper.StudentMapper;
import com.ltc.codepoliscitestlearning.repo.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentTestService {
    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createStudentTest() {
        StudentRequestDto studentRequestDto = new StudentRequestDto("Ilham","Rufullayev");

        StudentEntity studentEntity = new StudentEntity(1L,"Ilham","Rufullayev");

        StudentResponseDto studentResponseDto = new StudentResponseDto(1L,"Ilham","Rufullayev");

        when(studentMapper.toEntity(studentRequestDto)).thenReturn(studentEntity);

        when(studentRepository.save(studentEntity)).thenReturn(studentEntity);

        when(studentMapper.toDto(studentEntity)).thenReturn(studentResponseDto);



        StudentResponseDto result = studentService.create(studentRequestDto);

        assertNotNull(result);

        assertEquals(1L, result.getId());
        assertEquals("Ilham", result.getName());
        assertEquals("Rufullayev", result.getSurname());


        verify(studentMapper).toEntity(studentRequestDto);
        verify(studentRepository).save(studentEntity);
        verify(studentMapper).toDto(studentEntity);
    }

}
