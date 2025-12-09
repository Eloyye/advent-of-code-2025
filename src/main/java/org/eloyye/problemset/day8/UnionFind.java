package org.eloyye.problemset.day8;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

public class UnionFind {
    private Map<PlaygroundProblem.JunctionBox, PlaygroundProblem.JunctionBox> parent;
    private Map<PlaygroundProblem.JunctionBox, Integer> rank;
    private Map<PlaygroundProblem.JunctionBox, Integer> size;

    public UnionFind() {
        parent = new HashMap<>();
        rank = new HashMap<>();
        size = new HashMap<>();
    }

    public void union(PlaygroundProblem.JunctionBox from, PlaygroundProblem.JunctionBox to) {
        var root1 = find(from);
        var root2 = find(to);
        if (root1.equals(root2)) {
            return;
        }
        if (rank.getOrDefault(root1, 0) < rank.getOrDefault(root2, 0)) {
            parent.put(root1, root2);
            size.put(root2, size.getOrDefault(root2, 1) + size.getOrDefault(root1, 1));
        } else {
            parent.put(root2, root1);
            size.put(root1, size.getOrDefault(root1, 1) + size.getOrDefault(root2, 1));
            if (rank.getOrDefault(root1, 0).equals(rank.getOrDefault(root2, 0))) {
                rank.put(root1, rank.getOrDefault(root1, 0) + 1);
            }
        }
    }


    public PlaygroundProblem.JunctionBox find(PlaygroundProblem.JunctionBox from) {
        if (!parent.containsKey(from)) {
            parent.put(from, from);
        }
        if (from.equals(parent.get(from))) {
            return from;
        }
        parent.put(from, find(parent.get(from)));
        return parent.get(from);
    }

    public long findSetSize(PlaygroundProblem.JunctionBox junctionBox) {
        return this.size.getOrDefault(this.find(junctionBox), 0);
    }
}
