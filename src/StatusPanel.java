import javax.swing.*;
import java.awt.*;

public class StatusPanel extends JPanel {
    private JLabel missLbl = new JLabel("Miss: 0");
    private JLabel strikeLbl = new JLabel("Strikes: 0");
    private JLabel totalMissLbl = new JLabel("Total Miss: 0");
    private JLabel totalHitLbl = new JLabel("Total Hit: 0");

    public StatusPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 5));
        Font f = new Font("Arial", Font.BOLD, 14);
        for (JLabel lbl : new JLabel[]{missLbl, strikeLbl, totalMissLbl, totalHitLbl}) {
            lbl.setFont(f);
            add(lbl);
        }
    }

    public void updateCounters(int miss, int strike, int totalMiss, int totalHit) {
        missLbl.setText("Miss: " + miss + " / 5");
        strikeLbl.setText("Strikes: " + strike + " / 3");
        totalMissLbl.setText("Total Miss: " + totalMiss);
        totalHitLbl.setText("Total Hit: " + totalHit);
    }
}