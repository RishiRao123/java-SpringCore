package org.raoamigos;

public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    public void generateReport() {
        reportService.generate();
        System.out.println("Report Generated");
    }
}
