package medical.store.management.system.dao;

/**
 *
 * @author LENOVO
 */
public class PharmacyUtils {
    // Use user's home directory instead of E: drive
    public static String billPath = System.getProperty("user.home") + "\\Bills\\";
    
    // Alternative: Use C: drive if you prefer
    // public static String billPath = "C:\\Bills\\";
}