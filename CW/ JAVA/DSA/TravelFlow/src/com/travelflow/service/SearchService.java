package com.travelflow.service;

import com.travelflow.datastructures.MinHeap;
import com.travelflow.datastructures.MaxHeap;
import com.travelflow.datastructures.PriorityQueue;
import com.travelflow.model.Route;
import com.travelflow.model.ServiceRequest;
import com.travelflow.util.IDGenerator;

import java.util.Scanner;

/**
 * Provides Top-K search using heaps and priority-based com.travelflow.service request handling.
 *
 * DSA: Heaps & Priority Queues (M5 – CO5)
 */
public class SearchService {

    private final RouteService routeService;
    private final PriorityQueue servicePQ;

    public SearchService(RouteService routeService) {
        this.routeService = routeService;
        this.servicePQ = new PriorityQueue(50);
    }

    /** Find Top-K the cheapest routes using MinHeap. */
    public void findTopKCheapest(Scanner sc) {
        System.out.print("  Enter K (number of cheapest routes): ");
        int k = Integer.parseInt(sc.nextLine().trim());

        Route[] routes = routeService.getRoutes();
        int count = routeService.getRouteCount();
        if (count == 0) {
            System.out.println("  No routes available.");
            return;
        }

        MinHeap minHeap = new MinHeap(count);
        for (int i = 0; i < count; i++) {
            minHeap.insert(routes[i]);
        }

        System.out.println("  Top-" + k + " Cheapest Routes:");
        int printed = 0;
        while (!minHeap.isEmpty() && printed < k) {
            Route r = minHeap.extractMin();
            System.out.println("  " + (printed + 1) + ". " + r);
            printed++;
        }
    }

    /** Submit a com.travelflow.service request with priority. */
    public void submitServiceRequest(Scanner sc) {
        System.out.print("  Enter User ID: ");
        String userId = sc.nextLine().trim();
        System.out.print("  Description: ");
        String desc = sc.nextLine().trim();
        System.out.print("  Priority (1-10, 10=highest): ");
        int priority = Integer.parseInt(sc.nextLine().trim());

        String reqId = IDGenerator.nextServiceId();
        ServiceRequest request = new ServiceRequest(reqId, userId, desc, priority);
        servicePQ.enqueue(request);
        System.out.println("  [SUCCESS] Service request " + reqId + " submitted (priority=" + priority + ").");
    }

    /** Process the highest-priority com.travelflow.service request. */
    public void processHighestPriority() {
        ServiceRequest req = servicePQ.dequeue();
        if (req == null) {
            System.out.println("  [INFO] No com.travelflow.service requests pending.");
            return;
        }
        System.out.println("  [PROCESSED] " + req);
    }
}