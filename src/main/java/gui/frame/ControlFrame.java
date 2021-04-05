package gui.frame;

import gui.action.ExtractAction;

import javax.swing.*;
import java.awt.*;

import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.RIGHT;

public class ControlFrame extends GuiComponents {

    private static JFrame controlFrame = new JFrame("WebContactExtractor");
    private JTextField numThreads;
    private JTextField crawlDepth;
    private JTextArea urlInput;
    private JCheckBox outputToExcel;

    private static ControlFrame instance;

    private ControlFrame(){}

    public static ControlFrame getInstance(){
        if(null == instance){
            instance = new ControlFrame();
            controlFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
        return instance;
    }

    public void addComponentsToPane(){
        Container pane = controlFrame.getContentPane();
        pane.setLayout(new GridBagLayout());

        JLabel urlLabel = new JLabel("Input Urls (comma separated)");
        urlLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, urlLabel, 0,0, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER, null);

        urlInput = new JTextArea(10,30);
        urlInput.setLineWrap(true);
        addJComponentToPane(pane, urlInput, 0,1, 2, GridBagConstraints.HORIZONTAL, 20, null, null);

        JLabel crawlDepthLabel = new JLabel("Crawl Depth (default 3):");
        addJComponentToPane(pane, crawlDepthLabel, 0,2, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(10,0,0,0));

        crawlDepth = new JTextField(5);
        addJComponentToPane(pane, crawlDepth, 1,2, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(10,0,0,0));

        JLabel threadsLabel = new JLabel("Execution Threads (default 5):");
        addJComponentToPane(pane, threadsLabel, 0,3, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(10,0,0,0));

        numThreads = new JTextField(5);
        addJComponentToPane(pane, numThreads, 1,3, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(10,0,0,0));

        JLabel outputLabel = new JLabel("Output to Excel?");
        addJComponentToPane(pane, outputLabel, 0,4, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(10,0,0,0));

        outputToExcel = new JCheckBox();
        outputToExcel.setSelected(false);
        addJComponentToPane(pane, outputToExcel, 1,4, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(5,0,0,0));

        JButton extractBtn = new JButton("Extract");
        extractBtn.setHorizontalAlignment(RIGHT);

        extractBtn.addActionListener(new ExtractAction(this));
        addJComponentToPane(pane, extractBtn, 0,5, null, null, 5, GridBagConstraints.CENTER, new Insets(10,130,10,0));

        controlFrame.pack();
        controlFrame.setVisible(true);
    }

    public void setFrameVisibility(boolean visible){
        controlFrame.setVisible(visible);
    }

    public boolean isOutputToExcel(){
        return outputToExcel.isSelected();
    }

    public String getNumThreads(){
        return numThreads.getText();
    }

    public String getCrawlDepth(){
        return crawlDepth.getText();
    }

    public String getUrlInput(){
        return urlInput.getText();
    }

}