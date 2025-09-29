package ru.varino.beans;


import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import lombok.Data;
import ru.varino.models.Point;

import java.util.ArrayList;
import java.util.List;

@Named("pointService")
@Data
public class PointService {

    private List<Point> points;

    public List<Point> getPoints() {
        return List.of(new Point());
    }

    public boolean checkPoint(Point point) {

    }

}
