

public class Main {
    public static void main(String[] args) {
        String password = "hellomate123";
        String salt = BCrypt.gensalt(12);
        String securePass = BCrypt.hashpw(password,salt);
        System.out.println(securePass);
        if(BCrypt.checkpw(password, securePass))
            System.out.println("they match!");

    }
}
