package gui.action;

import gui.frame.ControlFrame;
import output.ExcelPrinter;
import output.Printer;
import output.ScreenPrinter;
import scraper.ConcurrentSiteScraper;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExtractAction implements ActionListener {

    private ControlFrame controlFrame;

    public ExtractAction(ControlFrame controlFrame){
        this.controlFrame = controlFrame;

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        {
            controlFrame.setFrameVisibility(false);
            controlFrame.setVisible(false);

            int maxThreads = getUserInputIntOrDefault(5, "maxThreads", controlFrame.getNumThreads());
            int maxDepth = getUserInputIntOrDefault(3, "crawlDepth", controlFrame.getCrawlDepth());

            String[] urls = controlFrame.getUrlInput().split(",");
            urls = new String[]{
                "https://umdearborn.edu",
                /*"https://umdearborn.edu/admissions/undergraduate/contact-undergraduate-admissions",
                "https://www.dagwoodsdeli.biz",
                "https://www.reddotcoffeeco.com",
                "https://www.mugscoffeegrub.com",
                "https://bodhiyogafarmington.com",
                "https://www.mashgym.com"*/
            };
            ConcurrentSiteScraper siteScraper = new ConcurrentSiteScraper(maxThreads);
            siteScraper.init(urls, maxDepth);
            waitUntilFinishedAndOutputResults(siteScraper);
            System.exit(0);
        }
    }

    private void waitUntilFinishedAndOutputResults(ConcurrentSiteScraper siteScraper) {
        while(!siteScraper.getThreadPool().isQuiescent()){
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                siteScraper.getThreadPool().shutdown();
            }
        }
        printResults();
    }

    private void printResults() {
        Printer printer;
        if(controlFrame.isOutputToExcel()){
            printer = new ExcelPrinter();
        } else {
            printer = new ScreenPrinter();
        }
        printer.print();
    }

    private int getUserInputIntOrDefault(int defaultNum, String fieldName, String textFieldValue){
        if(!textFieldValue.isEmpty()){
            try{
                int numValue = Integer.parseInt(textFieldValue);
                System.out.println("Max " + fieldName + ": " + numValue);
                return numValue;
            } catch (NumberFormatException e){
                System.out.println("Invalid format input for " + fieldName + ", using default of " + defaultNum);
            }
        }
        return defaultNum;
    }
}