package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Report;

public interface ReportStrategy<R extends Report> {
    R generate();
}
