import java.net.URL;
import java.util.Scanner;
import javax.swing.*;

public class Main {

    // thresholds live here so they are easy to change in one place
    // these are arbitrary cutoffs I chose and can be changed in future
    static final int RAIN_THRESHOLD = 50;   // rain chance (%) at or above this counts as likely
    static final int SWING_THRESHOLD = 15;  // gap (°F) between coldest and warmest hour where one outfit won't fit the whole time
    static final int JACKET_CUTOFF = 50;    // below this feels-like temp we say jacket (arbitrary, personally chosen)
    static final int HOODIE_CUTOFF = 70;    // up to this we say hoodie, above it t-shirt and shorts (also personally chosen)

    public static void main(String[] args) {    
        // use a window with text fields and button so user can just type in their timings and submit 
        JFrame frame = new JFrame("Outfit Advisor");
        JPanel panel = new JPanel();

        JLabel startLabel = new JLabel("Start hour (0-23):");
        JTextField startField = new JTextField(5);
        JLabel endLabel = new JLabel("End hour (0-23):");
        JTextField endField = new JTextField(5);
        JButton submit = new JButton("Submit");
        JLabel latLabel = new JLabel("Latitude:");
        JTextField latField = new JTextField("40.42", 6);
        JLabel lonLabel = new JLabel("Longitude:");
        JTextField lonField = new JTextField("-86.91", 6);

        panel.add(startLabel);
        panel.add(startField);
        panel.add(endLabel);
        panel.add(endField);
        panel.add(latLabel);
        panel.add(latField);
        panel.add(lonLabel);
        panel.add(lonField);
        panel.add(submit);

        //takes current input in text fields to validate so we can then do computations on them 
        submit.addActionListener(e -> {
            int start;
            int end;
            try {
                start = Integer.parseInt(startField.getText().trim());
                end = Integer.parseInt(endField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter whole numbers for both hours.");
                return;
            }
            if (start < 0 || start > 23 || end < 0 || end > 23) {
                JOptionPane.showMessageDialog(frame, "Hours must be between 0 and 23.");
                return;
            }
            if (start > end) {
                JOptionPane.showMessageDialog(frame, "Start hour must be before end hour.");
                return;
            }

            double latitude;
            double longitude;
            // same try catch idea as the hours so bad text gives a message instead of crashing
            try {
                latitude = Double.parseDouble(latField.getText().trim());
                longitude = Double.parseDouble(lonField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter numbers for latitude and longitude.");
                return;
            }

            // earth only has latitudes from -90 to 90 and longitudes from -180 to 180, anything else would give the API a place that doesn't exist
            //parseDouble accepts the text "NaN" and every comparison with NaN is false, so it would slip past the range check
            if (Double.isNaN(latitude) || latitude < -90 || latitude > 90) {
                JOptionPane.showMessageDialog(frame, "Latitude must be between -90 and 90.");
                return;
            }
            if (Double.isNaN(longitude) || longitude < -180 || longitude > 180) {
                JOptionPane.showMessageDialog(frame, "Longitude must be between -180 and 180.");
                return;
            }

            // try catch is used because the API call could fail (no wifi) and we don't want a crash
            try {
                JOptionPane.showMessageDialog(frame, getAdvice(start, end, latitude, longitude));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Couldn't get the weather. Check your internet connection and try again");
            }
        });

        frame.add(panel);
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
    
    // Gets the outfit advice for the user's hours at the chosen location
    static String getAdvice(int start, int end, double latitude, double longitude) throws Exception {
        
        String json = fetchForecastJson(latitude, longitude);

        //We get two arrays, one with temp and one with precipitation chance for whole day
        // each array has 24 values so temps[9] would be Feels-Like temperature at 9am
        String[] temps = getHourlyValues(json, "temperature");
        String[] precipitation = getHourlyValues(json, "precipitation");

        // start lowTemp at max, highTemp at min, and maxRain at min so the first hour will replace them 
        double lowTemp = Integer.MAX_VALUE;
        double highTemp = Integer.MIN_VALUE;
        int maxRain = Integer.MIN_VALUE;

        //Use the coldest temp so the outfit is warm enough for the whole time, and the highest rain chance so one rainy hour is enough for an alert
        for (int i = start; i <= end; i++) {
            double temp = Double.parseDouble(temps[i]);
            int chance = Integer.parseInt(precipitation[i]);
            if (temp < lowTemp) {
                lowTemp = temp;
            }
            if (temp > highTemp) {
                highTemp = temp;
            }
            if (chance > maxRain) {
                maxRain = chance;
            }
        }

        return (buildAdvice(maxRain, lowTemp, highTemp));
    }

    //returns open meteo's forecast JSON for one location so we can use that to parse the weather info
    static String fetchForecastJson(double latitude, double longitude) throws Exception {
        // Getting Feels-like temp frmo open meteo as it accounts for wind and humidity, matching what it actually feels like
        //timezone=auto keeps the hour positions in the chosen location's local time, so hour 9 means 9am there
        String link = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude + "&hourly=apparent_temperature,precipitation_probability&temperature_unit=fahrenheit&forecast_days=1&timezone=auto";
        
        //Goes to api link and pulls JSON using a scanner so we don't need an external library
        URL url = new URL(link);
        Scanner scan = new Scanner(url.openStream());
        String json = "";
        while (scan.hasNextLine()) {
            json += scan.nextLine();
        }
        scan.close();
        return json;
    }

    static String buildAdvice(int maxRain, double lowTemp, double highTemp) {

        // rain at or above RAIN_THRESHOLD counts as likely; can be changed in future
        String alert = "";
        if (maxRain >= RAIN_THRESHOLD) {
            alert = "ALERT: Precipitation likely (" + maxRain + "%)\n";
        } else {
            alert = "No precipitation expected\n";
        }

        // big gap between the coldest and hottest hour means one outfit won't fit the whole time so we tell them to bring a layer, I put 15 (SWING_THRESHOLD) as my cutoff
        if (highTemp - lowTemp >= SWING_THRESHOLD) {
            alert += "ALERT: Big Feels-Like temperature swing (" + lowTemp + "°F to " + highTemp + "°F), bring an extra layer\n";
        }

        // based on lowest temp of the user-selected band, so the user isn't cold even at the coldest hour
        String outfit = "";
        if (lowTemp < JACKET_CUTOFF) {
            outfit = "Wear a jacket";
        } else if (lowTemp <= HOODIE_CUTOFF) {
            outfit = "Wear a hoodie";
        } else {
            outfit = "Wear a T-shirt and shorts";
        }

        if (maxRain >= RAIN_THRESHOLD) {
            outfit += " and bring an umbrella";
        }

        // return final string since dialog box will only show one message
        return alert + outfit + " (Feels-Like low of " + lowTemp + "°F)";
    }

    // the choice string lets us use the right key for temp and precipitation
    // The '[' at the end of the key makes sure we get the hourly list (crucial info) rather than units section
    static String[] getHourlyValues(String json, String choice){
        String key = "";
        // reads Feels-Like temperature
        if(choice.equals("temperature")){
            key +="\"apparent_temperature\":[";
        }
        else if(choice.equals("precipitation")){
            key += "\"precipitation_probability\":[";
        }
        int listStart = json.indexOf(key) + key.length();
        int listEnd = json.indexOf("]", listStart);
        String list = json.substring(listStart, listEnd);
        return list.split(",");
    }
}