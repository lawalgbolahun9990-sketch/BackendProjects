package com.compressor.Huffman;

import java.util.HashMap;
import java.util.Map;

public class FrequencyTable {
    private Map<Integer, Long> frequencies = new HashMap<>();

    public FrequencyTable(){}
    public FrequencyTable(Map<Integer, Long> frequencies){
        this.frequencies = Map.copyOf(frequencies);
    }

    public long getFrequency(int key){
        return frequencies.getOrDefault(key, 0L);
    }
    public void incrementFrequency(int key){
        frequencies.put(key, frequencies.getOrDefault(key, 0L) + 1);
    }
    public Map<Integer, Long> getFrequencies() {
        return frequencies;
    }
}
