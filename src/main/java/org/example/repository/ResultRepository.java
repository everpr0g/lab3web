package org.example.repository;

import org.example.entity.ResultEntity;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Named
@ApplicationScoped
public class ResultRepository {

    @PersistenceContext(unitName = "HitsPU")
    private EntityManager em;

    public void save(ResultEntity entity) {
        em.persist(entity);
    }

    public List<ResultEntity> findAllDesc() {
        return em.createQuery(
                "SELECT r FROM ResultEntity r ORDER BY r.id DESC",
                ResultEntity.class
        ).getResultList();
    }

    public void deleteAll() {
        em.createQuery("DELETE FROM ResultEntity").executeUpdate();
    }
}
