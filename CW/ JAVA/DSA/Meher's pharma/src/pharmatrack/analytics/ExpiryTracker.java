package pharmatrack.analytics;

import pharmatrack.models.Medicine;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// A simplified B-Tree inspired structure for Range Queries on Expiry Dates
public class ExpiryTracker {
    
    // For simplicity in a university project, we simulate a multi-way tree's range querying 
    // by using a balanced structure. To keep code size manageable and focus on the concept of range queries,
    // we implement a basic node structure that can retrieve medicines within a date range.

    private class ExpiryNode {
        LocalDate expiryDate;
        Medicine medicine;
        ExpiryNode left, right;

        ExpiryNode(LocalDate expiryDate, Medicine medicine) {
            this.expiryDate = expiryDate;
            this.medicine = medicine;
        }
    }

    private ExpiryNode root;

    public void addMedicine(Medicine medicine) {
        root = addRec(root, medicine);
    }

    private ExpiryNode addRec(ExpiryNode node, Medicine medicine) {
        if (node == null) {
            return new ExpiryNode(medicine.getExpiryDate(), medicine);
        }
        if (medicine.getExpiryDate().isBefore(node.expiryDate)) {
            node.left = addRec(node.left, medicine);
        } else {
            node.right = addRec(node.right, medicine);
        }
        return node;
    }

    // Range query equivalent to B+ tree leaf traversal
    public List<Medicine> getMedicinesExpiringBetween(LocalDate start, LocalDate end) {
        List<Medicine> expiringMeds = new ArrayList<>();
        rangeQueryRec(root, start, end, expiringMeds);
        return expiringMeds;
    }

    private void rangeQueryRec(ExpiryNode node, LocalDate start, LocalDate end, List<Medicine> result) {
        if (node == null) return;

        if (node.expiryDate.compareTo(start) >= 0 && node.expiryDate.compareTo(end) <= 0) {
            rangeQueryRec(node.left, start, end, result);
            result.add(node.medicine);
            rangeQueryRec(node.right, start, end, result);
        } else if (node.expiryDate.compareTo(start) < 0) {
            rangeQueryRec(node.right, start, end, result);
        } else {
            rangeQueryRec(node.left, start, end, result);
        }
    }
}
