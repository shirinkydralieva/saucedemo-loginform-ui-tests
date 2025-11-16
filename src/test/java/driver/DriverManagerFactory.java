package driver;

public class DriverManagerFactory {

    public static DriverManager getManager(){
        return switch (System.getProperty("browser")) {
            case "edge" -> new EdgeDriverManager();
            case "firefox" -> new FirefoxDriverManager();
            default -> throw new IllegalArgumentException("Unsupported browser: " + System.getProperty("browser"));
        };
    }

}
