package com.example.citycounter.model;

import java.util.List;

public class ApiResponse {
    private String cod;
    private int cnt;
    private String name;
    private List<City> list;

    public String getCod() { return cod; }
    public void setCod(String cod) { this.cod = cod; }

    public int getCnt() { return cnt; }
    public void setCnt(int cnt) { this.cnt = cnt; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<City> getList() { return list; }
    public void setList(List<City> list) { this.list = list; }
}
