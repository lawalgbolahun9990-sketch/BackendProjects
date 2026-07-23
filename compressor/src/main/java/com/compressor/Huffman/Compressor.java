package com.compressor.Huffman;

import java.io.File;
import java.io.FileWriter;

import com.compressor.CompressionAlogorithm;

public class Compressor implements CompressionAlogorithm {
    
    Compressor(){}

    @Override
    public void compress(char[] data, String outputFilePath) {
        // Implementation for Huffman compression
        FrequencyTable frequencyTable = new FrequencyTable();
        for (char c : data) {
            frequencyTable.incrementFrequency((byte) c);
        }

        TreeBuilder treeBuilder = new TreeBuilder();
        Tree huffmanTree = treeBuilder.buildTree(frequencyTable);
        CodeTable codeTable = new CodeBuilder(huffmanTree).buildCodeTable();

        StringBuilder compressedDataBuilder = new StringBuilder();
        for (char c : data) {
            compressedDataBuilder.append(codeTable.getCode((byte) c));
        }
        byte[] compressedData = compressedDataBuilder.toString().getBytes();

        CompressedFileWriter compressedFileWriter = new CompressedFileWriter(outputFilePath);
        compressedFileWriter.writeCompressedData(compressedData);
    }
}
