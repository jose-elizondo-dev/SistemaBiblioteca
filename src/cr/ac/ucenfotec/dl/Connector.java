package cr.ac.ucenfotec.dl;

import java.io.FileInputStream;
import java.util.Properties;


public class Connector {
    private static DBAccess dbAccess;

    public static DBAccess getConnection() throws Exception {
        if (dbAccess == null) {
            Properties props = new Properties();
            props.load(new FileInputStream("src/cr/ac/ucenfotec/db.properties"));

            String url = props.getProperty("url");
            String user = props.getProperty("user");
            String pass = props.getProperty("password");

            dbAccess = new DBAccess(url, user, pass);
        }
        return dbAccess;
    }
}