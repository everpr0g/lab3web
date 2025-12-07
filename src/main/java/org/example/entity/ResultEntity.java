package org.example.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Entity
@Table(name = "hit_results")
public class ResultEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double x;
    private double y;
    private double r;
    private boolean hit;

    @Column(name = "server_time")
    private LocalDateTime serverTime;

    @Column(name = "exec_ms")
    private long execMs;

    public ResultEntity() { }

    public ResultEntity(double x, double y, double r, boolean hit, long execNs) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.execMs = Math.max(1, Math.round(execNs / 1_000_000.0));
        this.serverTime = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    public double getR() { return r; }
    public void setR(double r) { this.r = r; }

    public boolean isHit() { return hit; }
    public void setHit(boolean hit) { this.hit = hit; }

    public LocalDateTime getServerTime() { return serverTime; }
    public void setServerTime(LocalDateTime serverTime) { this.serverTime = serverTime; }

    public long getExecMs() { return execMs; }
    public void setExecMs(long execMs) { this.execMs = execMs; }

    public String getxStr() { return trim(x); }
    public String getyStr() { return trim(y); }
    public String getrStr() { return trim(r); }

    public String getServerTimeStr() {
        if (serverTime == null) return "";
        return serverTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    private static String trim(double d) {
        String s = String.format(Locale.US, "%.12f", d);
        return s.contains(".") ? s.replaceAll("0+$", "").replaceAll("\\.$", "") : s;
    }


}
