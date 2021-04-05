package gui.frame;

import javax.swing.*;
import java.awt.*;

public class GuiComponents extends Frame {

    protected void addJComponentToPane(Container pane, JComponent component, int x, int y,
                                     Integer gridWidth, Integer fill, Integer ipady, Integer anchor, Insets insets){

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
        if(null != insets){
            gridBagConstraints.insets = insets;
        }
        gridBagConstraints.gridx = x;
        gridBagConstraints.gridy = y;
        pane.add(component, gridBagConstraints);
    }
}