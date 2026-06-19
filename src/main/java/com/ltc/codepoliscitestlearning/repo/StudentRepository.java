package com.ltc.codepoliscitestlearning.repo;

import com.ltc.codepoliscitestlearning.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {

}
