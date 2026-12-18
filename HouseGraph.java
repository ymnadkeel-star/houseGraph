
package com.houseconstruction.housegraph;

import java.util.*;

public class HouseGraph {

    // قائمة المراحل والعلاقات بينها
    private final Map<String, List<String>> graph = new LinkedHashMap<>();

    // إضافة مرحلة جديدة
    public void addVertex(String stage) {
        graph.putIfAbsent(stage, new ArrayList<>());
    }

    // إضافة علاقة بين مرحلتين
    public void addEdge(String from, String to) {
        addVertex(from);
        addVertex(to);

        graph.get(from).add(to);
    }

    // عرض الجراف
    public void displayGraph() {
        System.out.println("House Construction Graph:");

        for (String stage : graph.keySet()) {
            System.out.print(stage + " --> ");

            for (String next : graph.get(stage)) {
                System.out.print(next + " | ");
            }

            System.out.println();
        }
    }

    // البحث بالعرض BFS
    public void BFS(String start) {

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.println("\nBFS Traversal:");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.println(current);

            for (String next : graph.get(current)) {

                if (!visited.contains(next)) {

                    visited.add(next);
                    queue.add(next);
                }
            }
        }
    }

    // ترتيب مراحل البناء حسب الاعتماديات
    public void topologicalSort() {

        Map<String, Integer> indegree = new HashMap<>();

        // إعطاء كل مرحلة قيمة صفر في البداية
        for (String stage : graph.keySet()) {
            indegree.put(stage, 0);
        }

        // حساب عدد المراحل السابقة لكل مرحلة
        for (String stage : graph.keySet()) {

            for (String next : graph.get(stage)) {

                indegree.put(
                    next,
                    indegree.get(next) + 1
                );
            }
        }

        Queue<String> queue = new LinkedList<>();

        // إضافة المراحل التي ليس لها متطلبات سابقة
        for (String stage : graph.keySet()) {

            if (indegree.get(stage) == 0) {
                queue.add(stage);
            }
        }

        int count = 0;

        System.out.println("\nCorrect Construction Order:");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.println(++count + ". " + current);

            for (String next : graph.get(current)) {

                indegree.put(
                    next,
                    indegree.get(next) - 1
                );

                if (indegree.get(next) == 0) {
                    queue.add(next);
                }
            }
        }

        // التأكد من عدم وجود دورة في الجراف
        if (count != graph.size()) {
            System.out.println("Error: Cycle detected!");
        }
    }

    public static void main(String[] args) {

        HouseGraph house =
            new HouseGraph();

        // مراحل بناء المنزل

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

        // عرض العلاقات
        house.displayGraph();

        // تطبيق BFS
        house.BFS("تجهيز الأرض");

        // تطبيق Topological Sort
        house.topologicalSort();
    }
}

