package com.dsc.test.config;


import java.util.Objects;

public class Config {

    private String name;

    private int age;

    public Config(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Config() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Config config = (Config) o;
        return age == config.age && Objects.equals(name, config.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
