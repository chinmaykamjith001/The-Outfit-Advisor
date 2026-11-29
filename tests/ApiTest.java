import java.net.URL;
import java.util.Scanner;

public class ApiTest {
    public static void main(String[] args) throws Exception {
        String link = "https://api.open-meteo.com/v1/forecast?latitude=40.42&longitude=-86.91&hourly=temperature_2m,apparent_temperature,precipitation_probability&temperature_unit=fahrenheit&forecast_days=1&timezone=auto";
        URL url = new URL(link);
        Scanner scan = new Scanner(url.openStream());
        String json = "";
        while (scan.hasNextLine()) {
            json += scan.nextLine();
        }
        scan.close();

        System.out.println(json);

        //
    }
}