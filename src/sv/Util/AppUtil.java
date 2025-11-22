package sv.Util;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class AppUtil {

    public static String sendRequest(String url, String method, String body) {
        try {
            URL u = new URL(url);
            HttpURLConnection conn = (HttpURLConnection) u.openConnection();
            conn.setRequestMethod(method);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoInput(true);

            if (body != null) {
                conn.setDoOutput(true);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(body.getBytes());
                }
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null)
                sb.append(line);

            return sb.toString();

        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
