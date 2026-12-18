package com.houseconstruction.housegraph;

import java.util.*;

public class HouseGraph {

    private final Map<String, List<String>> graph = new LinkedHashMap<>();

    public void addVertex(String stage) {
        graph.putIfAbsent(stage, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);

        List<String> neighbors = graph.get(from);
        if (!neighbors.contains(to)) {
            neighbors.add(to);
        }
    }

    public void displayGraph() {
        System.out.println("House Construction Graph:");
        for (Map.Entry<String, List<String>> entry : graph.entrySet()) {
            String joined = String.join(" | ", entry.getValue());
            System.out.println(entry.getKey() + " --> " + joined);
        }
    }

    public void BFS(String start) {
        if (!graph.containsKey(start)) {
            System.out.println("\nStage not found: " + start);
            return;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.println("\nBFS Traversal:");
        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println(current);

            for (String next : graph.getOrDefault(current, Collections.emptyList())) {
                if (visited.add(next)) {
                    queue.add(next);
                }
            }
        }
    }

    public List<String> topologicalSort() {
        Map<String, Integer> indegree = new LinkedHashMap<>();
        for (String stage : graph.keySet()) {
            indegree.put(stage, 0);
        }

        for (List<String> neighbors : graph.values()) {
            for (String next : neighbors) {
                indegree.put(next, indegree.get(next) + 1);
            }
        }

        Queue<String> queue = new LinkedList<>();
        for (Map.Entry<String, Integer> entry : indegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }

        List<String> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            String current = queue.poll();
            order.add(current);

            for (String next : graph.getOrDefault(current, Collections.emptyList())) {
                int updated = indegree.get(next) - 1;
                indegree.put(next, updated);
                if (updated == 0) {
                    queue.add(next);
                }
            }
        }

        System.out.println("\nCorrect Construction Order:");
        if (order.size() != graph.size()) {
            System.out.println("Error: Cycle detected!");
            return Collections.emptyList();
        }

        for (int i = 0; i < order.size(); i++) {
            System.out.println((i + 1) + ". " + order.get(i));
        }
        return order;
    }

    public static void main(String[] args) {
        HouseGraph house = new HouseGraph();

        house.addEdge("تجهيز الأرض", "حفر الأساس");
        house.addEdge("حفر الأساس", "صب الخرسانة");
        house.addEdge("صب الخرسانة", "بناء الأعمدة");
        house.addEdge("بناء الأعمدة", "بناء الجدران");
        house.addEdge("بناء الجدران", "تركيب السقف");
        house.addEdge("بناء الجدران", "تركيب الكهرباء");
        house.addEdge("بناء الجدران", "تركيب السباكة");
        house.addEdge("تركيب الكهرباء", "اللياسة");
        house.addEdge("تركيب السباكة", "اللياسة");
        house.addEdge("تركيب السقف", "تركيب الأبواب والنوافذ");
        house.addEdge("اللياسة", "الطلاء");
        house.addEdge("تركيب الأبواب والنوافذ", "الطلاء");
        house.addEdge("الطلاء", "التشطيبات النهائية");

        house.displayGraph();
        house.BFS("تجهيز الأرض");
        house.topologicalSort();
    }
}