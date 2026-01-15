package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name ="tasks")
public class Task extends GeneralActivity {

    public Task(String name, String description) {
        super(name, description);
    }

    public Task() {}

}
