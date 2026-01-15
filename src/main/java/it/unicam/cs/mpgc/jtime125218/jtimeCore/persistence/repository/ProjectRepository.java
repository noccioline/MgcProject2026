package it.unicam.cs.mpgc.jtime125218.jtimeCore.persistence.repository;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Project;

import java.util.List;

public interface ProjectRepository {
    Project save(Project project);
    Project findByName(String name);
    List<Project> findAllProjects();
}

