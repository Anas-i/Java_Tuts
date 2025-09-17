package com.anas.Library;

class Dvd extends LibraryItem{
    private double duration;

    public Dvd(int itemId){
        super(itemId);
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}
