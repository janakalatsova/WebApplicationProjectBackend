package ee.taltech.iti0302.learning.service;

import ee.taltech.iti0302.learning.controller.PageResponse;
import ee.taltech.iti0302.learning.repository.CourseRepository;
import ee.taltech.iti0302.learning.repository.CourseSearchCriteria;
import ee.taltech.iti0302.learning.repository.CourseSpecifications;
import ee.taltech.iti0302.learning.repository.UserRepository;
import ee.taltech.iti0302.learning.repository.dto.CourseDto;
import ee.taltech.iti0302.learning.repository.dto.CourseRequest;
import ee.taltech.iti0302.learning.repository.entity.Course;
import ee.taltech.iti0302.learning.repository.entity.User;
import ee.taltech.iti0302.learning.repository.mapper.CourseMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Transactional
@Service
@RequiredArgsConstructor
public class CourseService {
    public static final String COURSE_NOT_FOUND = "Course not found";
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final UserRepository userRepository;

    public CourseDto createCourse(CourseRequest courseRequest, String email) {
        User teacher = userRepository.findFirstByEmail(email).orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
        Course courseEntity = courseMapper.toEntityFromRequest(courseRequest);
        courseEntity.setAuthor(teacher);
        courseRepository.save(courseEntity);
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    public CourseDto getCourseById(long id) {
        final Course courseEntity = courseRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(COURSE_NOT_FOUND));
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    public List<CourseDto> getAllCourse(Optional<String> category) {
        return courseMapper.toDtoList(courseRepository.findAll().stream()
                .filter(course -> category.map(optionalCategory -> course.getCategory().equals(optionalCategory)).orElse(true))
                .toList());
    }

    public PageResponse<CourseDto> findCourses(CourseSearchCriteria criteria){
        Specification<Course> spec = Specification.where(null);
        if (criteria.getCategory() != null) {
            spec = spec.and(CourseSpecifications.hasCategory(criteria.getCategory()));
        }

        String sortBy = criteria.getSortBy() != null ? criteria.getSortBy() : "id";
        String direction = criteria.getSortDirection() != null ? criteria.getSortDirection().toUpperCase() : "DESC";
        int pageNumber = criteria.getPage() != null ? criteria.getPage() : 0;
        int pageSize = criteria.getSize() != null ? criteria.getSize() : 20;

        Sort sort = Sort.by(Sort.Direction.valueOf(direction), sortBy);
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<Course> bookPage = courseRepository.findAll(spec, pageable);

        return PageResponse.of(bookPage.map(courseMapper::toDtoFromEntity));
    }

    public CourseDto updateCourse(long id, CourseRequest courseDto) {
        final Course courseEntity = courseRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(COURSE_NOT_FOUND));
        courseEntity.setName(courseDto.getName());
        courseEntity.setCategory(courseDto.getCategory());
        courseEntity.setDescription(courseDto.getDescription());
        courseRepository.save(courseEntity);
        return courseMapper.toDtoFromEntity(courseEntity);
    }

    public void deleteCourse(long id) {
        final Course foundCourse = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(COURSE_NOT_FOUND));
        courseRepository.delete(foundCourse);
    }
}
