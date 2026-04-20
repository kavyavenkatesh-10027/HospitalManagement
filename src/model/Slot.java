package model;


import java.sql.Time;
import java.time.DayOfWeek;
import java.util.List;

public class Slot {
    private DayOfWeek day;
    private Time startTime;
    private Time endTime;
    private int bookedCount = 0;
    private final int MAX_CAPACITY = 2;
    private int token;

    public Slot(DayOfWeek day, Time startTime, Time endTime) {
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public Time getStartTime() {
        return startTime;
    }

    public Time getEndTime() {
        return endTime;
    }

    public int getBookedCount() {
        return bookedCount;
    }

    public int getMAX_CAPACITY() {
        return MAX_CAPACITY;
    }

    public boolean isAvailable() {
        return bookedCount < MAX_CAPACITY;
    }

    public boolean book() {
        if (isAvailable()) {
            bookedCount++;
            return true;
        } else {
            System.out.println("Slot is full"); //todo -- should models print?
            return false;
        }
    }

    public void unbook() {
        if (bookedCount>0) {
            bookedCount--;
        }
    }

    public int getRemaining() {
        return MAX_CAPACITY - bookedCount;
    }


    public void setDay(DayOfWeek day) {
        this.day = day;
    }

    public void setStartTime(Time startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(Time endTime) {
        this.endTime = endTime;
    }

    public int getToken() {
        return token;
    }

    public void setToken(int token) {
        this.token = token;
    } //todo -- why settoken?
}
