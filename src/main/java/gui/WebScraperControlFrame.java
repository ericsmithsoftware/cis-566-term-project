package gui;

import contact.Contact;
import contact.ContactListAggregator;
import output.ExcelPrinter;
import output.ScreenPrinter;
import scraper.WebScraper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.RIGHT;

public class WebScraperControlFrame extends GuiComponents {

    private JFrame controlFrame;
    private JFrame resultsFrame;

    private JTextField numThreads;
    private JTextField crawlDepth;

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
        addJComponentToPane(pane, urlLabel, 0,0, 2, GridBagConstraints.HORIZONTAL, null, GridBagConstraints.CENTER, null);

        JTextArea urlInput = new JTextArea(10,30);
        urlInput.setLineWrap(true);
        addJComponentToPane(pane, urlInput, 0,1, 2, GridBagConstraints.HORIZONTAL, 20, null, null);

        JLabel crawlDepthLabel = new JLabel("Crawl Depth (default 3):");
        addJComponentToPane(pane, crawlDepthLabel, 0,2, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(10,0,0,0));

        crawlDepth = new JTextField(5);
        addJComponentToPane(pane, crawlDepth, 1,2, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(10,0,0,0));

        JLabel threadsLabel = new JLabel("Execution Threads:");
        addJComponentToPane(pane, threadsLabel, 0,3, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(5,0,0,0));

        numThreads = new JTextField(5);
        addJComponentToPane(pane, numThreads, 1,3, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(5,0,0,0));

        JLabel outputLabel = new JLabel("Output to Excel?");
        addJComponentToPane(pane, outputLabel, 0,4, null, null, null, GridBagConstraints.BASELINE_TRAILING, new Insets(5,0,0,0));

        JCheckBox outputOption = new JCheckBox();
        outputOption.setSelected(false);
        addJComponentToPane(pane, outputOption, 1,4, null, null, null, GridBagConstraints.BASELINE_LEADING, new Insets(5,0,0,0));

        JButton extractBtn = new JButton("Extract");
        extractBtn.setHorizontalAlignment(RIGHT);

        String[] urls = urlInput.getText().split(",");
        urls = new String[]{
                /*"https://umdearborn.edu/admissions/undergraduate/contact-undergraduate-admissions",
                "https://www.dagwoodsdeli.biz",*/
                "https://www.reddotcoffeeco.com"/*,
                "https://www.mugscoffeegrub.com",
                "https://bodhiyogafarmington.com",
                "https://www.mashgym.com"*/
        };

        ActionListener extract = runConversionOnClick(urls, outputOption, resultsText);
        extractBtn.addActionListener(extract);
        addJComponentToPane(pane, extractBtn, 0,5, null, null, 5, GridBagConstraints.CENTER, new Insets(10,0,0,0));

        JButton resetBtn = new JButton("Reset");
        ActionListener reset = e -> resultsText.setText("");
        resetBtn.addActionListener(reset);
        addJComponentToPane(pane, resetBtn, 1,5, null, null, 5, GridBagConstraints.BASELINE_LEADING, new Insets(10,0,0,0));

        controlFrame.pack();
        controlFrame.setVisible(true);
    }

    private int getUserInputCrawlDepth() {
        String crawlDepthStr = crawlDepth.getText();
        if(!crawlDepthStr.isEmpty()){
            try{
                return Integer.parseInt(crawlDepthStr);
            } catch (NumberFormatException e){
                System.out.println("Invalid format input for crawlDepth, using default of 3");
            }
        }
        return 3;
    }

    private int getUserInputNumThreads() {
        String threadsStr = numThreads.getText();
        if(!threadsStr.isEmpty()){
            try{
                return Integer.parseInt(threadsStr);
            } catch (NumberFormatException e){
                System.out.println("Invalid format input for maxThreads, using default of 5");
            }
        }
        return 5;
    }

    private ActionListener runConversionOnClick(String[] urls, JCheckBox outputToExcel, JTextArea resultTextArea) {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controlFrame.setVisible(false);
                resultsFrame.setVisible(true);
                resultTextArea.setText("");

                //TODO threadpool
                int threads = getUserInputNumThreads();
                int maxDepth = getUserInputCrawlDepth();

                List<WebScraper> scrapersThreads = new ArrayList<>();

                for(int i = 0; i < urls.length; i++){
                    scrapersThreads.add(new WebScraper(urls[i], maxDepth, i+1));
                }
                for(WebScraper scraperThread : scrapersThreads){
                    try{
                        scraperThread.getThread().join();
                    } catch (InterruptedException ex) {
                        System.out.println(ex.getMessage());
                    }
                }

                List<Contact> result = ContactListAggregator.getInstance().getContactList();
                //List<Contact> result = WebScraper.scrape(Arrays.asList(urls));
                resultTextArea.setText(ScreenPrinter.outputContacts(result));
                if(outputToExcel.isSelected()){
                    ExcelPrinter.getInstance().outputContacts(result, "outputOld.csv");
                }
            }
        };
    }

}