package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.Timetable;
import ee.taltech.iti0302.learning.mapper.TimetableMapper;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.TimetableRepository;
import ee.taltech.iti0302.learning.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TimetableServiceTest {

    @Mock
    private TimetableRepository timetableRepository;

    @Mock
    private TimetableMapper timetableMapper;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TimetableService timetableService;

    private TimetableRequest timetableRequest;
    private Course course;
    private Timetable timetable;
    private TimetableDto timetableDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        timetableRequest = new TimetableRequest();
        course = new Course();
        timetable = new Timetable();
        timetableDto = new TimetableDto();
    }

    @Test
    void testCreateTimetable() {
        // Arrange
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(timetableMapper.toEntityFromRequest(timetableRequest)).thenReturn(timetable);
        when(timetableRepository.save(timetable)).thenReturn(timetable);
        when(timetableMapper.toDtoFromEntity(timetable)).thenReturn(timetableDto);

        // Act
        TimetableDto result = timetableService.createTimetable(timetableRequest, 1L);

        // Assert
        assertNotNull(result);
        assertEquals(timetableDto.getCourse(), result.getCourse());
    }

    @Test
    void testDeleteTimetable() {
        // Arrange
        when(timetableRepository.findById(1L)).thenReturn(Optional.of(timetable));

        // Act
        timetableService.deleteTimetable(1L);

        // Assert
        assertEquals(Optional.of(timetable), timetableRepository.findById(1L));
    }

    @Test
    void testDeleteTimetable_shouldThrowExceptionWhenTimetableNotFound() {
        // Arrange
        long timetableId = 1L;

        when(timetableRepository.findById(timetableId)).thenReturn(Optional.empty()); // Курс не найден

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> timetableService.deleteTimetable(timetableId));
    }


    @Test
    void testUpdateTimetable() {
        // Arrange
        when(timetableRepository.findById(1L)).thenReturn(Optional.of(timetable));
        when(timetableMapper.toEntityFromRequest(timetableRequest)).thenReturn(timetable);
        when(timetableRepository.save(timetable)).thenReturn(timetable);
        when(timetableMapper.toDtoFromEntity(timetable)).thenReturn(timetableDto);

        // Act
        TimetableDto result = timetableService.updateTimetable(1L, timetableRequest);

        // Assert
        assertNotNull(result);
        assertEquals(timetableDto.getStart(), result.getStart());
    }

    @Test
    void testUpdateTimetable_shouldThrowExceptionWhenTimetableNotFound() {
        // Arrange
        long timetableId = 1L;
        TimetableRequest timetableRequest = new TimetableRequest();

        when(timetableRepository.findById(timetableId)).thenReturn(Optional.empty()); // Расписание не найдено

        // Act & Assert
        assertThrows(EntityNotFoundException.class, () -> timetableService.updateTimetable(timetableId, timetableRequest));
    }


    @Test
    void testGetTimetablesOfUser() {
        // Arrange
        when(timetableRepository.findAllByCourse_Author_Email("teacher@example.com")).thenReturn(List.of(timetable));
        when(timetableMapper.toDtoList(anyList())).thenReturn(List.of(timetableDto));

        // Act
        List<TimetableDto> result = timetableService.getTimetablesOfUser("teacher@example.com");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetTimetablesOfUser_shouldReturnEmptyListWhenNoTimetablesFound() {
        // Arrange
        when(timetableRepository.findAllByCourse_Author_Email("teacher@example.com")).thenReturn(Collections.emptyList()); // Пустой список

        // Act
        List<TimetableDto> result = timetableService.getTimetablesOfUser("teacher@example.com");

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty()); // Проверяем, что список пустой
    }


    @Test
    void testGetTimetableOfCourse() {
        // Arrange
        when(timetableRepository.findTimetableByCourse_Id(1L)).thenReturn(timetable);
        when(timetableMapper.toDtoFromEntity(timetable)).thenReturn(timetableDto);

        // Act
        TimetableDto result = timetableService.getTimetableOfCourse(1L);

        // Assert
        assertNotNull(result);
        assertEquals(timetableDto.getCourse(), result.getCourse());
    }

    @Test
    void testGetTimetableOfCourse_shouldReturnNullWhenNoTimetableFound() {
        // Arrange
        when(timetableRepository.findTimetableByCourse_Id(1L)).thenReturn(null); // Расписание не найдено

        // Act
        TimetableDto result = timetableService.getTimetableOfCourse(1L);

        // Assert
        assertNull(result);
    }


    @Test
    void testCreateTimetableCourseNotFound() {
        // Arrange
        when(courseRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            timetableService.createTimetable(timetableRequest, 1L);
        });
        assertEquals("Course not found", exception.getMessage());
    }

}
