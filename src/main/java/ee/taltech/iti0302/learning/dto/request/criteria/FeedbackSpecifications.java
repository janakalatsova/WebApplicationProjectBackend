package ee.taltech.iti0302.learning.dto.request.criteria;

import ee.taltech.iti0302.learning.entity.Course;
import ee.taltech.iti0302.learning.entity.Feedback;
import org.springframework.data.jpa.domain.Specification;

public class FeedbackSpecifications {
    private FeedbackSpecifications() {
        throw new IllegalStateException("Utility class");
    }

    public static Specification<Feedback> hasCategory(String category) {
        return ((root, query, criteriaBuilder) ->
                category == null ? null : criteriaBuilder.equal(root.get("category"), category));
    }

    public static Specification<Course> nameContains(String name) {
        return ((root, query, criteriaBuilder) ->
                name == null ? null : criteriaBuilder.equal(root.get("name"), "%" + name.toLowerCase() + "%"));
    }
}
