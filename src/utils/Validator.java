package utils;

import java.time.LocalDate;

public class Validator {
    public static boolean emailValidator(String email){
        return(email.contains("@") && email.contains(".") && email.indexOf("@")<email.lastIndexOf("."));  //todo -- proper regex
    }
    public static boolean phnNoValidator(String mobile){
        return (mobile.length()==10 && mobile.charAt(0)!='0' && mobile.matches(".*\\d{10}")); //todo -- what if i give "efvesvjeknvjekjvnkejn565675458"
    }
    public static boolean passwordValidator(String pswd){
        boolean check=true;
        if(pswd.length()<6){
            System.out.println("Password should contain minimum 6 characters");
            check = false;
        }
        else if(!pswd.matches(".*\\w.*")) {
            System.out.println("Password must contain at least one character");
            check=false;
        }
        else if(!pswd.matches(".*\\d.*")){
            System.out.println("Password must contain at least one number");
            check = false;
        }
        else if(!pswd.matches(".*\\W.*")) {
            System.out.println("Password must contain at least one special character");
            check=false;
        }
        return check;
    }
    public static boolean dobValidator(LocalDate dob){
        return (LocalDate.now().isAfter(dob));
    }

    public static boolean genderValidator(String gender){
        return (gender.equalsIgnoreCase("F") | gender.equalsIgnoreCase("M") | gender.equalsIgnoreCase("O"));
    }
    public static boolean notNullValidator(String str){
        return !str.isEmpty();
    }
}