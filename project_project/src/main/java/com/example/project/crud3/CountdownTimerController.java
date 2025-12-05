package com.example.project.crud3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/timers")
@CrossOrigin(allowedHeaders = "*")
public class CountdownTimerController {

    @Autowired
    private CountdownTimerService countdownTimerService;

    @PostMapping("/start")
    public String startTimer(@RequestBody CountdownTimerDTO countdownTimerDTO) {
        return countdownTimerService.startTimer(countdownTimerDTO);
    }

    @PutMapping("/stop/{id}")
    public String stopTimer(@PathVariable Long id) {
        return countdownTimerService.stopTimer(id);
    }

    @PutMapping("/reset/{id}")
    public String resetTimer(@PathVariable Long id) {
        return countdownTimerService.resetTimer(id);
    }

    @GetMapping("/get/{id}")
    public Optional<CountdownTimer> getTimer(@PathVariable Long id) {
        return countdownTimerService.getTimer(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTimer(@PathVariable Long id) {
        return countdownTimerService.deleteTimer(id);
    }

    
    @GetMapping("/all")
    public Page<CountdownTimer> getAllTimers(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "5") int size) {
        return countdownTimerService.getAllTimers(PageRequest.of(page, size));
    }

   
    @GetMapping("/status/startswith/{prefix}")
    public List<CountdownTimer> getTimersByStatusStartingWith(@PathVariable String prefix) {
        return countdownTimerService.getTimersByStatusStartingWith(prefix);
    }

    @GetMapping("/status/endswith/{suffix}")
    public List<CountdownTimer> getTimersByStatusEndingWith(@PathVariable String suffix) {
        return countdownTimerService.getTimersByStatusEndingWith(suffix);
    }

    @GetMapping("/status/contains/{keyword}")
    public List<CountdownTimer> getTimersByStatusContaining(@PathVariable String keyword) {
        return countdownTimerService.getTimersByStatusContaining(keyword);
    }

    @GetMapping("/status/not/{status}")
    public List<CountdownTimer> getTimersByStatusNot(@PathVariable String status) {
        return countdownTimerService.getTimersByStatusNot(status);
    }
}
