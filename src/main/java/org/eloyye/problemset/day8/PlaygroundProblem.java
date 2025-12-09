package org.eloyye.problemset.day8;

import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Stream;

public class PlaygroundProblem {
    public PlaygroundProblem() {
    }

    private static HashMap<JunctionBox, List<JunctionBox>> buildAdjacencyListFromEdges(long numPairsAllowedToConnect, ArrayList<UndirectedEdge> edges) {
        var result = new HashMap<JunctionBox, List<JunctionBox>>();
        edges.sort(Comparator.comparing(UndirectedEdge::distance));
//        edges.stream().forEachOrdered(edge -> System.out.println(edge.from + " -> " + edge.to + " = " + edge.distance()));
        for (var i = 0; i < Math.min(numPairsAllowedToConnect, edges.size()); i++) {
            var edge = edges.get(i);
            result.computeIfAbsent(edge.from, _ -> new ArrayList<>()).add(edge.to);
            result.computeIfAbsent(edge.to, _ -> new ArrayList<>()).add(edge.from);
        }
        return result;
    }

    private static ArrayList<UndirectedEdge> calculateEdges(List<JunctionBox> nodes) {
        var edges = new ArrayList<UndirectedEdge>();
//        connect edges based on distance and number allowed
        for (var i = 0; i < nodes.size() - 1; i++) {
            for (var j = i + 1; j < nodes.size(); j++) {
                edges.add(new UndirectedEdge(nodes.get(i), nodes.get(j)));
            }
        }
        return edges;
    }

    private static ArrayList<JunctionBox> parseNodes(Stream<String> lines) {
        var nodes = new ArrayList<JunctionBox>();
        lines.forEach(line -> {
            var parts = line.split(",");
            var x = Long.parseLong(parts[0]);
            var y = Long.parseLong(parts[1]);
            var z = Long.parseLong(parts[2]);
            nodes.add(new JunctionBox(x, y, z));
        });
        return nodes;
    }

    public long findProductOfLastTwoJB(final @NotNull Stream<String> lines) {
        var nodes = parseNodes(lines);
        var adjacencyList = generateAdjacencyList(nodes);
        var sortedEdges = findSortedEdges(adjacencyList);
        System.out.printf("number of nodes: %d%n", nodes.size());
        UndirectedEdge lastEdge = findLastEdgeToConnectEntireJunctionBoxes(sortedEdges, nodes.size());
        return lastEdge.from.x * lastEdge.to.x;
    }

    @NotNull
    private UndirectedEdge findLastEdgeToConnectEntireJunctionBoxes(final @NotNull List<UndirectedEdge> sortedEdges, long findNumNodes) {
        var unionFind = new UnionFind();
        for (var edge : sortedEdges) {
            unionFind.union(edge.from, edge.to);
            long totalSetSize = unionFind.findSetSize(edge.from);
            System.out.println(totalSetSize);
            if (totalSetSize == findNumNodes) {
                return edge;
            }
        }
        assert false;
        return null;
    }

    @NotNull
    private List<UndirectedEdge> findSortedEdges(final @NotNull Map<JunctionBox, List<JunctionBox>> adjacencyList) {
        var result = new ArrayList<UndirectedEdge>();
        var trackEdges = new HashSet<UndirectedEdge>();
        adjacencyList.keySet().forEach(node -> {
            adjacencyList.get(node).forEach(neighbor -> {
                UndirectedEdge curEdge = new UndirectedEdge(node, neighbor);
                if (trackEdges.contains(curEdge)) {
                    return;
                }
                trackEdges.add(curEdge);
                result.add(curEdge);
            });
        });
        result.sort(Comparator.comparing(UndirectedEdge::distance));
        return result;
    }

    public long productOfSizeLargestCircuits(final @NotNull Stream<String> lines, final long numPairsAllowedToConnect) {
//        Convert lines into an adjacency list containing `numPairsAllowedToConnect` num of closest connections
//        this should give us a graph representation where each node is a junction box and edge is the closest connection.
        var adjacencyList = generateAdjacencyList(lines, numPairsAllowedToConnect);
        return findIslandSizeProducts(adjacencyList);
    }


    @NotNull
    private Map<JunctionBox, List<JunctionBox>> generateAdjacencyList(@NotNull List<JunctionBox> nodes) {
        var crossProdEdges = calculateEdges(nodes);
        var result = new HashMap<JunctionBox, List<JunctionBox>>();
        crossProdEdges.forEach(edge -> {
            result.computeIfAbsent(edge.from, _ -> new ArrayList<>()).add(edge.to);
            result.computeIfAbsent(edge.to, _ -> new ArrayList<>()).add(edge.from);
        });
        return result;
    }


        @NotNull
    private Map<JunctionBox, List<JunctionBox>> generateAdjacencyList(@NotNull Stream<String> lines, long numPairsAllowedToConnect) {
        var nodes = parseNodes(lines);
        var crossProdEdges = calculateEdges(nodes);

        return buildAdjacencyListFromEdges(numPairsAllowedToConnect, crossProdEdges);
    }

    @NotNull
    private Long findIslandSizeProducts(final @NotNull Map<JunctionBox, List<JunctionBox>> adjacencyList) {
        var visited = new HashSet<JunctionBox>();
        var numsSoFar = new HashSet<Long>();
        var minHeap = new PriorityQueue<Long>();

        adjacencyList.keySet().forEach(node -> {
            if (!visited.contains(node)) {
                long numIslands = findSizeIsland(node, adjacencyList, visited);
                numsSoFar.add(numIslands);
                minHeap.add(numIslands);
                if (minHeap.size() > 3) {
                    minHeap.poll();
                }
            }
        });
        var firstElem = minHeap.poll();
        assert firstElem != null;
        var secondElem = minHeap.poll();
        assert secondElem != null;
        var thirdElem = minHeap.poll();
        assert thirdElem != null;
        return firstElem * secondElem * thirdElem;
    }

    private long findSizeIsland(final @NotNull JunctionBox node, final @NotNull Map<JunctionBox, List<JunctionBox>> adjacencyList, final @NotNull Set<JunctionBox> visited) {
//        dfs implementation
        if (visited.contains(node)) {
            return 0L;
        }
        visited.add(node);
        var result = 1L;
        for (var neighbor : adjacencyList.get(node)) {
            result += findSizeIsland(neighbor, adjacencyList, visited);
        }
        return result;
    }

    public record JunctionBox(long x, long y, long z) {
        public long distanceTo(final @NotNull PlaygroundProblem.JunctionBox endPoint) {
            var absoluteDiffX = Math.pow(endPoint.x - x, 2);
            var absoluteDiffY = Math.pow(endPoint.y - y, 2);
            var absoluteDiffZ = Math.pow(endPoint.z - z, 2);
            return (long) Math.floor(Math.sqrt(absoluteDiffX + absoluteDiffY + absoluteDiffZ));
        }
    }

    public record UndirectedEdge(JunctionBox from, JunctionBox to){
        public long distance() {
            return from.distanceTo(to);
        }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UndirectedEdge edge = (UndirectedEdge) o;
            return (from.equals(edge.from) && to.equals(edge.to)) || (from.equals(edge.to) && to.equals(edge.from));
        }
    }

}
