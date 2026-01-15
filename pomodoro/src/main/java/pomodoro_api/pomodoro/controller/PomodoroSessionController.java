package pomodoro_api.pomodoro.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pomodoro_api.pomodoro.model.PomodoroSession;
import pomodoro_api.pomodoro.repository.PomodoroSessionRepository;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/pomodoros")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // luego lo cerramos
public class PomodoroSessionController {

  private final PomodoroSessionRepository repository;

  @PostMapping
  public PomodoroSession save(@RequestBody PomodoroSession session) {
    session.setCompletedAt(OffsetDateTime.now());
    return repository.save(session);
  }


  @GetMapping("/{email}")
  public List<PomodoroSession> getByUser(@PathVariable String email) {
    return repository.findByUserEmail(email);
  }
}