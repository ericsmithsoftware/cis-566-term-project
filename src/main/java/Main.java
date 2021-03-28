public class Main {

    public static void main(String[] args){
        //Gui.buildGuiAndRun();
        javax.swing.SwingUtilities.invokeLater( new Runnable() {
            public void run() {
                Gui.createAndShowGUI();
            }
        });
    }
}