package integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import ir.sobhan.internship.university_education_system.UniversityEducationSystemApplication;
import ir.sobhan.internship.university_education_system.model.DtoInput.GradeBulkInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.InstructorInputDto.InstructorCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.TermInputDto.TermCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseInputDto.CourseCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.courseSectionInputDto.CourseSectionRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentCreateInputDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.studentInputDto.StudentGradeDto;
import ir.sobhan.internship.university_education_system.model.DtoInput.userDtoInput.UserRegisterInputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.CourseSectionOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.InstructorOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.StudentOutputDto;
import ir.sobhan.internship.university_education_system.model.DtoOutput.termOutputDto.TermOutputDto;
import ir.sobhan.internship.university_education_system.model.entities.Instructor;
import ir.sobhan.internship.university_education_system.model.entities.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = UniversityEducationSystemApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class GradeIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {

    }

    @Test
    @WithMockUser(username = "adminUser", roles = {"ADMIN"})
    void instructorGradesStudentAndStudentViewsGrades() throws Exception {
        UserRegisterInputDto adminRegisterDto = new UserRegisterInputDto();
        adminRegisterDto.setUsername("adminUser");
        adminRegisterDto.setPassword("adminpass");
        adminRegisterDto.setName("Admin User");
        adminRegisterDto.setPhoneNumber("0000000000");
        adminRegisterDto.setNationalId("0000000000");
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adminRegisterDto)))
                .andExpect(status().isOk());

        CourseCreateInputDto courseCreateDto = new CourseCreateInputDto();
        courseCreateDto.setTitle("Math 101");
        courseCreateDto.setUnits(3);

        String createCourseResponse = mockMvc.perform(post("/courses/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(courseCreateDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        CourseOutputDto createdCourse = objectMapper.readValue(createCourseResponse, CourseOutputDto.class);
        Long courseId = createdCourse.getId();

        TermCreateInputDto termCreateDto = new TermCreateInputDto();
        termCreateDto.setName("Fall 2023");
        termCreateDto.setOpen(true);


        String createTermResponse = mockMvc.perform(post("/terms/create")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(termCreateDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        TermOutputDto createdTerm = objectMapper.readValue(createTermResponse, TermOutputDto.class);
        Long termId = createdTerm.getId();

        UserRegisterInputDto instructorRegisterDto = new UserRegisterInputDto();
        instructorRegisterDto.setUsername("instructor1");
        instructorRegisterDto.setPassword("pass123");
        instructorRegisterDto.setName("John Doe");
        instructorRegisterDto.setPhoneNumber("1234567890");
        instructorRegisterDto.setNationalId("1111111111");
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(instructorRegisterDto)))
                .andExpect(status().isOk());

        InstructorCreateInputDto instructorCreateDto = new InstructorCreateInputDto();
        instructorCreateDto.setUsername("instructor1");
        instructorCreateDto.setRank(Instructor.Rank.ASSISTANT);
        String createInstructorResponse = mockMvc.perform(post("/instructor/activate")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(instructorCreateDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        InstructorOutputDto createdInstructor = objectMapper.readValue(createInstructorResponse, InstructorOutputDto.class);

        CourseSectionCreateInputDto createSectionDto = new CourseSectionCreateInputDto();
        createSectionDto.setTermId(termId);
        createSectionDto.setCourseId(courseId);

        String createSectionResponse = mockMvc.perform(post("/course-sections/create")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("instructor1").roles("INSTRUCTOR"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createSectionDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        CourseSectionOutputDto createdSection = objectMapper.readValue(createSectionResponse, CourseSectionOutputDto.class);
        Long courseSectionId = createdSection.getId();

        UserRegisterInputDto studentRegisterDto = new UserRegisterInputDto();
        studentRegisterDto.setUsername("student1");
        studentRegisterDto.setPassword("pass123");
        studentRegisterDto.setName("Jane Doe");
        studentRegisterDto.setPhoneNumber("0987654321");
        studentRegisterDto.setNationalId("2222222222");
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentRegisterDto)))
                .andExpect(status().isOk());

        StudentCreateInputDto studentCreateDto = new StudentCreateInputDto();
        studentCreateDto.setUsername("student1");
        studentCreateDto.setStudentId("s1001");
        studentCreateDto.setDegree(Student.Degree.BS);
        String createStudentResponse = mockMvc.perform(post("/students/register")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(studentCreateDto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        StudentOutputDto createdStudent = objectMapper.readValue(createStudentResponse, StudentOutputDto.class);
        Long studentId = createdStudent.getId();

        CourseSectionRegisterInputDto registerDto = new CourseSectionRegisterInputDto();
        registerDto.setCourseSectionId(courseSectionId);
        registerDto.setStudentId(studentId);

        mockMvc.perform(post("/course-sections/register")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("student1").roles("STUDENT"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(registerDto)))
                .andExpect(status().isOk());

        var studentGradeDto = new StudentGradeDto();
        studentGradeDto.setGrade(18.5);
        studentGradeDto.setStudentId(studentId);
        GradeBulkInputDto gradeDto = new GradeBulkInputDto(courseSectionId, Collections.singletonList(studentGradeDto));

        mockMvc.perform(post("/course-sections/set-grade")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("instructor1").roles("INSTRUCTOR"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(gradeDto)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/course-sections/student/term-report")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("student1").roles("STUDENT"))
                        .param("termId", termId.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.gpa").value(18.5))
                .andExpect(jsonPath("$.courses[0].grade").value(18.5))
                .andExpect(jsonPath("$.courses[0].courseTitle").value("Math 101"));
    }
}