package com.rustam.mappings.hibernate;

import com.rustam.mappings.hibernate.dao.AppDAO;
import com.rustam.mappings.hibernate.entity.Course;
import com.rustam.mappings.hibernate.entity.Instructor;
import com.rustam.mappings.hibernate.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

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

            findInstructorWithCourses(appDAO);
        };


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
        int id = 1;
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
