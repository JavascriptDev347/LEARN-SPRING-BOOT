package com.rustam.mappings.hibernate.dao;

import com.rustam.mappings.hibernate.entity.Instructor;
import com.rustam.mappings.hibernate.entity.InstructorDetail;

public interface AppDAO {

    void save(Instructor theInstructor);

    Instructor findInstructorById(int id);

    void deleteInstructorById(int id);

    InstructorDetail findInstructorDetailById(int id);

    void deleteInstructorDetail(int id);
}
