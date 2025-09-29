package ru.varino.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Data;
import ru.varino.models.Point;
import ru.varino.point.PointHitChecker;

import java.time.LocalDateTime;
import java.util.List;

@Named("pointService")
@ApplicationScoped
@Data
public class PointService {

    @Inject
    private ResultsBean resultsBean;

    @Inject
    private Paginator paginator;

    public List<Point> getPoints() {
        return resultsBean.getPaginatedResults();
    }

    public void savePoint(Point point) {
        PointHitChecker checker = new PointHitChecker(point);

        Point resultPoint = new Point();
        resultPoint.setX(point.getX());
        resultPoint.setY(point.getY());
        resultPoint.setR(point.getR());
        resultPoint.setHit(checker.isHit());
        resultPoint.setTime(LocalDateTime.now());
        
        resultsBean.addResult(resultPoint);
    }

    public void clearPoints() {
        resultsBean.clearResults();
    }

    public long getTotalCount() {
        return resultsBean.getResultsCount();
    }
}