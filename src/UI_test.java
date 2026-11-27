import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        int start = Integer.parseInt(JOptionPane.showInputDialog("Start hour (0-23):"));
        int end = Integer.parseInt(JOptionPane.showInputDialog("End hour (0-23):"));

        JOptionPane.showMessageDialog(null, "Outside from " + start + ":00 to " + end + ":00");
    }
}
