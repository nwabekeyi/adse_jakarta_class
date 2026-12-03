package org.example.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.entities.Student;
import org.example.utils.JPAUtil;

public class StudentService {

    public void saveStudent() {

        EntityManager em =
                JPAUtil.getFactory().createEntityManager();

        EntityTransaction transaction =
                em.getTransaction();

        try {

            transaction.begin();

            Student student = new Student(
                    "John",
                    "john@gmail.com"
            );

            em.persist(student);

            transaction.commit();

            System.out.println("Student saved!");

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            em.close();

        }
    }

    public void getStudent() {

        EntityManager em =
                JPAUtil.getFactory().createEntityManager();

        EntityTransaction transaction =
                em.getTransaction();

        try {
            Student student = em.find(Student.class, 1L);

            if (student != null) {

                System.out.println(student.getName());

                System.out.println(student.getEmail());

            }


        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            em.close();

        }
    }
}

