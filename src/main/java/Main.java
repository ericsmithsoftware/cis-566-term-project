import gui.WebScraperControlFrame;
import gui.WebScraperRunnerFrame;
import javax.swing.JTextArea;

public class Main {

    public static void main(String[] args){
        //possible spot for decorators
        WebScraperRunnerFrame webScraperRunnerFrame = new WebScraperRunnerFrame();
        JTextArea resultsText = webScraperRunnerFrame.addComponentsToPane();

        WebScraperControlFrame webScreaperControlFrame = new WebScraperControlFrame(webScraperRunnerFrame.getFrame());
        webScreaperControlFrame.addComponentsToPane(resultsText);
    }
}