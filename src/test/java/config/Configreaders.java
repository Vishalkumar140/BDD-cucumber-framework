package config;

import java.io.*;
import java.util.Properties;

public class Configreaders {

    Properties pro;
    public Configreaders() {
        File src = new File("src/test/java/config/config.properties");
        try {
            FileInputStream fis = new FileInputStream(src);
            pro = new Properties();
            pro.load(fis);

        } catch (Exception e) {
            System.out.println("Exception is " + e.getMessage());
        }

    }

    public String getAppilcationURL() {
        String url = pro.getProperty("baseURL");
        return url;
    }

    public String getUsername() {
        String url = pro.getProperty("Username");
        return url;
    }

    public String getPassword() {
        String url = pro.getProperty("Password");
        return url;
    }

    }



