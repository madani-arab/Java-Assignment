package shuuriye.studentmsca231.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shuuriye.studentmsca231.Model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
