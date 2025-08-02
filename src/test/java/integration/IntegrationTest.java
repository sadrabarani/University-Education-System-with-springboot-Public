//package integration;
//
//import ir.sobhan.internship.university_education_system.Dao.*;
//import ir.sobhan.internship.university_education_system.model.*;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Transactional;
//
//import static org.hamcrest.Matchers.closeTo;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@Transactional(propagation = Propagation.NEVER)
//class StudentTermGradesIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired private UserRepository userRepository;
//    @Autowired private InstructorRepository instructorRepository;
//    @Autowired private StudentRepository studentRepository;
//    @Autowired private CourseRepository courseRepository;
//    @Autowired private TermRepository termRepository;
//    @Autowired private CourseSectionRepository sectionRepository;
//    @Autowired private CourseSectionRegistrationRepository registrationRepository;
//
//    @Test
//    void studentCanViewTermGradesAfterRegistrationAndScoring() throws Exception {
//        // 1. ساخت ترم و درس
//        Term term = new Term();
//        term.setTitle("Spring 2025");
//        termRepository.save(term);
//
//        Course course = new Course();
//        course.setTitle("Data Structures");
//        course.setUnits(3);
//        courseRepository.save(course);
//
//        // 2. ساخت استاد
//        User instructorUser = new User();
//        instructorUser.setName("Dr. Smith");
//        userRepository.save(instructorUser);
//
//        Instructor instructor = new Instructor();
//        instructor.setUser(instructorUser);
//        instructorRepository.save(instructor);
//
//        // 3. ساخت گروه درسی
//        CourseSection section = new CourseSection();
//        section.setCourse(course);
//        section.setInstructor(instructor);
//        section.setTerm(term);
//        sectionRepository.save(section);
//
//        // 4. ساخت دانشجو
//        User studentUser = new User();
//        studentUser.setName("John Doe");
//        userRepository.save(studentUser);
//
//        Student student = new Student();
//        student.setUser(studentUser);
//        studentRepository.save(student);
//
//        // 5. ثبت‌نام دانشجو در گروه
//        CourseSectionRegistration registration = new CourseSectionRegistration();
//        registration.setCourseSection(section);
//        registration.setStudent(student);
//        registration.setScore(18.5); // نمره‌دهی توسط استاد
//        registrationRepository.save(registration);
//
//        // 6. فراخوانی API توسط دانشجو
//        mockMvc.perform(get("/api/student/terms/" + term.getId() + "/grades")
//                        .param("studentId", student.getId().toString())
//                        .accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.gpa").value(closeTo(18.5, 0.01)))
//                .andExpect(jsonPath("$.courses[0].courseTitle").value("Data Structures"))
//                .andExpect(jsonPath("$.courses[0].grade").value(18.5))
//                .andExpect(jsonPath("$.courses[0].instructorName").value("Dr. Smith"));
//    }
//}
