
package project.ApexGlobal.Utilities;



public class ConfigReader {
    
    public static String getBrowser() {       
        return System.getProperty("browser");
    }
    
    public static String getURL() {    
    	return System.getProperty("url");    	
    }
    
    public static String getUsername() {
    	return System.getProperty("username");
    }
    
    public static String getPassword() {
    	return System.getProperty("password");
    }
    
    public static String getInvalidUsername() {
    	return System.getProperty("invUsername");
    }
    
    public static String getInvalidPassword() {
    	return System.getProperty("invPassword");
    }
}
