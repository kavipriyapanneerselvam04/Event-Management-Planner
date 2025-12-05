package com.example.project.crud3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class CountdownTimerServiceImpl implements CountdownTimerService {
    
    @Autowired
    private CountdownTimerRepository countdownTimerRepository;

    @Override
    public String startTimer(CountdownTimerDTO countdownTimerDTO) {
        CountdownTimer timer = new CountdownTimer();
        timer.setEventID(countdownTimerDTO.getEventID());
        timer.setRemainingTime(countdownTimerDTO.getRemainingTime());
        timer.setStatus("Running");
        countdownTimerRepository.save(timer);
        return "Countdown Timer started successfully";
    }

    @Override
    public String stopTimer(Long timerID) {
        Optional<CountdownTimer> timer = countdownTimerRepository.findById(timerID);
        if (timer.isPresent()) {
            CountdownTimer updatedTimer = timer.get();
            updatedTimer.setStatus("Stopped");
            countdownTimerRepository.save(updatedTimer);
            return "Countdown Timer stopped successfully";
        }
        return "Timer not found";
    }

    @Override
    public String resetTimer(Long timerID) {
        Optional<CountdownTimer> timer = countdownTimerRepository.findById(timerID);
        if (timer.isPresent()) {
            CountdownTimer updatedTimer = timer.get();
            updatedTimer.setRemainingTime(0L);
            updatedTimer.setStatus("Reset");
            countdownTimerRepository.save(updatedTimer);
            return "Countdown Timer reset successfully";
        }
        return "Timer not found";
    }

    @Override
    public Optional<CountdownTimer> getTimer(Long timerID) {
        return countdownTimerRepository.findById(timerID);
    }

    @Override
    public String deleteTimer(Long timerID) {
        if (countdownTimerRepository.existsById(timerID)) {
            countdownTimerRepository.deleteById(timerID);
            return "Countdown Timer deleted successfully";
        }
        return "Timer not found";
    }

   
    @Override
    public Page<CountdownTimer> getAllTimers(Pageable pageable) {
        return countdownTimerRepository.findAll(pageable);
    }

   
    @Override
    public List<CountdownTimer> getTimersByStatusStartingWith(String prefix) {
        return countdownTimerRepository.findByStatusStartingWith(prefix);
    }

    @Override
    public List<CountdownTimer> getTimersByStatusEndingWith(String suffix) {
        return countdownTimerRepository.findByStatusEndingWith(suffix);
    }

    @Override
    public List<CountdownTimer> getTimersByStatusContaining(String keyword) {
        return countdownTimerRepository.findByStatusContaining(keyword);
    }

    @Override
    public List<CountdownTimer> getTimersByStatusNot(String status) {
        return countdownTimerRepository.findByStatusNot(status);
    }
}
