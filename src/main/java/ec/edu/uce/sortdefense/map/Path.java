package ec.edu.uce.sortdefense.map;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/**
 * The route the enemies follow: a list of points (in pixels).
 * An enemy only needs to know how far it has traveled (its distance)
 * and the path tells it where that is on the screen.
 *
 * @author Erick Oña
 */
public class Path {

    private final List<Point2D.Double> points = new ArrayList<>();
    private double totalLength;

    public void addPoint(double x, double y) {
        if (!points.isEmpty()) {
            Point2D.Double last = points.get(points.size() - 1);
            totalLength += last.distance(x, y);
        }
        points.add(new Point2D.Double(x, y));
    }

    public double getTotalLength() {
        return totalLength;
    }

    public List<Point2D.Double> getPoints() {
        return points;
    }

    /** Returns the screen position after traveling "distance" pixels along the path. */
    public Point2D.Double positionAt(double distance) {
        double remaining = distance;
        for (int i = 0; i < points.size() - 1; i++) {
            Point2D.Double a = points.get(i);
            Point2D.Double b = points.get(i + 1);
            double segment = a.distance(b);
            if (remaining <= segment) {
                double t = remaining / segment;
                return new Point2D.Double(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t);
            }
            remaining -= segment;
        }
        Point2D.Double end = points.get(points.size() - 1);
        return new Point2D.Double(end.x, end.y);
    }
}
