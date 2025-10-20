package domain;

public class Car {
    private String mark;
    private String model;
    private int year;
    private String color;

    public Car(String mark, String model, int year, String color){
        this.mark = mark;
        this.model = model;
        this.year = year;
        this.color = color;
    }

    public String getMark() {
        return mark;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }
}
