package com.compressor;

import com.compressor.Huffman.FrequencyTable;

public class App {

    public static void main(String[] args) {
        FrequencyTable frequencyTable = new FrequencyTable();
        frequencyTable.incrementFrequency(1);
        frequencyTable.incrementFrequency(1);
        System.out.println(frequencyTable.getFrequency(1));
    }
}