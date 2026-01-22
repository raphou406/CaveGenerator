package raphou406.textUtils;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.DocumentFilter;

public class NumberFilter extends DocumentFilter {
    private final int MAX_VALUE;
    private final int MIN_VALUE;

    public NumberFilter(){
        super();
        MAX_VALUE = 500;
        MIN_VALUE = 0;
    }
    
    public NumberFilter(int maxValue){
        super();
        MAX_VALUE = maxValue;
        MIN_VALUE = 0;
    }

    public NumberFilter(int minValue, int maxValue){
        super();
        MAX_VALUE = maxValue;
        MIN_VALUE = minValue;
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
            throws BadLocationException {
        Document doc = fb.getDocument();
        StringBuilder sb = new StringBuilder();

        sb.append(doc.getText(0, doc.getLength()));
        sb.replace(offset, offset + length, text);

        if (testInt(sb.toString())){
            super.replace(fb, offset, length, text, attrs);
        }
    }


    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
            throws BadLocationException {
        Document doc = fb.getDocument();
        StringBuilder sb = new StringBuilder();

        sb.append(doc.getText(0, doc.getLength()));
        sb.insert(offset, string);

        if (testInt(sb.toString())){
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
        Document doc = fb.getDocument();
        StringBuilder sb = new StringBuilder();

        sb.append(doc.getText(0, doc.getLength()));
        sb.delete(offset, offset + length);

        if (testInt(sb.toString())){
            super.remove(fb, offset, length);
        }
    }
    
    private boolean testInt(String text){
        try {
            int value = Integer.parseInt(text);
            return value >= MIN_VALUE && MAX_VALUE >= value;
        } catch (Exception e) {
            return text.isEmpty();
        }
    }
}

