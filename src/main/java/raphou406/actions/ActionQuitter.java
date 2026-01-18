package raphou406.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JFrame;

public class ActionQuitter extends AbstractAction{
    private JFrame frame;

    public ActionQuitter(JFrame frame) {
        super("Quitter");
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        frame.dispose();
    }
}
