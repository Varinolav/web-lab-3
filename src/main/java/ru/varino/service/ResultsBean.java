package ru.varino.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ru.varino.util.LocalDateTimeAdapter;
import java.time.LocalDateTime;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import lombok.Data;
import ru.varino.models.Point;
import ru.varino.repository.PointRepository;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("resultsBean")
@SessionScoped
@Data
public class ResultsBean implements Serializable {

    @Inject
    private PointRepository pointRepository;

    @Inject
    private Paginator paginator;

    private List<Point> sessionResults = new ArrayList<>();

    public void addResult(Point point) {
        pointRepository.save(point);
        sessionResults.add(point);
    }

    public List<Point> getResults() {
        return sessionResults;
    }

    public List<Point> getPaginatedResults() {
        int offset = paginator.getOffset();
        int pageSize = paginator.getPageSize();
        int endIndex = Math.min(offset + pageSize, sessionResults.size());

        if (offset >= sessionResults.size()) {
            return new ArrayList<>();
        }

        return sessionResults.subList(offset, endIndex);
    }

    public void clearResults() {
        sessionResults.clear();
        paginator.reset();
    }

    public int getResultsCount() {
        return sessionResults.size();
    }

    public String getAllPointsAsJson() {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();
        return gson.toJson(sessionResults);
    }
}