package org.example.utils;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory factory =
        Persistence.createEntityManagerFactory("SchoolPU");

    public static EntityManagerFactory getFactory() {
        return factory;
    }
}
