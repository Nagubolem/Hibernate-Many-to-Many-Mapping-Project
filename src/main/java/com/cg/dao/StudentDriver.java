package com.cg.dao;

import java.util.ArrayList;
import java.util.List;

import com.cg.dto.Course;
import com.cg.dto.Student;

import jakarta.persistence.*;

public class StudentDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("nani");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Student s1 = new Student();
        s1.setName("Golu");
        s1.setBranch("CSE");
        s1.setMob_num(9632587412L);

        Student s2 = new Student();
        s2.setName("Molu");
        s2.setBranch("ECE");
        s2.setMob_num(4552867412L);

        Course c1 = new Course();
        c1.setName("JFS");
        c1.setPrice(40000);

        Course c2 = new Course();
        c2.setName("PFS");
        c2.setPrice(40000);

        List<Course> courseList = new ArrayList<>();
        courseList.add(c1);
        courseList.add(c2);

        s1.setCourses(courseList);
        s2.setCourses(courseList);

        et.begin();
        em.persist(c1);
        em.persist(c2);
        em.persist(s1);
        em.persist(s2);
        et.commit();

        System.out.println("Data inserted successfully");
    }
}
