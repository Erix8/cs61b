package lab9algorithms;

import lab9lib.ExtrinsicMinPQ;
import lab9lib.Lab9Graph;

import java.util.*;

/** Computes shortest paths from a single source node of a Lab9Graph using
 *  Dijkstra's algorithm, treating each edge weight as a distance.
 *
 *  All of the work happens in the constructor, which builds the shortest
 *  paths tree and records it in the instance variables below. The three
 *  query methods then just read off the answers. ExtrinsicMinPQ (provided)
 *  is the priority queue you'll want for the fringe: it supports
 *  changePriority, which Dijkstra's relies on. */
public class Lab9Dijkstras {
    private final String source;
    /** The best known distance from source to each node reached so far. */
    private final Map<String, Integer> distTo = new HashMap<>();
    /** The node we came from on the best known path to each node. */
    private final Map<String, String> edgeTo = new HashMap<>();

    /** Runs Dijkstra's algorithm on g starting from source.
     *  Throws IllegalArgumentException if source is not a node of g. */
    public Lab9Dijkstras(Lab9Graph g, String source) {
        if (!g.nodes().contains(source)) {
            throw new IllegalArgumentException("no such node: " + source);
        }
        this.source = source;
        ExtrinsicMinPQ pq = new ExtrinsicMinPQ();
        for (String node: g.nodes()) {
            distTo.put(node, Integer.MAX_VALUE);
            pq.add(node, Integer.MAX_VALUE);
        }

        distTo.put(source, 0);
        edgeTo.put(source, source);
        pq.changePriority(source, 0);

        while (pq.size() > 0) {
            String u = pq.removeSmallest();
            if (distTo.get(u) == Integer.MAX_VALUE) {
                break;
            }
            for (String v: g.neighbors(u)) {
                if (distTo.get(u) + g.edgeWeight(u, v) < distTo.get(v)) {
                    distTo.put(v, distTo.get(u) + g.edgeWeight(u, v));
                    edgeTo.put(v, u);
                    if (pq.contains(v)) {
                        pq.changePriority(v, distTo.get(v));
                    }
                }
            }
        }

    }

    /** Returns true if there is a path from the source to v. The source
     *  always has a path to itself. */
    public boolean hasPathTo(String v) {
        return distTo.get(v) != Integer.MAX_VALUE;
    }

    /** Returns the total weight of the shortest path from the source to v.
     *  Throws IllegalArgumentException if there is no path to v. */
    public int distTo(String v) {
        if (distTo.get(v) == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("there is no path to " + v);
        }
        return distTo.get(v);
    }

    /** Returns the shortest path from the source to v as a list of nodes,
     *  starting with the source and ending with v. The path to the source
     *  itself is the one-element list [source].
     *  Throws IllegalArgumentException if there is no path to v. */
    public List<String> shortestPathTo(String v) {
        if (!edgeTo.containsKey(v)) {
            throw new IllegalArgumentException("there is no path to " + v);
        }
        List<String> path = new ArrayList<>();
        path.add(v);
        while (!Objects.equals(v, source)) {
            v = edgeTo.get(v);
            path.add(v);
        }
        return path.reversed();
    }
}
