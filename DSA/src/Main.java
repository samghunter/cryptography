import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.*;
import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws NoSuchAlgorithmException, IOException, SignatureException, InvalidKeyException {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("DSA");
        SecureRandom prng = SecureRandom.getInstance("SHA1PRNG");
        KeyPair keyPair = keyGen.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        int keySize = 1024;
        keyGen.initialize(keySize, prng);

        Signature signature = Signature.getInstance("DSA");
        signature.initSign(privateKey);
        byte[] messageBytes = Files.readAllBytes(Paths.get("test.txt"));
        signature.update(messageBytes);

        byte[] sign = signature.sign();

        FileOutputStream fout = new FileOutputStream("../src/signature.txt", true);

        for (byte b : sign) {
            fout.write(b);
        }

        fout.close();
    }
}
