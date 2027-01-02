package model;

import java.time.LocalDate;

public class AdoptionRecord {
    private String id;
    private String adopterName;
    private String petName;
    private String petType;
    private LocalDate date;

    public AdoptionRecord() {}

    public AdoptionRecord(String id, String adopterName, String petName, String petType, LocalDate date) {
        this.id = id;
        this.adopterName = adopterName;
        this.petName = petName;
        this.petType = petType;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getAdopterName() {
        return adopterName;
    }

    public String getPetName() {
        return petName;
    }

    public String getPetType() {
        return petType;
    }

    public LocalDate getDate() {
        return date;
    }
}
