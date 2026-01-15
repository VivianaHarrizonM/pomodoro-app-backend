package pomodoro_api.pomodoro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pomodoro_api.pomodoro.model.PomodoroSession;

import java.util.List;

public interface PomodoroSessionRepository
        extends JpaRepository<PomodoroSession, Long> {

  List<PomodoroSession> findByUserEmail(String userEmail);
}
