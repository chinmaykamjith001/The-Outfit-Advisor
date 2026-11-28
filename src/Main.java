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


    String[] temps = getArray(json, "temperature_2m");
    String[] rain = getArray(json, "precipitation_probability");

    String result = "";
    for (int h = start; h <= end; h++) {
        result += h + ":00  " + temps[h] + "°F, " + rain[h] + "% rain\n";
    }
    return result;
}

    static String[] getArray(String json, String name) {
        String key = "\"" + name + "\":[";
        int from = json.indexOf(key) + key.length();
        int to = json.indexOf("]", from);
        String list = json.substring(from, to);
        return list.split(",");
    }
}