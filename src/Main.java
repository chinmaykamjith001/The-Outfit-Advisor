import java.net.URL;
import java.util.Scanner;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Outfit Advisor");
        JPanel panel = new JPanel();

        JLabel startLabel = new JLabel("Start hour (0-23):");
        JTextField startField = new JTextField(5);
        JLabel endLabel = new JLabel("End hour (0-23):");
        JTextField endField = new JTextField(5);
        JButton submit = new JButton("Submit");

        panel.add(startLabel);
        panel.add(startField);
        panel.add(endLabel);
        panel.add(endField);
        panel.add(submit);

        submit.addActionListener(e -> {
            int start = Integer.parseInt(startField.getText());
            int end = Integer.parseInt(endField.getText());

            try {
                JOptionPane.showMessageDialog(frame, getWeather(start, end));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Couldn't get the weather.");
            }
        });

        frame.add(panel);
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static String getWeather(int start, int end) throws Exception {
        String link = "https://api.open-meteo.com/v1/forecast?latitude=40.42&longitude=-86.91"
                + "&hourly=temperature_2m,precipitation_probability"
                + "&temperature_unit=fahrenheit&forecast_days=1&timezone=auto";

        URL url = new URL(link);
        Scanner scan = new Scanner(url.openStream());
        String json = "";
        while (scan.hasNextLine()) {
            json += scan.nextLine();
        }
        scan.close();

        String[] temps = getTemps(json);
        String[] rain = getRain(json);

        double lowTemp = Integer.MAX_VALUE;
        int maxRain = Integer.MIN_VALUE;

        for (int i = start; i <= end; i++) {
            double temp = Double.parseDouble(temps[i]);
            int chance = Integer.parseInt(rain[i]);
            if (temp < lowTemp) {
                lowTemp = temp;
            }
            if (chance > maxRain) {
                maxRain = chance;
            }
        }

        String alert = "";
        if (maxRain >= 50) {
            alert = "ALERT: Rain likely (" + maxRain + "%)\n";
        } else {
            alert = "No rain expected\n";
        }

        String outfit = "";
        if (lowTemp < 50) {
            outfit = "Wear a jacket";
        } else if (lowTemp <= 70) {
            outfit = "Wear a hoodie";
        } else {
            outfit = "Wear a T-shirt and shorts";
        }

        if (maxRain >= 50) {
            outfit += " and bring an umbrella";
        }

        return alert + outfit + " (low of " + lowTemp + "°F)";
    }

    static String[] getTemps(String json) {
        String key = "\"temperature_2m\":[";
        int listStart = json.indexOf(key) + key.length();
        int listEnd = json.indexOf("]", listStart);
        String list = json.substring(listStart, listEnd);
        return list.split(",");
    }

    static String[] getRain(String json) {
        String key = "\"precipitation_probability\":[";
        int listStart = json.indexOf(key) + key.length();
        int listEnd = json.indexOf("]", listStart);
        String list = json.substring(listStart, listEnd);
        return list.split(",");
    }    
}