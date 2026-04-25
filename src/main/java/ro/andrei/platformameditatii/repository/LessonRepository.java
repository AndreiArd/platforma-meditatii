package ro.andrei.platformameditatii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.andrei.platformameditatii.model.Lesson;

// interface for database operations related to the lesson entity
public interface LessonRepository extends JpaRepository<Lesson, Long> {
}