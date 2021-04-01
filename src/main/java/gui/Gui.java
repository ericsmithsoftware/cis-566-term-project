package gui;

import javax.swing.JFrame;

public class Gui implements Runnable {

    @Override
    public void run() {
        JFrame frame = new JFrame("WebContactExtractor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //possible spot for decorators
        GuiComponents.addComponentsToPane(frame.getContentPane());
        frame.pack();
        frame.setVisible(true);
    }

    public void display(){
        javax.swing.SwingUtilities.invokeLater( this);
    }
}