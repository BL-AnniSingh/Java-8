package com.srm.java.consumer;

public class Movies {
    String name;
    String hero;
    String heroine;

    public Movies(String name, String hero, String heroine) {
        this.name = name;
        this.hero = hero;
        this.heroine = heroine;
    }

    @Override
    public String toString() {
        return "Movies{ " +
                "name='" + name + '\'' +
                ", hero='" + hero + '\'' +
                ", heroine='" + heroine + '\'' +
                '}';
    }
}
