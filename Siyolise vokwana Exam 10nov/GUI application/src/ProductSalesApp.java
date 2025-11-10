import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class ProductSalesApp extends JFrame {
    private final JTextArea dataArea;
    private final int[][] salesData = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}   // Year 2
    };

    public ProductSalesApp() {
        setLayout(new BorderLayout());

        // Create buttons
        JPanel buttonPanel = new JPanel();
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.NORTH);

        // Create text area for displaying data
        dataArea = new JTextArea(5, 20);
        dataArea.setEditable(false);
        add(new JScrollPane(dataArea), BorderLayout.CENTER);

        JLabel yearsProcessedLabel = new JLabel("Years Processed: " + salesData.length);
        add(yearsProcessedLabel, BorderLayout.SOUTH);

        // Button actions
        loadButton.addActionListener(e -> loadProductData());

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // For now, just show a message. Actual save functionality can be added.
                JOptionPane.showMessageDialog(ProductSalesApp.this, "Save functionality to be implemented.");
            }
        });



        loadProductData();

        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void loadProductData() {
        ProductSales productSales = new ProductSales(salesData);
        dataArea.setText(
                "Total Sales: " + productSales.GetTotalSales() + "\n" +
                        "Average Sales: " + productSales.GetAverageSales() + "\n" +
                        "Sales over limit: " + productSales.GetSalesOverLimit() + "\n" +
                        "Sales under limit: " + productSales.GetSalesUnderLimit()
        );
    }

    public static void main(String[] args) {
        new ProductSalesApp();
    }
}