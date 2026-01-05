package utils;

public class InputValidator {

    public static boolean isValidName(String name){
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidPhone(String phone){
        return phone != null && phone.matches("\\d{10}");
    }

    public static boolean isValidWeight(double weight){
        return weight > 0;
    }

    public static boolean isValidCity(String city){
        return city != null && !city.trim().isEmpty();
    }

    public static boolean isValidDistance(int distance) {
        return distance > 0;
    }
}
