package com.compressor.Huffman;

public class CodeBuilder {
    Tree huffmanTree;
    CodeTable codeTable;

    CodeBuilder(Tree huffmanTree) {
        this.huffmanTree = huffmanTree;
        this.codeTable = new CodeTable();
    }
    public CodeTable buildCodeTable() {
        buildCode(huffmanTree.getRoot(), "", codeTable);
        return codeTable;
    }
    // Method to build the code for each symbol in the Huffman tree
    private void buildCode(Node node, String code, CodeTable codeTable) {
        if (node == null) {
            return;
        }

        // If the node is a leaf node, add the symbol and its code to the code table
        if (node.getLeft() == null && node.getRight() == null) {
            codeTable.addCode(node.getSymbol(), code);
            return;
        }

        // Traverse the left subtree and append '0' to the code
        buildCode(node.getLeft(), code + "0", codeTable);

        // Traverse the right subtree and append '1' to the code
        buildCode(node.getRight(), code + "1", codeTable);
    }
   
}
