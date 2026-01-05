package utils;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class IdGenerator implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE = "ids.dat";

    private Map<String,Integer> idMap = new HashMap<>();

    public IdGenerator() {
        load();
    }

    //Id generation for a category (Customer , package, driver ..)
    public int nextId(String key){
        int next = idMap.getOrDefault(key, 0 )+1;
        idMap.put(key, next);
        save();
        return next;
    }

    private void save(){
        try{
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE));
            oos.writeObject(idMap);
        } catch (IOException e) {
            System.err.println("Error saving ID file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void load(){
        File f = new File(FILE);
        if(!f.exists()) return;

        try{
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE));
            Object o = ois.readObject();
            if(o instanceof Map){
                idMap = (Map<String, Integer>) o;
            }
        }catch(Exception e){
            System.err.println("Error loading ID FIle: " + e.getMessage());
        }
    }
}
