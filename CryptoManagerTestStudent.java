import static org.junit.Assert.*;
import org.junit.Test;

public class CryptoManagerTestStudent {

    @Test
    public void testIsStringInBounds() {
        // Valid string
        assertTrue(CryptoManager.isStringInBounds("HELLO WORLD"));

        // Invalid (contains lowercase)
        assertFalse(CryptoManager.isStringInBounds("Hello WORLD"));

        // Invalid (contains char below range)
        assertFalse(CryptoManager.isStringInBounds("\tTAB"));
    }

    @Test
    public void testCaesarEncryption() {
        String plain = "HELLO WORLD";
        String encrypted = CryptoManager.caesarEncryption(plain, 5);

        // Should decrypt back correctly
        assertEquals(plain, CryptoManager.caesarDecryption(encrypted, 5));
    }

    @Test
    public void testCaesarDecryption() {
        String encrypted = "MJQQT%BTWQI"; // HELLO WORLD shifted by 5
        String decrypted = CryptoManager.caesarDecryption(encrypted, 5);

        assertEquals("HELLO WORLD", decrypted);
    }

    @Test
    public void testBellasoEncryption() {
        String plain = "TEST STRING";
        String key = "CMSC";

        String encrypted = CryptoManager.bellasoEncryption(plain, key);

        // Check decrypt returns original
        assertEquals(plain, CryptoManager.bellasoDecryption(encrypted, key));
    }

    @Test
    public void testBellasoDecryption() {
        String key = "CMSC";

        // Encrypt first
        String encrypted = CryptoManager.bellasoEncryption("JAVA PROJECT", key);

        // Now test decryption
        String decrypted = CryptoManager.bellasoDecryption(encrypted, key);

        assertEquals("JAVA PROJECT", decrypted);
    }
}
