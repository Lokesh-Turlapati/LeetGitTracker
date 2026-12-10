package repository;

import com.example.ProgressTracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ProgressTracker.entity.DailyMetric;
import com.example.ProgressTracker.entity.Source;

import java.time.LocalDate;
import java.util.Optional;

public interface DailyMetricRepository extends JpaRepository<DailyMetric, Long> {

Optional<DailyMetric> findByUserAndActivityDateAndSource(User user, LocalDate activityDate,Source source);
}
