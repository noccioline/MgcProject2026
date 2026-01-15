package it.unicam.cs.mpgc.jtime125218.jtimeCore.service;

import it.unicam.cs.mpgc.jtime125218.jtimeCore.model.Report;

public class ReportGenerator<R extends Report> {
    private ReportStrategy<R> strategy;

    public ReportGenerator() {}

    public void setStrategy(ReportStrategy<R> strategy) {
        this.strategy = strategy;
    }

    public R generate() {
        if (strategy == null) {
            throw new IllegalStateException("ReportStrategy not set");
        }
        return strategy.generate();
    }
}
