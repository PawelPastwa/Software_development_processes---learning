package com.example.IntegrationTesting.repository;

import com.example.IntegrationTesting.domain.StudentEntity;
import java.util.Date;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    StudentEntity findByName(String name);
    List<StudentEntity> findAll();
    StudentEntity findByBirthdayAfter(Date date);
    StudentEntity findByBirthdayBeforeAndName(Date date, String name);
}