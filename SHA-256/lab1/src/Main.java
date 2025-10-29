import java.security.*;

public class Main {

    public static void main(String[] args) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        String plainText = "hello";
        byte[] plainTextBytes = plainText.getBytes();
        md.update(plainTextBytes);
        byte[] cipherTextBytes = md.digest();
        for (int i = 0; i < cipherTextBytes.length; i++) {
            //System.out.print(cipherTextBytes[i]);
        }
        System.out.println(hexRepresentationDigest(cipherTextBytes));
    }

    public static String hexRepresentationDigest(byte[] d) {

        StringBuffer sb = new StringBuffer();

        for (byte b : d) {

            sb.append(String.format("%02x", b & 0xff));

        }

        return sb.toString();

    }
}
