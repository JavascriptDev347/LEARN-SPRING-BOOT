package com.rustam.mappings.hibernate.dao;

import com.rustam.mappings.hibernate.entity.Instructor;

public interface AppDAO {

    void save(Instructor theInstructor);

    Instructor findInstructorById(int id);

    void deleteInstructorById(int id);
}
