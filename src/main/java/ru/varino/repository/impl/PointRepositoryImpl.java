package ru.varino.repository.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import ru.varino.models.Point;
import ru.varino.repository.PointRepository;

import java.util.List;

@ApplicationScoped
public class PointRepositoryImpl implements PointRepository {
    
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void save(Point point) {
        entityManager.merge(point);
    }
}