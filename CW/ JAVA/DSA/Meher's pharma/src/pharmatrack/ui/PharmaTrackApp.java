package pharmatrack.ui;

import pharmatrack.models.Medicine;
import pharmatrack.models.DeliveryTask;
import pharmatrack.inventory.MedicineCatalog;
import pharmatrack.inventory.StockBalancer;
import pharmatrack.analytics.DemandAnalyzer;
import pharmatrack.analytics.DistributionStats;
import pharmatrack.analytics.ExpiryTracker;
import pharmatrack.network.SupplyChainAnalyzer;
import pharmatrack.network.NetworkOptimizer;
import pharmatrack.routing.FastestDeliveryFinder;
import pharmatrack.routing.CostEvaluator;
import pharmatrack.routing.AllRoutesAnalyzer;
import pharmatrack.routing.SupplyScheduler;
import pharmatrack.reports.RecordSorter;
import pharmatrack.reports.DemandRanker;
import pharmatrack.reports.TopPrescribedDrugs;
import pharmatrack.reports.BatchSorter;
import pharmatrack.optimization.DeliveryScheduler;
import pharmatrack.optimization.ShipmentLoader;
import pharmatrack.optimization.StorageSelector;
import pharmatrack.optimization.GrowthTrendAnalyzer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PharmaTrackApp {

    private MedicineCatalog catalog = new MedicineCatalog();
    private StockBalancer balancer = new StockBalancer();
    private ExpiryTracker expiryTracker = new ExpiryTracker();
    private SupplyChainAnalyzer supplyChain = new SupplyChainAnalyzer();
    private NetworkOptimizer networkOpt = new NetworkOptimizer();
    private FastestDeliveryFinder deliveryFinder = new FastestDeliveryFinder();
    private CostEvaluator costEvaluator = new CostEvaluator();
    private AllRoutesAnalyzer allRoutes = new AllRoutesAnalyzer(4); // Example 4 nodes
    private SupplyScheduler scheduler = new SupplyScheduler();
    private Scanner scanner = new Scanner(System.in);

    public PharmaTrackApp() {
        initializeDummyData();
    }

    private void initializeDummyData() {
        Medicine m1 = new Medicine("M101", "Paracetamol", 500, LocalDate.of(2025, 12, 1), 200, "1001");
        Medicine m2 = new Medicine("M105", "Amoxicillin", 300, LocalDate.of(2024, 6, 15), 150, "1005");
        Medicine m3 = new Medicine("M102", "Ibuprofen", 450, LocalDate.of(2026, 1, 10), 300, "1002");
        Medicine m4 = new Medicine("M104", "Cetirizine", 1000, LocalDate.of(2025, 5, 20), 400, "1004");
        Medicine m5 = new Medicine("M103", "Aspirin", 200, LocalDate.of(2024, 11, 30), 100, "1003");

        catalog.insert(m1); catalog.insert(m2); catalog.insert(m3); catalog.insert(m4); catalog.insert(m5);
        balancer.insertStock(m1); balancer.insertStock(m2); balancer.insertStock(m3); balancer.insertStock(m4); balancer.insertStock(m5);
        expiryTracker.addMedicine(m1); expiryTracker.addMedicine(m2); expiryTracker.addMedicine(m3); expiryTracker.addMedicine(m4); expiryTracker.addMedicine(m5);

        supplyChain.addConnection("WarehouseA", "Pharmacy1");
        supplyChain.addConnection("WarehouseA", "Pharmacy2");
        supplyChain.addConnection("Pharmacy1", "HospitalA");

        networkOpt.addRoute("WarehouseA", "Pharmacy1", 10);
        networkOpt.addRoute("WarehouseA", "Pharmacy2", 15);
        networkOpt.addRoute("Pharmacy1", "Pharmacy2", 5);

        deliveryFinder.addRoute("WarehouseA", "Pharmacy1", 20);
        deliveryFinder.addRoute("Pharmacy1", "HospitalA", 10);

        costEvaluator.addRoute("WarehouseA", "Pharmacy1", 100);
        costEvaluator.addRoute("Pharmacy1", "Pharmacy2", -20); // Discounted back-route

        allRoutes.addRoute("W", "P1", 5);
        
        scheduler.addDependency("ProcureRawMaterials", "ManufactureDrugs");
        scheduler.addDependency("ManufactureDrugs", "QualityCheck");
        scheduler.addDependency("QualityCheck", "DistributeToWarehouses");
    }

    public void displayMenu() {
        int choice;

        do {
            System.out.println("\n=======================================================");
            System.out.println("          [+] PharmaTrack Enterprise Portal [+]        ");
            System.out.println("               Supply Chain & Inventory Ops            ");
            System.out.println("=======================================================");
            System.out.println("1. Pharmacy Stock Control & Catalog");
            System.out.println("2. Expiry Alerts & Demand Forecasting");
            System.out.println("3. Distribution Network Health & Audit");
            System.out.println("4. Delivery & Logistics Optimization");
            System.out.println("5. Management Reports & Drug Rankings");
            System.out.println("6. Resource Allocation & Planning");
            System.out.println("0. Secure Logout");
            System.out.print("Please enter a module number (0-6): ");
            
            choice = scanner.nextInt();

            switch (choice) {
                case 1: inventoryMenu(); break;
                case 2: analyticsMenu(); break;
                case 3: networkMenu(); break;
                case 4: routingMenu(); break;
                case 5: reportsMenu(); break;
                case 6: optimizationMenu(); break;
                case 0: System.out.println("Logging out of PharmaTrack... Have a great day!"); break;
                default: System.out.println("Invalid module selection. Please try again.");
            }
        } while (choice != 0);
    }

    private void inventoryMenu() {
        System.out.println("\n--- [Module 1] Pharmacy Stock Control ---");
        System.out.println("1. View Master Medicine Catalog");
        System.out.println("2. View Real-time Stock Levels (Balanced View)");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) catalog.printCatalog();
        else if (choice == 2) balancer.displayBalancedInventory();
    }

    private void analyticsMenu() {
        System.out.println("\n--- [Module 2] Expiry Alerts & Demand Forecasting ---");
        System.out.println("1. Scan for Expiring Medicines");
        System.out.println("2. Analyze Historical Demand Trends");
        System.out.println("3. View Cumulative Distribution Statistics");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("Medicines expiring between 2024-01-01 and 2025-01-01:");
            List<Medicine> expiring = expiryTracker.getMedicinesExpiringBetween(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1));
            for (Medicine m : expiring) System.out.println(m);
        } else if (choice == 2) {
            int[] dailyDemand = {10, 20, 15, 30, 25, 40, 50};
            DemandAnalyzer analyzer = new DemandAnalyzer(dailyDemand);
            System.out.println("Total demand from day 2 to 5: " + analyzer.queryTotalDemand(1, 5));
        } else if (choice == 3) {
            DistributionStats stats = new DistributionStats(10);
            stats.recordDistribution(1, 100);
            stats.recordDistribution(3, 200);
            System.out.println("Cumulative distribution up to day 4: " + stats.getCumulativeDistribution(4));
        }
    }

    private void networkMenu() {
        System.out.println("\n--- [Module 3] Distribution Network Health ---");
        System.out.println("1. Verify Supply Chain Connectivity");
        System.out.println("2. Audit Supply Chain for Redundancies");
        System.out.println("3. Generate Cost-Optimal Distribution Blueprint");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("Is network connected from WarehouseA? " + supplyChain.isNetworkConnected("WarehouseA"));
        } else if (choice == 2) {
            System.out.println("Are there redundant loops? " + supplyChain.hasRedundantRoutes());
        } else if (choice == 3) {
            System.out.println("Minimum Distribution Cost: " + networkOpt.calculateMinimumDistributionCost());
        }
    }

    private void routingMenu() {
        System.out.println("\n--- [Module 4] Delivery & Logistics Optimization ---");
        System.out.println("1. Calculate Fastest Delivery Routes");
        System.out.println("2. Evaluate Dynamic Transportation Costs (Include Discounts)");
        System.out.println("3. Analyze Global Distribution Matrices");
        System.out.println("4. Generate Supply Chain Operations Schedule");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            deliveryFinder.findFastestRoutes("WarehouseA");
        } else if (choice == 2) {
            costEvaluator.evaluateCosts("WarehouseA");
        } else if (choice == 3) {
            allRoutes.analyzeAllRoutes();
            allRoutes.printCostMatrix();
        } else if (choice == 4) {
            System.out.println("Supply Operation Schedule: " + scheduler.getSupplySchedule());
        }
    }

    private void reportsMenu() {
        System.out.println("\n--- [Module 5] Management Reports & Drug Rankings ---");
        List<Medicine> meds = catalog.getSortedCatalog();
        System.out.println("1. Generate Master Inventory Report (Sorted by ID)");
        System.out.println("2. View High-Demand Medications");
        System.out.println("3. Extract Top Prescribed Drugs");
        System.out.println("4. Audit Medicines by Batch Number");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            RecordSorter.sortRecords(meds);
            for (Medicine m : meds) System.out.println(m);
        } else if (choice == 2) {
            DemandRanker.rankByDemand(meds, 0, meds.size() - 1);
            for (Medicine m : meds) System.out.println(m);
        } else if (choice == 3) {
            TopPrescribedDrugs.sort(meds);
            for (Medicine m : meds) System.out.println(m);
        } else if (choice == 4) {
            BatchSorter.sortBatches(meds);
            for (Medicine m : meds) System.out.println(m);
        }
    }

    private void optimizationMenu() {
        System.out.println("\n--- [Module 6] Resource Allocation & Planning ---");
        System.out.println("1. Generate Optimal Delivery Schedule");
        System.out.println("2. Optimize Shipment Capacity Utilization");
        System.out.println("3. Maximize Warehouse Storage Efficiency");
        System.out.println("4. Forecast Market Demand Growth");
        System.out.print("Select action: ");
        int choice = scanner.nextInt();
        if (choice == 1) {
            List<DeliveryTask> tasks = new ArrayList<>();
            tasks.add(new DeliveryTask("T1", 8, 10, 100, 50));
            tasks.add(new DeliveryTask("T2", 9, 11, 200, 60));
            tasks.add(new DeliveryTask("T3", 10, 12, 150, 80));
            List<DeliveryTask> scheduled = DeliveryScheduler.scheduleDeliveries(tasks);
            System.out.println("Scheduled Tasks: " + scheduled);
        } else if (choice == 2) {
            List<Medicine> meds = catalog.getSortedCatalog();
            System.out.println("Max Shipment Utility: " + ShipmentLoader.loadShipment(meds, 1000));
        } else if (choice == 3) {
            List<Medicine> meds = catalog.getSortedCatalog();
            System.out.println("Optimal Storage Value: " + StorageSelector.selectOptimalStorage(meds, 1000));
        } else if (choice == 4) {
            int[] historicalDemands = {100, 150, 130, 180, 170, 200, 250};
            System.out.println("Longest Increasing Demand Trend Length: " + GrowthTrendAnalyzer.analyzeDemandGrowth(historicalDemands));
        }
    }

    public static void main(String[] args) {
        PharmaTrackApp app = new PharmaTrackApp();
        app.displayMenu();
    }
}
