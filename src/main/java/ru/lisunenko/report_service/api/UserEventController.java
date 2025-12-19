package ru.lisunenko.report_service.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.lisunenko.report_service.api.dto.UserEventDto;
import ru.lisunenko.report_service.service.UserEventService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class UserEventController {

    private final UserEventService service;

    @PostMapping
    public ResponseEntity<Map<String, Object>> write(@RequestBody @Valid List<UserEventDto> events) {
        int saved = service.saveAll(events);
        return ResponseEntity.status(201).body(Map.of("saved", saved));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "report-service",
            "message", "Service is running"
        ));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        long totalEvents = service.getTotalEventsCount();
        return ResponseEntity.ok(Map.of(
            "totalEvents", totalEvents,
            "service", "report-service"
        ));
    }
}
