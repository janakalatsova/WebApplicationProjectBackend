package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.dto.CourseDto;
import ee.taltech.iti0302.learning.repository.dto.CourseRequest;
import ee.taltech.iti0302.learning.repository.entity.Course;
import ee.taltech.iti0302.learning.repository.mapper.CourseMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseDto createCourse(CourseRequest courseRequest) {
        Course courseEntity = courseMapper.toEntityFromRequest(courseRequest);
        courseRepository.save(courseEntity);
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    public CourseDto getCourseById(long id) {
        final Course courseEntity = courseRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Course not found"));
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    //TODO more filtering options maybe
    public List<CourseDto> getAllCourse(Optional<String> category) {
        return courseMapper.toDtoList(courseRepository.findAll().stream()
                .filter(course -> category.map(optionalCategory -> course.getCategory().equals(optionalCategory)).orElse(true))
                .toList());
    }

    public CourseDto updateCourse(long id, CourseDto courseDto) {
        final Course courseEntity = courseRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Course not found"));
        courseEntity.setName(courseDto.getName());

        courseRepository.save(courseEntity);
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    public void deleteCourse(long id) {
        final Course foundCourse = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
        courseRepository.delete(foundCourse);
    }
}
