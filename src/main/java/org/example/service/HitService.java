package org.example.service;

import org.example.entity.ResultEntity;
import org.example.repository.ResultRepository;
import org.example.utils.HitChecker;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.Transactional;
import java.util.List;

@Named
@ApplicationScoped
public class HitService {

    @Inject
    private ResultRepository repository;

    @Transactional
    public ResultEntity checkAndSave(double x, double y, double r) {
        long start = System.nanoTime();
        boolean hit = HitChecker.isHit(x, y, r);
        ResultEntity entity = new ResultEntity(x, y, r, hit, System.nanoTime() - start);
        repository.save(entity);
        return entity;
    }

    public List<ResultEntity> loadHistory() {
        return repository.findAllDesc();
    }

    @Transactional
    public void clearAll() {
        repository.deleteAll();
    }
}
