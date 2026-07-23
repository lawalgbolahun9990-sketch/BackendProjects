package com.compressor.Huffman;

import java.io.FileOutputStream;
import java.io.IOException;

public class CompressedFileWriter {
    private String outputFilePath;

    public CompressedFileWriter(String outputFilePath) {
        this.outputFilePath = outputFilePath;
    }

    public void writeCompressedData(byte[] compressedData) {
        try (FileOutputStream fos = new FileOutputStream(outputFilePath)) {
            fos.write(compressedData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}