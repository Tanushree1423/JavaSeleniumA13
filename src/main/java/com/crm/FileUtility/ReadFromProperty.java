package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperty {

    public static String readProperty(String key) throws IOException {

        Properties prop = new Properties();

        String path = System.getProperty("user.dir")
                + "/src/test/resources/configuration.properties";

        FileInputStream fis = new FileInputStream(path);
        prop.load(fis);

        return prop.getProperty(key);
    }
}


