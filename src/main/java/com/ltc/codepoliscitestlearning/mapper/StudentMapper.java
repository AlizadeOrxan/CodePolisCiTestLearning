package com.ltc.codepoliscitestlearning.mapper;

import com.ltc.codepoliscitestlearning.dto.StudentRequestDto;
import com.ltc.codepoliscitestlearning.dto.StudentResponseDto;
import com.ltc.codepoliscitestlearning.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(target = "id", ignore = true)
    StudentEntity toEntity(StudentRequestDto request);

    StudentResponseDto toDto(StudentEntity entity);
    @Mapping(target = "id", ignore = true)
    void  update(StudentRequestDto request, @MappingTarget StudentEntity entity);
}
