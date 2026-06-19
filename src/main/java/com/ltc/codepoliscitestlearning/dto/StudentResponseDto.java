package com.ltc.codepoliscitestlearning.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentResponseDto {
    Long id;
    String name;
    String surname;
}
