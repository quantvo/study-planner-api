package no.quantv.study_planner_api;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCourseCode(String courseCode);

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByCourseCodeAndStatus(String courseCode, TaskStatus status);
}
