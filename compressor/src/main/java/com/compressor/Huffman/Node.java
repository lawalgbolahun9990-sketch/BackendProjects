package com.compressor.Huffman;

public class Node {
    private final long frequency;
    private final int symbol;
    private Node left;
    private Node right;
    private String code;

    public Node(int symbol, long frequency) {
        this.frequency = frequency;
        this.symbol = symbol;
        this.left = null;
        this.right = null;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
    public boolean isRoot() {
        return left != null && right != null;
    }
    public long getFrequency() {
        return frequency;
    }
    public int getSymbol() {
        return symbol;
    }
    public Node getLeft() {
        return left;
    }
    public Node getRight() {
        return right;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public void setLeft(Node left) {
        this.left = left;
    }
    public void setRight(Node right) {
        this.right = right;
    }
}
