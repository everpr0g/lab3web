package org.example.utils;

public final class HitChecker {
    private HitChecker(){}

    public static boolean isHit(double x, double y, double r) {
        boolean inQuarter = (x <= 0 && y >= 0 && x*x + y*y <= r*r);
        boolean inRect = (x >= 0 && x <= r/2.0 && y <= 0 && y >= -r);
        boolean inTri = (x <= 0) && (y <= 0) && (x >= -r) && (y >= -0.5 * (x + r));

        return inQuarter || inRect || inTri;
    }
}
