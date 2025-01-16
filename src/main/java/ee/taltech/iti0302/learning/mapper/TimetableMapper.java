package ee.taltech.iti0302.learning.mapper;

import ee.taltech.iti0302.learning.dto.request.TimetableRequest;
import ee.taltech.iti0302.learning.dto.response.CourseDto;
import ee.taltech.iti0302.learning.dto.response.TimetableDto;
import ee.taltech.iti0302.learning.entity.Timetable;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TimetableMapper {
    TimetableDto toDtoFromEntity(Timetable timetable);
    List<TimetableDto> toDtoList(List<Timetable> timetables);
    Timetable toEntityFromRequest(TimetableRequest request);
    List<TimetableDto> toTimetableFromCourses(List<CourseDto> courses);
}
