// stores past calculations in a directory based on their dates
// TODO: store history in a csv file
package com.nate;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;;

public class History {

    private File historyDir = new File("BackendProjects\\calculator\\src\\main\\java\\com\\nate\\HistoryStorage");

    History() {
        if (!historyDir.exists())
            historyDir.mkdir();
    }

    public void addToHistory(String str) {
        // ensure that duplicate history files are renamed
        File history = handleDuplicate(new File(historyDir.getAbsolutePath() + "\\" + getDate() + ".txt"));

        try (PrintWriter out = new PrintWriter(history)) {
            out.write(str);
            history.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void clearHistory(){
        if(historyDir.exists())
            historyDir.delete();

        //historyDir.mkdir();
    }

    // Converts the ':' in Date's toString Method tp '-'
    private String getDate() {
        var d = new Date();
        String date = d.toString();

        int index = date.indexOf(':');
        String formatted = date.substring(0, index) + "-";
        formatted += date.substring(index + 1, date.indexOf(':', index + 1)) + "-";
        index = date.indexOf(':', index + 1);
        formatted += date.substring(index + 1);

        return formatted;
    }

    // renames duplicate files
    private File handleDuplicate(File file) {
        if (!file.exists())
            return file;

        while (file.exists()) {
            int typeIndex = file.getName().indexOf('.');
            if(typeIndex < 0) typeIndex = file.getName().length();
            String prevName = file.getName().substring(0, typeIndex);
            String fileType = file.getName().substring(typeIndex);
            // store the directory path for the new name
            String newName = historyDir.getAbsolutePath() + "\\";
            // the file name already has a number
            if (prevName.charAt(prevName.length() - 1) == ')') {
                int index = prevName.length() - 2;
                while (Character.isDigit(prevName.charAt(index))) {
                    index--;
                }
                int fileNum = Integer.parseInt(prevName.substring(index + 1, prevName.indexOf(')')));

                newName += prevName.substring(0, prevName.indexOf('(')) + "(" + ++fileNum + ")";
                file = new File(newName + fileType);
            } else {
                // add directory name to prev name
                file = new File(newName + prevName + "(1)" + fileType);
            }
        }
        return file;
    }
}
