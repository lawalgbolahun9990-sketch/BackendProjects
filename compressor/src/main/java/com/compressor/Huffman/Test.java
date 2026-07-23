package com.compressor.Huffman;

public class Test {
    
    public static void main(String[] args) {
        FrequencyTable frequencyTable = new FrequencyTable();
        frequencyTable.incrementFrequency(1);
        System.out.println(frequencyTable.getFrequency(1));
    }
}
