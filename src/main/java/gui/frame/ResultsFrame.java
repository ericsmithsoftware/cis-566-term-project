package gui.frame;

import javax.swing.*;
import java.awt.*;

import static javax.swing.SwingConstants.CENTER;

public class ResultsFrame extends GuiComponents {

    private ResultsFrame(){ }

    private static ResultsFrame instance;

    private static JFrame frame = new JFrame("WebContactExtractorResults");
    private static JTextArea resultsText;

    public static ResultsFrame getInstance(){
        if(null == instance){
            instance = new ResultsFrame();
            frame.setVisible(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            resultsText = new JTextArea(35,50);
        }
        return instance;
    }

    public void addComponentsToPane(){
        frame.setMinimumSize(new Dimension(650,700));
        Container pane = frame.getContentPane();
        pane.setLayout(new GridBagLayout());

        /*JProgressBar progressBar = new JProgressBar();
        progressBar.setMaximum(0);
        progressBar.setMaximum(100);
        progressBar.setVisible(true);
        addJComponentToPane(pane, progressBar, 0,0, null, null, null, GridBagConstraints.CENTER, new Insets(0,20,10,20));
        */

        JLabel resultsLabel = new JLabel("Results");
        resultsLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, resultsLabel, 0,1, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER, null);

        resultsText.setEditable(false);
        resultsText.setLineWrap(true);
        resultsText.setBackground(Color.LIGHT_GRAY);
        resultsText.setVisible(true);
        resultsText.setMinimumSize(new Dimension(200,400));
        JScrollPane scrollpane = new JScrollPane(resultsText);

        addJComponentToPane(pane, scrollpane, 0,2, 2, GridBagConstraints.HORIZONTAL, 35, null, new Insets(10,5,5,5));

        frame.pack();
        frame.setVisible(true);
    }

    public JFrame getFrame(){
        return frame;
    }

    public void setFrameVisibility(boolean visible){
        frame.setVisible(visible);
    }

    public JTextArea getResultsText() {
        return resultsText;
    }

}