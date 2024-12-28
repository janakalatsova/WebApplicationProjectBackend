package ee.taltech.iti0302.learning.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "timetable")
public class Timetable {
    @Id
    @Column(name = "timetable_id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.REMOVE)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "start", nullable = false)
    private Instant start;

    @Column(name = "end", nullable = false)
    private Instant end;

    @Column(name = "duration", nullable = false)
    private Integer duration;

}