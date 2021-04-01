package gui;

import scraper.WebScraper;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.RIGHT;

public class GuiComponents extends JFrame {

    public static void addComponentsToPane(Container pane){
        pane.setLayout(new GridBagLayout());
        GridBagConstraints gridBagConstraints = new GridBagConstraints();

        JLabel urlLabel = new JLabel("Input Urls (comma separated)");
        urlLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, urlLabel, 0,0, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER);

        JTextArea urlInput = new JTextArea(4,30);
        urlInput.setLineWrap(true);
        addJComponentToPane(pane, urlInput, 0,1, 2, GridBagConstraints.HORIZONTAL, 20, null);

        JLabel crawlDepthLabel = new JLabel("Crawl Depth");
        addJComponentToPane(pane, crawlDepthLabel, 0,2, null, null, null, GridBagConstraints.BASELINE_TRAILING);

        JTextField crawlDepth = new JTextField(5);
        addJComponentToPane(pane, crawlDepth, 1,2, null, null, null, GridBagConstraints.BASELINE_LEADING);

        JLabel threadsLabel = new JLabel("Execution Threads");
        addJComponentToPane(pane, threadsLabel, 0,3, null, null, null, GridBagConstraints.BASELINE_TRAILING);

        JTextField numThreads = new JTextField(5);
        addJComponentToPane(pane, numThreads, 1,3, null, null, null, GridBagConstraints.BASELINE_LEADING);

        JLabel resultsLabel = new JLabel("Results");
        resultsLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, resultsLabel, 0,4, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER);

        JTextArea resultsText = new JTextArea(12,40);
        resultsText.setEditable(false);
        resultsText.setLineWrap(true);
        JScrollPane scrollpane = new JScrollPane(resultsText);
        resultsText.setBackground(Color.LIGHT_GRAY);
        addJComponentToPane(pane, scrollpane, 0,5, 2, GridBagConstraints.HORIZONTAL, 35, null);

        JButton extractBtn = new JButton("Extract");
        extractBtn.setHorizontalAlignment(RIGHT);
        ActionListener extract = runConversionOnClick(urlInput, resultsText);
        extractBtn.addActionListener(extract);
        addJComponentToPane(pane, extractBtn, 0,6, null, null, null, GridBagConstraints.CENTER);

        JButton resetBtn = new JButton("Reset");
        ActionListener reset = e -> resultsText.setText("");
        resetBtn.addActionListener(reset);
        addJComponentToPane(pane, resetBtn, 1,6, null, null, null, GridBagConstraints.BASELINE_LEADING);

    }

    private static ActionListener runConversionOnClick(JTextArea urlTextArea, JTextArea resultTextArea) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultTextArea.setText("");
                String[] urls = urlTextArea.getText().split(",");
                String result = WebScraper.scrape(Arrays.asList(urls));
                resultTextArea.setText(result);
            }
        };
    }

    private static void addJComponentToPane(Container pane, JComponent component, int x, int y,
                                            Integer gridWidth, Integer fill, Integer ipady, Integer anchor){

        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        if(null != gridWidth){
            gridBagConstraints.gridwidth = gridWidth;
        }
        if(null != fill){
            gridBagConstraints.fill = fill;
        }
        if(null != ipady){
            gridBagConstraints.ipady = ipady;
        }
        if(null != anchor){
            gridBagConstraints.anchor=anchor;
        }
        gridBagConstraints.gridx = x;
        gridBagConstraints.gridy = y;
        pane.add(component, gridBagConstraints);
    }
}