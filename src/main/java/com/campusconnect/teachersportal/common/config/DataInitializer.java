package com.campusconnect.teachersportal.common.config;

import com.campusconnect.teachersportal.domain.assessments.Assessment;
import com.campusconnect.teachersportal.application.assessments.ports.out.iAssessmentsRepository;
import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;
import com.campusconnect.teachersportal.application.attendance.ports.out.iAttendanceRepository;
import com.campusconnect.teachersportal.domain.docente.Docente;
import com.campusconnect.teachersportal.application.docente.ports.out.iDocenteRepository;
import com.campusconnect.teachersportal.domain.availability.AvailabilityBlock;
import com.campusconnect.teachersportal.application.availability.ports.out.iAvailabilityRepository;
import com.campusconnect.teachersportal.common.enums.*;
import com.campusconnect.teachersportal.domain.courses.Course;
import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.domain.grades.Grade;
import com.campusconnect.teachersportal.application.grades.ports.out.iGradesRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@Profile("mock")
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    private final iDocenteRepository docenteRepository;
    private final iCoursesRepository courseRepository;
    private final iAvailabilityRepository availabilityRepository;
    private final iAssessmentsRepository assessmentRepository;
    private final iGradesRepository gradeRepository;
    private final iAttendanceRepository attendanceRepository;
    private final PasswordEncoder passwordEncoder;
    
    public DataInitializer(iDocenteRepository docenteRepository,
                          iCoursesRepository courseRepository,
                          iAvailabilityRepository availabilityRepository,
                          iAssessmentsRepository assessmentRepository,
                          iGradesRepository gradeRepository,
                          iAttendanceRepository attendanceRepository,
                          PasswordEncoder passwordEncoder) {
        this.docenteRepository = docenteRepository;
        this.courseRepository = courseRepository;
        this.availabilityRepository = availabilityRepository;
        this.assessmentRepository = assessmentRepository;
        this.gradeRepository = gradeRepository;
        this.attendanceRepository = attendanceRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Initializing mock data for teachers-portal...");
        
        initializeTeachers();
        initializeCourses();
        initializeAvailability();
        initializeAssessments();
        initializeGrades();
        initializeAttendance();
        
        logger.info("Mock data initialization completed successfully!");
    }
    
    private void initializeTeachers() {
        // Create DOC-1 (TITULAR)
        Docente titular = new Docente(
            "DOC-1",
            "titular@campusconnect.com",
            passwordEncoder.encode("password123"),
            "Dr. María González",
            Role.TITULAR
        );
        docenteRepository.save(titular);
        
        // Create DOC-2 (AYUDANTE)
        Docente ayudante = new Docente(
            "DOC-2",
            "ayudante@campusconnect.com",
            passwordEncoder.encode("password123"),
            "Lic. Carlos Rodríguez",
            Role.AYUDANTE
        );
        docenteRepository.save(ayudante);
        
        logger.info("Created teachers: DOC-1 (TITULAR), DOC-2 (AYUDANTE)");
    }
    
    private void initializeCourses() {
        // Course CUR-1: Algoritmos (PRESENCIAL)
        Course algoritmos = new Course(
            "CUR-1",
            "MAT-001",
            "Algoritmos",
            "ALG-001",
            "COM-A",
            Modalidad.PRESENCIAL,
            "Montserrat",
            "B-204",
            "2025Q2",
            "Lunes 18:00-21:00",
            Role.TITULAR
        );
        courseRepository.save(algoritmos);
        courseRepository.assignTeacherToCourse("DOC-1", "CUR-1");
        
        // Course CUR-2: Programación (VIRTUAL)
        Course programacion = new Course(
            "CUR-2",
            "MAT-002",
            "Programación",
            "PROG-001",
            "COM-B",
            Modalidad.VIRTUAL,
            null,
            null,
            "2025Q2",
            "Martes 08:00-11:00",
            Role.TITULAR
        );
        courseRepository.save(programacion);
        courseRepository.assignTeacherToCourse("DOC-1", "CUR-2");
        
        logger.info("Created courses: CUR-1 (Algoritmos), CUR-2 (Programación)");
    }
    
    private void initializeAvailability() {
        // DOC-1 availability blocks
        List<AvailabilityBlock> doc1Availability = List.of(
            new AvailabilityBlock("AVL-1", "DOC-1", 1, Turno.NOCHE, Modalidad.VIRTUAL, List.of(), List.of()),
            new AvailabilityBlock("AVL-2", "DOC-1", 2, Turno.MANANA, Modalidad.PRESENCIAL, List.of("Montserrat", "Belgrano"), List.of()),
            new AvailabilityBlock("AVL-3", "DOC-1", 2, Turno.TARDE, Modalidad.PRESENCIAL, List.of("Belgrano"), List.of()),
            new AvailabilityBlock("AVL-4", "DOC-1", 2, Turno.NOCHE, Modalidad.PRESENCIAL, List.of("Montserrat"), List.of())
        );
        
        doc1Availability.forEach(availabilityRepository::save);
        
        logger.info("Created availability blocks for DOC-1");
    }
    
    private void initializeAssessments() {
        // Assessments for CUR-1
        List<Assessment> cur1Assessments = List.of(
            new Assessment("ASS-1", "CUR-1", "Parcial 1", "EXAMEN", LocalDate.of(2025, 3, 15), 10.0),
            new Assessment("ASS-2", "CUR-1", "Parcial 2", "EXAMEN", LocalDate.of(2025, 5, 10), 10.0),
            new Assessment("ASS-3", "CUR-1", "Final", "EXAMEN", LocalDate.of(2025, 7, 5), 10.0)
        );
        
        // Assessments for CUR-2
        List<Assessment> cur2Assessments = List.of(
            new Assessment("ASS-4", "CUR-2", "Parcial 1", "EXAMEN", LocalDate.of(2025, 3, 20), 10.0),
            new Assessment("ASS-5", "CUR-2", "Parcial 2", "EXAMEN", LocalDate.of(2025, 5, 15), 10.0),
            new Assessment("ASS-6", "CUR-2", "Final", "EXAMEN", LocalDate.of(2025, 7, 10), 10.0)
        );
        
        cur1Assessments.forEach(assessmentRepository::save);
        cur2Assessments.forEach(assessmentRepository::save);
        
        logger.info("Created assessments for courses");
    }
    
    private void initializeGrades() {
        // Sample grades for ASS-1 (CUR-1)
        List<Grade> ass1Grades = List.of(
            new Grade("ALU-1", "ASS-1", 8.0, "Buen trabajo", false),
            new Grade("ALU-2", "ASS-1", 7.0, "Puede mejorar", false),
            new Grade("ALU-3", "ASS-1", 9.0, "Excelente", false),
            new Grade("ALU-4", "ASS-1", 6.0, "Necesita estudiar más", false),
            new Grade("ALU-5", "ASS-1", 8.0, "Muy bien", false)
        );
        
        ass1Grades.forEach(gradeRepository::save);
        
        logger.info("Created sample grades");
    }
    
    private void initializeAttendance() {
        // Sample attendance for CUR-1 (past Monday)
        LocalDate pastMonday = LocalDate.now().minusWeeks(1).with(java.time.DayOfWeek.MONDAY);
        
        List<AsistenciaPorFecha.AttendanceItem> attendanceItems = List.of(
            new AsistenciaPorFecha.AttendanceItem("ALU-1", EstadoAsistencia.P),
            new AsistenciaPorFecha.AttendanceItem("ALU-2", EstadoAsistencia.P),
            new AsistenciaPorFecha.AttendanceItem("ALU-3", EstadoAsistencia.A),
            new AsistenciaPorFecha.AttendanceItem("ALU-4", EstadoAsistencia.P),
            new AsistenciaPorFecha.AttendanceItem("ALU-5", EstadoAsistencia.P)
        );
        
        AsistenciaPorFecha attendance = new AsistenciaPorFecha("CUR-1", pastMonday, attendanceItems);
        attendanceRepository.save(attendance);
        
        logger.info("Created sample attendance records");
    }
}
