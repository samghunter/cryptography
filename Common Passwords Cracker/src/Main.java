import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;

public class Main {

    public static ArrayList<String> getHashes() {

        ArrayList<String> hashes = new ArrayList<String>();

        try {
            File myObj = new File("hashedpasswords.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                hashes.add(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return hashes;
    }

    public static ArrayList<String> getPasswords(){

        ArrayList<String> passwords = new ArrayList<String>();

        try {
            File myObj = new File("commonpasswords.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                passwords.add(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return passwords;
    }

    public static ArrayList<String> hashPasswords(ArrayList<String> passwords) throws NoSuchAlgorithmException {
        ArrayList<String> hashedCommonPasswords = new ArrayList<String>();
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        for(int i = 0; i < passwords.size(); i++){
            byte[] encodedhash = digest.digest(passwords.get(i).getBytes(StandardCharsets.UTF_8));
            hashedCommonPasswords.add(hexRepresentationDigest(encodedhash));
        }

        return hashedCommonPasswords;

    }

    public static String hexRepresentationDigest(byte [] d)
    {
        StringBuffer sb = new StringBuffer();
        for (byte b : d)
        {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }

    public static Boolean search(String target, ArrayList<String> hashPasswords){
        if(hashPasswords.contains(target))
            return true;
        else
            return false;
    }

    public static void main(String[] args) throws NoSuchAlgorithmException {
        ArrayList<String> passwords = getPasswords();
        ArrayList<String> hashes = getHashes();
        ArrayList<String> hashedPasswords = hashPasswords(passwords);
        for(int i = 0; i < hashedPasswords.size(); i++){
            if(hashes.contains(hashedPasswords.get(i))){
                System.out.println(passwords.get(i) + " is a match!");
            }
        }
    }
}
