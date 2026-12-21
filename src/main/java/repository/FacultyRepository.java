package repository; // укажите ваш пакет

import org.springframework.data.jpa.repository.JpaRepository;
import model.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {
}
