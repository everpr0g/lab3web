package org.example.beans;

import org.example.entity.ResultEntity;
import org.example.service.HitService;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.faces.validator.ValidatorException;
import javax.faces.application.FacesMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Named("hitBean")
@SessionScoped
public class HitBean implements Serializable {
    private String x;
    private Double y;
    private Double r;

    private Double graphX;
    private Double graphY;

    private List<ResultEntity> results = new ArrayList<>();
    private ResultEntity last;

    @Inject
    private HitService hitService;

    private static final double CENTER = 150.0;
    private static final double SCALE  = 110.0; //1r = 110px


    @PostConstruct
    public void init() {
        try {
            results = hitService.loadHistory();
            if (results == null) {
                results = new java.util.ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
            results = new java.util.ArrayList<>();
        }
    }


    public void check() {
        //ток если x y r прошли валидацию
        if (x == null || y == null || r == null) return;

        last = hitService.checkAndSave(Double.parseDouble(x), y, r);
        results.add(0, last);
    }

    public void clear() {
        hitService.clearAll();
        results.clear();
        last = null;

        x = null;
        y = null;
        r = null;

        graphX = null;
        graphY = null;
    }

    //навигация
    public String goMain()  { return "goMain"; }
    public String goStart() { return "goStart"; }

    public String svgCx(ResultEntity res) {
        double currentR = (r != null ? r : res.getR());
        double cx = CENTER + (res.getX() / currentR) * SCALE;
        return String.format(Locale.US, "%.2f", cx);
    }

    public String svgCy(ResultEntity res) {
        double currentR = (r != null ? r : res.getR());
        double cy = CENTER - (res.getY() / currentR) * SCALE;
        return String.format(Locale.US, "%.2f", cy);
    }

    public String getX() { return x; }
    public void setX(String x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }

    public Double getR() { return r; }
    public void setR(Double r) { this.r = r; }


    public Double getGraphX() { return graphX; }
    public void setGraphX(Double graphX) { this.graphX = graphX; }

    public Double getGraphY() { return graphY; }
    public void setGraphY(Double graphY) { this.graphY = graphY; }

    public List<ResultEntity> getResults() { return results; }
    public void setResults(List<ResultEntity> results) { this.results = results; }

    public ResultEntity getLast() { return last; }
    public void setLast(ResultEntity last) { this.last = last; }




    public void checkFromGraph() {
        if (graphX == null || graphY == null || r == null) {
            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Сначала выберите R и кликните по графику", null)
            );
            return;
        }

        last = hitService.checkAndSave(graphX, graphY, r);
        results.add(0, last);

        graphX = null;
        graphY = null;
    }



    public void validateY(FacesContext ctx, UIComponent comp, Object value) throws ValidatorException {
        if (value == null) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Введите координату Y", null)
            );
        }

        Double d = (Double) value;

        if (d < -5 || d > 3) {
            throw new ValidatorException(new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Y должен быть в диапазоне [-5; 3]",
                    null
            ));
        }

        //чтобы посчитать количество знаков
        String text = d.toString().replace(',', '.');
        int dot = text.indexOf('.');
        if (dot >= 0) {
            int fracDigits = text.length() - dot - 1;
            if (fracDigits > 5) {
                throw new ValidatorException(
                        new FacesMessage(
                                FacesMessage.SEVERITY_ERROR,
                                "Y: не более 5 знаков после запятой",
                                null
                        )
                );
            }
        }
    }


    public void validateR(FacesContext ctx, UIComponent comp, Object value) throws ValidatorException {
        if (value == null) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Выберите R", null)
            );
        }

        Double rv = (Double) value;
        if (rv < 0.1 || rv > 3.0) {
            throw new ValidatorException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "R должен быть в диапазоне [0.1; 3]", null)
            );
        }
    }



    public String pointClass(ResultEntity res) {
        StringBuilder sb = new StringBuilder("point ");
        if (r != null && Math.abs(res.getR() - r) > 1e-9) {
            sb.append("oldR ");
        } else {
            if (res.isHit()) {
                sb.append("hit ");
            } else {
                sb.append("miss ");
            }
        }
        if ((last != null) && (res.getId() != null) && (res.getId().equals(last.getId()))) {
            sb.append("last ");
        }

        return sb.toString().trim();
    }
}
