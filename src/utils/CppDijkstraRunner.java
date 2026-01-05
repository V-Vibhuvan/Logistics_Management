package utils;

import models.RouteResult;

import java.io.*;

public class CppDijkstraRunner {
    public static RouteResult findShortestRoute(String input){
        int distance = -1;
        String path = "";
        try{
            ProcessBuilder pb = new ProcessBuilder("dijkstra.exe");
            pb.redirectErrorStream(true);

            Process process = pb.start();

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));

            writer.write(input);
            writer.flush();
            writer.close();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while((line = reader.readLine()) != null){
                if(line.startsWith("DISTANCE")){
                    distance = Integer.parseInt(line.split("=")[1].trim());
                }
                if(line.startsWith("PATH=")){
                    path = line.substring(5).trim();
                }
            }
            process.waitFor();

        }catch(Exception e){
            e.printStackTrace();
        }

        return new RouteResult(distance,path);
    }
}
