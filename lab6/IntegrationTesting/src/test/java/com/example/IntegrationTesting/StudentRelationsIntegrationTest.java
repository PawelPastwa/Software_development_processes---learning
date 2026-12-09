package com.example.IntegrationTesting;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.IntegrationTesting.domain.StudentEntity;
import com.example.IntegrationTesting.domain.StudentGroup;
import com.example.IntegrationTesting.domain.StudentMark;
import com.example.IntegrationTesting.repository.StudentGroupRepository;
import com.example.IntegrationTesting.repository.StudentMarkRepository;
import com.example.IntegrationTesting.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

//zapis studenta z ocenami oraz odczyt grupy dziekańskiej ze studentami

@SpringBootTest
@TestPropertySource(locations = "classpath:application-integrationtest.properties")
@Transactional
public class StudentRelationsIntegrationTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentGroupRepository groupRepository;

    @Autowired
    private StudentMarkRepository markRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    public void whenSaveStudentWithMarks_thenCanRetrieveMarksFromDatabase() {
        StudentEntity student = studentRepository.save(new StudentEntity(null, "Adam Nowak", new Date()));
        markRepository.save(new StudentMark(5.0, student));
        markRepository.save(new StudentMark(4.5, student));

        entityManager.flush();
        entityManager.clear();

        List<StudentMark> retrievedMarks = markRepository.findByStudentId(student.getId());

        assertThat(retrievedMarks).hasSize(2);
        assertThat(retrievedMarks)
                .extracting(StudentMark::getMarkValue)
                .containsExactlyInAnyOrder(5.0, 4.5);
        assertThat(retrievedMarks.get(0).getStudent().getName()).isEqualTo("Adam Nowak");
    }

    @Test
    public void whenSaveGroupWithStudents_thenCanRetrieveGroupWithStudents() {
        StudentGroup group = new StudentGroup("Grupa 1.1");
        group.getStudents().add(new StudentEntity(null, "Jan Kowalski", new Date()));
        group.getStudents().add(new StudentEntity(null, "Ewa Wisniewska", new Date()));

        StudentGroup savedGroup = groupRepository.save(group);

        entityManager.flush();
        entityManager.clear();

        StudentGroup retrievedGroup = groupRepository.findById(savedGroup.getId()).orElse(null);

        assertThat(retrievedGroup).isNotNull();
        assertThat(retrievedGroup.getGroupName()).isEqualTo("Grupa 1.1");
        assertThat(retrievedGroup.getStudents())
                .extracting(StudentEntity::getName)
                .containsExactlyInAnyOrder("Jan Kowalski", "Ewa Wisniewska");
    }
}