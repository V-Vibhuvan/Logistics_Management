package utils;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import Exceptions.ValidationException;

public class ErrorHandler {

    public static String handle(Exception e){
        if( e instanceof InvalidInputException){
            return "Input Error: " + e.getMessage();
        }

        if(e instanceof NotFoundException){
            return "Not found: "+ e.getMessage();
        }

        if(e instanceof ValidationException){
            return "Validation Error: "+ e.getMessage();
        }

        return "Unexpected Error: " + e.getMessage();
    }
}
