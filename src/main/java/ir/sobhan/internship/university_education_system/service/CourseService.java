package ir.sobhan.internship.university_education_system.service;

import ir.sobhan.internship.university_education_system.Dao.CourseRepository;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseUpdateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseOutputDto;
import ir.sobhan.internship.university_education_system.exception.duplicateExceptions.DuplicateCourseException;
import ir.sobhan.internship.university_education_system.model.entities.Course;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseOutputDto create(CourseCreateInputDto dto) {
        if (courseRepository.existsByTitle(dto.getTitle())) {
            throw new DuplicateCourseException("Course title already exists: " + dto.getTitle());
        }

        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setUnits(dto.getUnits());

        courseRepository.save(course);
        log.info("Course '{}' created", dto.getTitle());

        return mapToDto(course);
    }

    public List<CourseOutputDto> getAll() {
        return courseRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    public Optional<CourseOutputDto> getById(Long id) {
        return courseRepository.findById(id).map(this::mapToDto);
    }

    public CourseOutputDto update(Long id, CourseUpdateInputDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        if (dto.getTitle() != null) course.setTitle(dto.getTitle());
        if (dto.getUnits() != null) course.setUnits(dto.getUnits());

        courseRepository.save(course);
        return mapToDto(course);
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    private CourseOutputDto mapToDto(Course course) {
        CourseOutputDto dto = new CourseOutputDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setUnits(course.getUnits());
        return dto;
    }
}
