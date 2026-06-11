package edu.miu.cs.lab10b.studentmgmt.repository;

import edu.miu.cs.lab10b.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
