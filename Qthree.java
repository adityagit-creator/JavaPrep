package Assign_1;

public class Qthree {
//     Q3. Write a program to check the password strength.
// -	Weak : only letters or only numbers, length<6
// -	Medium : (Letters+numbers, length>=6 and length<10)
// -	Strong : (letters+numbers+special characters, length >=10)

    public static void passwordRating(String password){
        if(password.length() < 6 || onlyLetters(password) || onlyNumbers(password)){
            System.out.println("\nStrength of Password "+password+" is weak");
        } 
        else if (password.length() >=10 && !onlylettersOrNumbers(password)){
            System.out.println("\nStrength of Password "+password+" is Strong");
        } else {
            System.out.println("\nStrength of Password "+password+" is Medium");
        };
    }
    public static boolean onlylettersOrNumbers(String s){
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
                continue;
            }
            else if(ch >= '0' && ch <= '9'){
                continue;
            }
            else {
                return false;
            }
        }
        return true;
    }
    public static boolean onlyLetters(String s){
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
                continue;
            }
            else {
                return false;
            }
        }
        return true;
    }
    public static boolean onlyNumbers(String s){
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                continue;
            }
            else {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String password = "abclic@3497";
        passwordRating(password);
    }
}
