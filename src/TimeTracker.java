import java.time.LocalDateTime;
import java.time.Duration;


public class TimeTracker {
    public static final LocalDateTime startTime;

    static {
        startTime=LocalDateTime.now();
    }

    public static long getElapsedSeconds() {
        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(startTime, now);
        return duration.getSeconds();
    }

}
