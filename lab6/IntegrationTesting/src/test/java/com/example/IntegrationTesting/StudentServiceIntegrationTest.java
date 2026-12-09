package com.example.IntegrationTesting;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.IntegrationTesting.domain.StudentEntity;
import com.example.IntegrationTesting.repository.StudentRepository;
import com.example.IntegrationTesting.service.StudentService;
import java.util.Date;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class StudentServiceIntegrationTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void cleanUp() {
        studentRepository.deleteAll();
    }

    @Test
    public void whenSaveStudent_thenFindByIdReturnsStudent() {
        StudentEntity saved = studentService.save(new StudentEntity(null, "Anna Nowak", new Date()));

        StudentEntity found = studentService.getStudentById(saved.getId());

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Anna Nowak");
    }

    @Test
    public void whenSaveStudent_thenFindByNameReturnsStudent() {
        studentService.save(new StudentEntity(null, "Jan Kowalski", new Date()));

        StudentEntity found = studentService.getStudentByName("Jan Kowalski");

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Jan Kowalski");
    }

    @Test
    public void whenStudentSaved_thenExistsReturnsTrueAndFalseForUnknown() {
        studentService.save(new StudentEntity(null, "Piotr Zielinski", new Date()));

        assertThat(studentService.exists("Piotr Zielinski")).isTrue();
        assertThat(studentService.exists("Nieistniejacy Student")).isFalse();
    }
}