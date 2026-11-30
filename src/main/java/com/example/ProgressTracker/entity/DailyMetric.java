package com.example.ProgressTracker.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "daily_metrics",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_user_date_source",
                columnNames = {"user_id", "activity_date", "source"}
        )
)
public class DailyMetric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "activity_date", nullable = false)
    private LocalDate activityDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Source source;

    @Column(name = "activity_count", nullable = false)
    private int activityCount;

    protected DailyMetric() {
        // required by JPA
    }

    public DailyMetric(User user, LocalDate activityDate, Source source, int activityCount) {
        this.user = user;
        this.activityDate = activityDate;
        this.source = source;
        this.activityCount = activityCount;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public LocalDate getActivityDate() { return activityDate; }
    public Source getSource() { return source; }
    public int getActivityCount() { return activityCount; }
    public void setActivityCount(int activityCount) { this.activityCount = activityCount; }
}
