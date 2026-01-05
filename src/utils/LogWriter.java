package utils;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LogWriter {
    private static final String LOG_FILE = "delivery-log.txt";

    public static void write(String message){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE,true));
            bw.write("[" + LocalDateTime.now() + "]" + message);
            bw.newLine();
        }catch(IOException e){
            System.out.println("Error writing Log: "+ e.getMessage());
        }
    }

}
