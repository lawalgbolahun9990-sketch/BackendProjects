package com.compressor.Huffman;

public class Tree {
    private final Node root;

    // Constructor to create a new tree with a given root node
    public Tree(Node root) {
        this.root = root;
    }

    // Constructor to create a new tree by combining two trees
    public Tree(Tree leftTree, Tree rightTree) {
        this.root = new Node(-1, leftTree.getRoot().getFrequency() + rightTree.getRoot().getFrequency());
        this.root.setLeft(leftTree.getRoot());
        this.root.setRight(rightTree.getRoot());
    }
    public Node getRoot() {
        return root;
    }
}
