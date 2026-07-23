package com.compressor.Huffman;

import java.util.Map;
import java.util.PriorityQueue;

public class TreeBuilder {
    private Tree tree;

    TreeBuilder() {
        this.tree = null;
    }
    TreeBuilder(Tree tree, CodeTable codeTable) {
        this.tree = tree;
    }

    Tree buildTree(FrequencyTable frequencyTable) {
        // Implementation for building the Huffman tree based on the frequency table
        PriorityQueue<Tree> queue = new PriorityQueue<>((a, b) -> Long.compare(a.getRoot().getFrequency(), b.getRoot() .getFrequency()));
        for (Map.Entry<Integer, Long> entry : frequencyTable.getFrequencies().entrySet()) {
            queue.add(new Tree(new Node(entry.getKey(), entry.getValue())));
        }

        while (queue.size() > 1) {
            // Combine the two trees with the lowest frequencies
            Tree left = queue.poll();
            Tree right = queue.poll();
            Node parent = new Node(-1, left.getRoot().getFrequency() + right.getRoot().getFrequency());
            parent.setLeft(left.getRoot());
            parent.setRight(right.getRoot());
            queue.add(new Tree(parent));
            left.getRoot().setCode("0");
            right.getRoot().setCode("1");
        }

        tree = queue.poll();
        return tree;
    }

    
}
