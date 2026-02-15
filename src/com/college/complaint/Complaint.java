package com.college.complaint;

public class Complaint {

    private String name, category, description;
    private String status = "Pending";

    public Complaint(String n, String c, String d) {
        name = n;
        category = c;
        description = d;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
}
