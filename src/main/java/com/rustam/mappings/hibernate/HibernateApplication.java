package com.rustam.mappings.hibernate;

import com.rustam.mappings.hibernate.dao.AppDAO;
import com.rustam.mappings.hibernate.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HibernateApplication {

    public static void main(String[] args) {
        SpringApplication.run(HibernateApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO) {
        return runner -> {
//            createInstructor(appDAO);
//            findInstructor(appDAO);
//            deleteInstructor(appDAO);
//            findInstructorDetail(appDAO);
//            deleteInstructorDetailById(appDAO);
//            createInstructorWithCourses(appDAO);
//            findInstructorWithCourses(appDAO);
//            findCourseWithInstructorId(appDAO);
//            findInstructorWithCoursesJoinFetch(appDAO);
//            updateInstructor(appDAO);
//            updateCourseById(appDAO);
//            deleteCourseById(appDAO);
//            createCourseAndReview(appDAO);
//            retriveCourseAndReviews(appDAO);
//            deleteCourseAndReviews(appDAO);
//            createCourseAndStudent(appDAO);
//            findCourseAndStudents(appDAO);
//            findStudentAndCourses(appDAO);
//            addMoreCoursesForStudent(appDAO);
//            deleteCourseById(appDAO);
            deleteStudent(appDAO);
        };


    }

    private void deleteStudent(AppDAO appDAO) {
        int id = 1;
        appDAO.deleteStudentById(id);
        System.out.println("DELETED !!!");
    }

    private void addMoreCoursesForStudent(AppDAO appDAO) {

        int id = 2;
        Student student = appDAO.findStudentAndCoursesByStudentId(id);

        Course course1 = new Course("CSS darslari");
        Course course2 = new Course("TS language");
        Course course3 = new Course("Web dasturlash darslari");


        student.addCourse(course1);
        student.addCourse(course2);
        student.addCourse(course3);

        appDAO.update(student);

    }

    private void findStudentAndCourses(AppDAO appDAO) {
        int id = 1;
        System.out.println("the id  " + id);

        Student student = appDAO.findStudentAndCoursesByStudentId(id);

        System.out.println("Student: " + student);
        System.out.println("courses " + student.getCourses());
    }

    private void findCourseAndStudents(AppDAO appDAO) {
        int theId = 10;

        System.out.println("Coourse id " + theId);

        Course course = appDAO.findCourseAndStudentsByCourseId(theId);

        System.out.println("Course " + course);
        System.out.println("Students: " + course.getStudents());

    }

    private void createCourseAndStudent(AppDAO appDAO) {
        Course course = new Course("Java Beginner");

        Student student1 = new Student("Russel", "Buzzel", "rus@gmail.com");
        Student student2 = new Student("Russel 2", "Buzzel 2", "rus2@gmail.com");
        Student student3 = new Student("Russel 3", "Buzzel 3", "rus3@gmail.com");
        Student student4 = new Student("Russel 4", "Buzzel 4", "rus4@gmail.com");

        course.addStudent(student1);
        course.addStudent(student2);
        course.addStudent(student3);
        course.addStudent(student4);

        System.out.println("the Course: " + course);
        System.out.println("course students: " + course.getStudents());
        appDAO.save(course);

    }

    private void deleteCourseAndReviews(AppDAO appDAO) {
        int id = 10;
        appDAO.deleteCourseById(id);
        System.out.println("DONE !!!");
    }

    private void retriveCourseAndReviews(AppDAO appDAO) {
        int id = 10;
        Course course = appDAO.findCourseAndReviewsByCourseId(id);

        System.out.println("Course: " + course);
        System.out.println("Reviews " + course.getReviews());

    }

    private void createCourseAndReview(AppDAO appDAO) {
        Course course = new Course("Java");

        course.addReview(new Review("Great course"));
        course.addReview(new Review("Vo'ladi"));
        course.addReview(new Review("Java N1"));
        System.out.println("save course " + course);

        appDAO.save(course);
    }

    private void deleteCourseById(AppDAO appDAO) {
        int id = 10;

        appDAO.deleteCourseById(id);


        System.out.println("DONE");
    }

    private void updateCourseById(AppDAO appDAO) {

        int theId = 10;
        System.out.println("finding course id : " + theId);
        Course course = appDAO.findCourseById(theId);
        course.setTitle("New course 2025 !!! ");
        appDAO.updateCourse(course);
        System.out.println("DONE " + course);

    }

    private void updateInstructor(AppDAO appDAO) {
        int id = 1;

        Instructor instructor = appDAO.findInstructorById(id);
        instructor.setLastName("New last nema");
        appDAO.update(instructor);
        System.out.println("DONE!!! " + instructor);
    }

    private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {

        int theId = 1;
        System.out.println("id " + theId);
        Instructor instructor = appDAO.findInstructorByIdJoinFetch(theId);
        System.out.println("instructor " + instructor);
        System.out.println("courses " + instructor.getCourses());
    }

    private void findCourseWithInstructorId(AppDAO appDAO) {
        int id = 1;
        Instructor instructor = appDAO.findInstructorById(id);
        System.out.println("instructor: " + instructor);

        List<Course> courses = appDAO.findCoursesByInstructorId(id);
        instructor.setCourses(courses);

        System.out.println("instructor courses: " + instructor.getCourses());
    }

    private void findInstructorWithCourses(AppDAO appDAO) {
        int theId = 1;

        System.out.println("finding intructor id is: " + theId);

        Instructor theInstructor = appDAO.findInstructorById(theId);
        System.out.println("instructor: " + theInstructor);
        System.out.println("get courses " + theInstructor.getCourses());
        System.out.println("Done !!!");
    }

    private void createInstructorWithCourses(AppDAO appDAO) {
        Instructor instructor = new Instructor("Susan", "seusn", "susen@gmail.com");
        InstructorDetail instructorDetail = new InstructorDetail("youtube.com", "Soccerenka");

        instructor.setInstructorDetail(instructorDetail);
        System.out.println("saving instructor: " + instructor);


        Course courseOne = new Course("Guitar");
        Course courseTwo = new Course("Soccer");
        Course courseThree = new Course("Pinbol");
        instructor.add(courseOne);
        instructor.add(courseTwo);
        instructor.add(courseThree);

        appDAO.save(instructor);
        System.out.println("inst saved");
    }

    private void deleteInstructorDetailById(AppDAO appDAO) {
        int theId = 3;
        System.out.println("id is : " + theId);
        appDAO.deleteInstructorDetail(theId);
        System.out.println("Deleted");
    }

    private void findInstructorDetail(AppDAO appDAO) {
        int theId = 2;
        System.out.println("the id " + theId);
        InstructorDetail instructorDetail = appDAO.findInstructorDetailById(theId);
        System.out.println("instructor detail: " + instructorDetail);
        System.out.println("get instructor: " + instructorDetail.getInstructor());

    }

    private void deleteInstructor(AppDAO appDAO) {
        int id = 2;
        System.out.println("delete id is : " + id);
        appDAO.deleteInstructorById(id);
        System.out.println("Deleted");
    }

    private void findInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Id: " + theId);
        Instructor theInstructor = appDAO.findInstructorById(theId);
        System.out.println("inst " + theInstructor);
    }

    private void createInstructor(AppDAO appDAO) {
//        Instructor instructor = new Instructor("Russel", "Bussel", "russel@gmail.com");
//        InstructorDetail instructorDetail = new InstructorDetail("Guzzel  youtube", "Soccer");


        Instructor instructor = new Instructor("Aziz", "Pazik", "azik@gmail.com");
        InstructorDetail instructorDetail = new InstructorDetail("youtube.com", "Guitar");

        instructor.setInstructorDetail(instructorDetail);
        System.out.println("saving instructor: " + instructor);

        appDAO.save(instructor);
    }
}
