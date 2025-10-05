package speciesapp.utils;

import java.security.MessageDigest;

// this is a lil util class to hash passwds using SHA-256
public class PasswordUtil {
    // hashes the plain text pass and returns it as a hex string
    public static String hashPassword(String password) {
        try {
            // get a sha256 hash engine thing
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            // encode passwd into bytes using utf-8 and digest it
            byte[] hash = md.digest(password.getBytes("UTF-8"));

            // build the string from
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                // add byte to string in 2 digit hex format
                sb.append(String.format("%02x", b));
            }
            return sb.toString(); // done, return the hashed string
        } catch (Exception e) {
            // if exception, panic we need hash
            throw new RuntimeException(e);
        }
    }
}

