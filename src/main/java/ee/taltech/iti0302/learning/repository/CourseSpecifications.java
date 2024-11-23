package ee.taltech.iti0302.learning.repository;

import ee.taltech.iti0302.learning.repository.entity.Course;
import org.springframework.data.jpa.domain.Specification;

public class CourseSpecifications {
    private CourseSpecifications() {
        throw new IllegalStateException("Utility class");
    }

    public static Specification<Course> hasCategory(String category) {
        return ((root, query, criteriaBuilder) ->
                category == null ? null : criteriaBuilder.equal(root.get("category"), category));
    }

    public static Specification<Course> nameContains(String name) {
        return ((root, query, criteriaBuilder) ->
                name == null ? null : criteriaBuilder.equal(root.get("name"), "%" + name.toLowerCase() + "%"));
    }
}
