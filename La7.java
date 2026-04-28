/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.la7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author billk
 */
public class La7 {

    public static void main(String[] args) {
        // 1. Add vertices for all labeled buildings
        String[] vertices = {
            "Liberal Arts",                 // 0
            "Student Services",             // 1
            "Health Careers & Sciences",    // 2
            "Health Technologies Center",   // 3
            "Recreation Center",            // 4
            "Technology Learning Center",   // 5
            "Business & Technology",        // 6
            "Theatre"                       // 7
        };

        // 2. Add edges for connected walking areas
        List<Edge> edges = new ArrayList<>();

        addUndirectedEdge(edges, 0, 1); // Liberal Arts <-> Student Services
        addUndirectedEdge(edges, 0, 7); // Liberal Arts <-> Theatre
        addUndirectedEdge(edges, 1, 2); // Student Services <-> Health Careers & Sciences
        addUndirectedEdge(edges, 1, 4); // Student Services <-> Recreation Center
        addUndirectedEdge(edges, 2, 3); // Health Careers & Sciences <-> Health Technologies Center
        addUndirectedEdge(edges, 2, 5); // Health Careers & Sciences <-> Technology Learning Center
        addUndirectedEdge(edges, 3, 4); // Health Technologies Center <-> Recreation Center
        addUndirectedEdge(edges, 4, 5); // Recreation Center <-> Technology Learning Center
        addUndirectedEdge(edges, 5, 6); // Technology Learning Center <-> Business & Technology
        addUndirectedEdge(edges, 6, 7); // Business & Technology <-> Theatre
        
        // 3. Create the graph
        UnweightedGraph<String> graph = new UnweightedGraph<>(Arrays.asList(vertices), edges);

        System.out.println("Edges in the graph:");
        graph.printEdges();

        // 4. Perform DFS starting from Business & Technology
        int start = 6;
        UnweightedGraph<String>.SearchTree dfsTree = graph.dfs(start);

        // 5. Print search order
        System.out.println("\nDFS Search Order:");
        for (int index : dfsTree.getSearchOrder()) {
            System.out.println(index + " - " + graph.getVertex(index));
        }
 // 6. Print parent-child relationships
        System.out.println("\nParent-Child Relationships:");
        for (int i = 0; i < graph.getSize(); i++) {
            int parent = dfsTree.getParent(i);

            if (parent != -1) {
                System.out.println(graph.getVertex(parent) + " -> " + graph.getVertex(i));
            }
        }

        // 7. Print paths from Business & Technology
        System.out.println("\nPaths from Business & Technology:");

        dfsTree.printPath(3); // Health Technologies Center
        System.out.println();

        dfsTree.printPath(1); // Student Services
        System.out.println();

        dfsTree.printPath(4); // Recreation Center
        System.out.println();
        
         // 8. Print the entire DFS tree
        System.out.println("\nEntire DFS Tree:");
        dfsTree.printTree();
    }

    // Since walking paths go both directions, add both edges
    public static void addUndirectedEdge(List<Edge> edges, int u, int v) {
        edges.add(new Edge(u, v));
        edges.add(new Edge(v, u));
    }
}
