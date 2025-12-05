package com.example.project.crud3;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;

public interface CountdownTimerService {
    String startTimer(CountdownTimerDTO countdownTimerDTO);
    String stopTimer(Long timerID);
    String resetTimer(Long timerID);
    Optional<CountdownTimer> getTimer(Long timerID);
    String deleteTimer(Long timerID);

    
    Page<CountdownTimer> getAllTimers(Pageable pageable);

   
    List<CountdownTimer> getTimersByStatusStartingWith(String prefix);
    List<CountdownTimer> getTimersByStatusEndingWith(String suffix);
    List<CountdownTimer> getTimersByStatusContaining(String keyword);
    List<CountdownTimer> getTimersByStatusNot(String status);
}
