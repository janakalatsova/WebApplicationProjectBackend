package ee.taltech.iti0302.learning.dto.request.criteria;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import static jakarta.validation.constraints.Pattern.Flag.CASE_INSENSITIVE;

public class FeedbackSearchCriteria {
    private long courseId;
    @Size(max = 100)
    private String name;
    @Size(max = 100)
    private String authorName;
    @Min(0)
    private Integer page;
    @Min(1) @Max(100)
    private Integer size;
    @Pattern(regexp = "id|name|author|category")
    private String sortBy;
    @Pattern(regexp = "ASC|DESC", flags = CASE_INSENSITIVE)
    private String sortDirection;
}
