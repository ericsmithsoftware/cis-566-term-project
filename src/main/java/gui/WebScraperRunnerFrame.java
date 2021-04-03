package gui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import static javax.swing.SwingConstants.CENTER;

public class WebScraperRunnerFrame extends GuiComponents {

    private JFrame frame;

    public WebScraperRunnerFrame(){
        frame = new JFrame("WebContactExtractor");
        frame.setVisible(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public JFrame getFrame(){
        return this.frame;
    }

    public JTextArea addComponentsToPane(){
        Container pane = frame.getContentPane();
        pane.setLayout(new GridBagLayout());

        JLabel resultsLabel = new JLabel("Results");
        resultsLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, resultsLabel, 0,0, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER, null);

        JTextArea resultsText = new JTextArea(35,60);
        resultsText.setEditable(false);
        resultsText.setLineWrap(true);
        JScrollPane scrollpane = new JScrollPane(resultsText);
        resultsText.setBackground(Color.LIGHT_GRAY);

        addJComponentToPane(pane, scrollpane, 0,1, 2, GridBagConstraints.HORIZONTAL, 35, null, null);

        frame.pack();
        return resultsText;
    }
}