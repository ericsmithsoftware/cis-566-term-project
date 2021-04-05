package gui.frame;

import gui.action.ExtractAction;

import javax.swing.*;
import java.awt.*;

import static javax.swing.SwingConstants.RIGHT;

public class ProgressFrame extends GuiComponents {

    private static JFrame progressFrame = new JFrame("WebContactExtractor Progress");
    private static ProgressFrame instance;

    private ProgressFrame(){}

    public static ProgressFrame getInstance() {
        if(null == instance){
            instance = new ProgressFrame();
            progressFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        return instance;
    }

    public void addComponentsToPane(){
        Container pane = progressFrame.getContentPane();
        pane.setLayout(new GridBagLayout());

        JProgressBar progressBar = new JProgressBar();
        progressBar.setMaximum(0);
        progressBar.setMaximum(100);

        JButton extractBtn = new JButton("Extract");
        extractBtn.setHorizontalAlignment(RIGHT);


        //TODO add action listener to update the progressBar
       // progressBar.addActionListener(new ExtractAction(this));
        addJComponentToPane(pane, progressBar, 0,0, null, null, null, GridBagConstraints.CENTER, new Insets(0,20,10,20));

        progressFrame.pack();
        progressFrame.setVisible(true);
    }

    public void setFrameVisibility(boolean visible){
        progressFrame.setVisible(visible);
    }

}