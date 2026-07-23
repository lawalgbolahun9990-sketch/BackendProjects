package com.compressor.Huffman;

import java.util.HashMap;
import java.util.Map;

public class CodeTable {
    private Map<Integer, String> codes = new HashMap<>();

    public CodeTable(){}
    public CodeTable(Map<Integer, String> codes){
        this.codes = Map.copyOf(codes);
    }

    public String getCode(int key){
        return codes.getOrDefault(key, "");
    }

    public void addCode(int key, String code){
        codes.put(key, code);
    }

    public Map<Integer, String> getCodes() {
        return codes;
    }
}
