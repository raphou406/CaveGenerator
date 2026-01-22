package raphou406.textUtils;

import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.SwingUtilities;
import javax.swing.text.JTextComponent;

public class TextPromptFocus implements FocusListener{
    JTextComponent textComponent;
    String text;

    public TextPromptFocus(JTextComponent textComponent, String text){
        this.textComponent = textComponent;
        this.text = text;
        this.textComponent.setText(text);
        System.out.println(text);
    }

    @Override
    public void focusGained(FocusEvent e) {
        if (textComponent.getText().trim().equals(text)){
            textComponent.setText("");
            textComponent.setForeground(Color.BLACK);
        }
    }
    
    @Override
    public void focusLost(FocusEvent e) {
        if (textComponent.getText().trim().equals("")){
            SwingUtilities.invokeLater(() -> textComponent.setText(text));
            textComponent.setForeground(Color.GRAY);
        }
    }
    
}
