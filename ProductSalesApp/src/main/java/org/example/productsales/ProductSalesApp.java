package org.example.productsales;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class ProductSalesApp extends JFrame {
    private JTextArea displayArea;
    private JLabel yearsProcessedLabel;
    private JButton loadButton, saveButton;
    private final int[][] sales = {
            {300, 150, 700},
            {250, 200, 600}
    };
    private final int SALES_LIMIT = 500;

    public ProductSalesApp() {
        super("Product Sales Application");
        setLayout(new FlowLayout());

        // Buttons
        loadButton = new JButton("Load Product Data");
        saveButton = new JButton("Save Product Data");
        displayArea = new JTextArea(10, 30);
        displayArea.setEditable(false);
        yearsProcessedLabel = new JLabel("Years Processed: 0");

        add(loadButton);
        add(saveButton);
        add(new JScrollPane(displayArea));
        add(yearsProcessedLabel);

        // Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");

        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        // Add menu items
        fileMenu.add(exitItem);
        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // Button Actions
        loadButton.addActionListener(e -> loadProductData());
        saveButton.addActionListener(e -> saveProductData());

        // Menu Actions
        exitItem.addActionListener(e -> System.exit(0));
        loadItem.addActionListener(e -> loadProductData());
        saveItem.addActionListener(e -> saveProductData());
        clearItem.addActionListener(e -> clearData());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setVisible(true);
    }

    // Load Product Data
    private void loadProductData() {
        int totalSales = 0;
        int numYears = sales.length;
        int overLimit = 0, underLimit = 0;
        int count = 0;

        for (int[] yearSales : sales) {
            for (int sale : yearSales) {
                totalSales += sale;
                if (sale >= SALES_LIMIT) {
                    overLimit++;
                } else {
                    underLimit++;
                }
                count++;
            }
        }

        ProductSales ps = new ProductSales();

        StringBuilder sb = new StringBuilder();
        sb.append("Total Sales: ").append(ps.GetTotalSales()).append("\n");
        sb.append("Average Sales: ").append(String.format("%.0f", ps.GetAverageSales())).append("\n");
        sb.append("Sales over limit: ").append(ps.GetSalesOverLimit()).append("\n");
        sb.append("Sales under limit: ").append(ps.GetSalesUnderLimit()).append("\n");

        displayArea.setText(sb.toString());
        yearsProcessedLabel.setText("Years Processed: " + ps.GetProductsProcessed());
    }

    // Save Product Data
    private void saveProductData() {
        String data = displayArea.getText();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data to save!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write("DATA LOG\n");
            writer.write("******************************\n");
            writer.write(data);
            writer.write("******************************\n");
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    // Clear Data
    private void clearData() {
        displayArea.setText("");
        yearsProcessedLabel.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductSalesApp::new);
    }
}