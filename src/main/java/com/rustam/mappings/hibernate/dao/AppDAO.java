package com.rustam.mappings.hibernate.dao;

import com.rustam.mappings.hibernate.entity.Course;
import com.rustam.mappings.hibernate.entity.Instructor;
import com.rustam.mappings.hibernate.entity.InstructorDetail;
import com.rustam.mappings.hibernate.entity.Student;

import java.util.List;

public interface AppDAO {

    void save(Instructor theInstructor);

    Instructor findInstructorById(int id);

    void deleteInstructorById(int id);

    InstructorDetail findInstructorDetailById(int id);

    void deleteInstructorDetail(int id);

    List<Course> findCoursesByInstructorId(int id);

    Instructor findInstructorByIdJoinFetch(int id);

    void update(Instructor instructor);

    Course findCourseById(int id);

    void updateCourse(Course course);

    void deleteCourseById(int id);

    void save(Course course);


    Course findCourseAndReviewsByCourseId(int id);

    Course findCourseAndStudentsByCourseId(int id);

    Student findStudentAndCoursesByStudentId(int id);

    void update(Student student);


    void deleteStudentById(int id);
}
