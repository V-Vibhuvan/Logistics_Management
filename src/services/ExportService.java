package services;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportService {

    public static<T> void exportList(String filename, List<T> list){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
            for(T item : list){
                bw.write(item.toString());
                bw.newLine();
            }
        }catch(IOException e){
            System.out.println("Error exporting list: " + e.getMessage());
        }
    }
}
