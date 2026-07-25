package pharmatrack.models;

import java.time.LocalDate;

public class Medicine {
    private String medicineId;
    private String name;
    private int stockLevel;
    private LocalDate expiryDate;
    private int demandFrequency;
    private String batchNumber;

    public Medicine(String medicineId, String name, int stockLevel, LocalDate expiryDate, int demandFrequency, String batchNumber) {
        this.medicineId = medicineId;
        this.name = name;
        this.stockLevel = stockLevel;
        this.expiryDate = expiryDate;
        this.demandFrequency = demandFrequency;
        this.batchNumber = batchNumber;
    }

    public String getMedicineId() { return medicineId; }
    public String getName() { return name; }
    public int getStockLevel() { return stockLevel; }
    public void setStockLevel(int stockLevel) { this.stockLevel = stockLevel; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public int getDemandFrequency() { return demandFrequency; }
    public String getBatchNumber() { return batchNumber; }

    @Override
    public String toString() {
        return "Medicine{" +
                "ID='" + medicineId + '\'' +
                ", Name='" + name + '\'' +
                ", Stock=" + stockLevel +
                ", Expiry=" + expiryDate +
                ", Demand=" + demandFrequency +
                ", Batch='" + batchNumber + '\'' +
                '}';
    }
}
