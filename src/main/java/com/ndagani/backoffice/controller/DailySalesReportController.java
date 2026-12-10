package com.ndagani.backoffice.controller;

import com.ndagani.backoffice.view.DailySalesReportFrame;
import com.ndagani.dao.DailySalesReportDAO;
import com.ndagani.model.DailySalesReport;

import javax.swing.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class DailySalesReportController {

    private final DailySalesReportFrame view;
    private final DailySalesReportDAO reportDAO;

    public DailySalesReportController(DailySalesReportFrame view) {

        this.view = view;
        this.reportDAO = new DailySalesReportDAO();

        view.getLoadButton().addActionListener(e -> loadReport());
    }

    // LOAD DAILY REPORT
    private void loadReport() {

        Date selectedDate = (Date) view.getDateSpinner().getValue();

        LocalDate reportDate = selectedDate.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

        view.getTableModel().setRowCount(0);
        view.getProgressBar().setValue(0);
        view.getLoadButton().setEnabled(false);

        SwingWorker<List<DailySalesReport>, Integer> worker =
          new SwingWorker<List<DailySalesReport>, Integer>() {

            @Override
            protected List<DailySalesReport> doInBackground() {

                publish(10);

                List<DailySalesReport> reports =
                    reportDAO.getDailyReport(reportDate);

                publish(90);

                return reports;
            }

            @Override
            protected void process(List<Integer> progressValues) {

                int progress = progressValues.get(
                    progressValues.size() - 1
                );

                view.getProgressBar().setValue(progress);
            }

            @Override
            protected void done() {

                try {

                    List<DailySalesReport> reports = get();

                    for (DailySalesReport report : reports) {

                        view.getTableModel().addRow(new Object[]{
                            report.getProductName(),
                            report.getQuantitySold(),
                            "KES " + String.format(
                                "%,.2f",
                                report.getAmountEarned()
                            )
                        });
                    }

                    view.getProgressBar().setValue(100);

                    JOptionPane.showMessageDialog(
                        view,
                        "Daily sales report loaded successfully!"
                    );

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                        view, "Report loading was interrupted."
                    );

                } catch (ExecutionException e) {

                    JOptionPane.showMessageDialog(
                        view,
                        "Failed to load report: " + e.getCause().getMessage()
                    );

                } finally {

                    view.getLoadButton().setEnabled(true);
                }
            }
        };

        worker.execute();
    }
}