package commons;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Paths {
//    public static final String BASE_URL = "https://www.ndosiautomation.co.za";
//    public static final String BASE_PATH = "/APIDEV";
//
//    public static final String LOGIN        = "/login";
//    public static final String TESTIMONIALS = "/testimonials";
//    public static final String COURSES      = "/courses";
private static final Properties config = new Properties();

    static {
        try {
            InputStream input = Paths.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");
            config.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static final String BASE_URL  = config.getProperty("base.url");
    public static final String BASE_PATH = config.getProperty("base.path");
    public static final String EMAIL     = config.getProperty("email");
    public static final String PASSWORD  = config.getProperty("password");

    public static final String LOGIN        = "/login";
    public static final String TESTIMONIALS = "/testimonials";
    public static final String COURSES      = "/courses";
}
