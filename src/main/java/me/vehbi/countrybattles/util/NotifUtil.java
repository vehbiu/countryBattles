package me.vehbi.countrybattles.util;
import javax.swing.JOptionPane;

public final class NotifUtil {
    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
