package ru.naumen.moviesapp.service;

public interface ReportService {

    Long createReport();

    String getReport(Long id);

    void generateReportAsync(Long id);
}
