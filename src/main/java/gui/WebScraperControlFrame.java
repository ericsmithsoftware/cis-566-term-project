package gui;

import contact.Contact;
import output.ScreenPrinter;
import scraper.WebScraper;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;

import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.RIGHT;

public class WebScraperControlFrame extends GuiComponents {

    private JFrame controlFrame;
    private JFrame resultsFrame;

    public WebScraperControlFrame(JFrame resultsFrame){
        controlFrame = new JFrame("WebContactExtractor");
        controlFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.resultsFrame = resultsFrame;
    }

    public void addComponentsToPane(JTextArea resultsText){
        Container pane = controlFrame.getContentPane();
        pane.setLayout(new GridBagLayout());

        JLabel urlLabel = new JLabel("Input Urls (comma separated)");
        urlLabel.setHorizontalAlignment(CENTER);
        addJComponentToPane(pane, urlLabel, 0,0, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER);

        JTextArea urlInput = new JTextArea(10,30);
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

        JButton extractBtn = new JButton("Extract");
        extractBtn.setHorizontalAlignment(RIGHT);
        ActionListener extract = runConversionOnClick(urlInput, resultsText);
        extractBtn.addActionListener(extract);
        addJComponentToPane(pane, extractBtn, 0,6, null, null, null, GridBagConstraints.CENTER);

        JButton resetBtn = new JButton("Reset");
        ActionListener reset = e -> resultsText.setText("");
        resetBtn.addActionListener(reset);
        addJComponentToPane(pane, resetBtn, 1,6, null, null, null, GridBagConstraints.BASELINE_LEADING);

        controlFrame.pack();
        controlFrame.setVisible(true);
    }

    private ActionListener runConversionOnClick(JTextArea urlTextArea, JTextArea resultTextArea) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlFrame.setVisible(false);
                resultsFrame.setVisible(true);

                resultTextArea.setText("");
                String[] urls = urlTextArea.getText().split(",");

                urls = new String[]{
                    "https://umdearborn.edu/admissions/undergraduate/contact-undergraduate-admissions",
                    "https://www.dagwoodsdeli.biz/index.php",
                    "https://www.reddotcoffeeco.com/",
                    "https://www.mugscoffeegrub.com/",
                    "https://bodhiyogafarmington.com/",
                    "https://www.mashgym.com/"
                };
                List<Contact> result = WebScraper.scrape(Arrays.asList(urls));
                //TODO if excel, output to excel
                resultTextArea.setText(ScreenPrinter.outputContacts(result));
            }
        };
    }
}