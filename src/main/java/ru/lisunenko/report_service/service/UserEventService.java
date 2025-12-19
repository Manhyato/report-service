package ru.lisunenko.report_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import ru.lisunenko.report_service.api.dto.UserEventDto;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@RequiredArgsConstructor
public class UserEventService {

    private final JdbcTemplate jdbcTemplate;

    public int saveAll(List<UserEventDto> events) {
        if (events == null || events.isEmpty()) {
            return 0;
        }
        
        AtomicLong idSeq = new AtomicLong(System.currentTimeMillis() * 1_000L);

        String sql = """
                INSERT INTO analytics.user_events (event_date, event_time, id, event_type)
                VALUES (?, ?, ?, ?)
                """;

        int[][] batch = jdbcTemplate.batchUpdate(sql, events, 200, (ps, e) -> {
            Instant instant = e.getEventTime().toInstant();

            ps.setDate(1, Date.valueOf(instant.atZone(java.time.ZoneId.systemDefault()).toLocalDate()));
            ps.setTimestamp(2, Timestamp.from(instant));
            ps.setLong(3, idSeq.getAndIncrement());
            ps.setString(4, e.getEventType());
        });

        return batch.length;
    }

    public long getTotalEventsCount() {
        String sql = "SELECT COUNT(*) FROM analytics.user_events";
        Long count = jdbcTemplate.queryForObject(sql, Long.class);
        return count != null ? count : 0L;
    }
}

