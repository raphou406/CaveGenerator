package raphou406;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.text.PlainDocument;

import raphou406.actions.ActionQuitter;
import raphou406.textUtils.NumberFilter;

public class Gestionnaire extends JFrame{
    private JButton restartButton;
    private JLabel pourcentage = new JLabel("5");
    private JSlider slider;
    private Simulation simulation;
    private JTextField colsField;
    private JTextField rowsField;

    public Gestionnaire(Simulation simu){
        super("Configuration");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        simulation = simu;

        init();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initMenuBar(){
        //TODO menu help
    }

    private void init(){
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JPanel sliderPanel = new JPanel();

        slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);
        slider.setMaximumSize(new Dimension(200, 50));
        slider.setMajorTickSpacing(25);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(false);
        slider.setPaintLabels(true);
        slider.addChangeListener(ea -> pourcentage.setText(slider.getValue()+""));
        slider.addChangeListener(ea -> pack());

        sliderPanel.add(pourcentage);        
        sliderPanel.add(slider);

        restartButton = new JButton("restart");
        restartButton.addActionListener(e -> System.out.println("On relance !"));
        restartButton.addActionListener(e -> System.out.println("La proba est de :" + sigmoid(slider.getValue())));
        restartButton.addActionListener(e -> simulation.restartCave(Integer.parseInt(colsField.getText()), Integer.parseInt(rowsField.getText()), sigmoid(slider.getValue())));
        getRootPane().setDefaultButton(restartButton);

        JButton quitter = new JButton(new ActionQuitter(this));

        JPanel gridSizePanel = new JPanel();
        colsField = new JTextField(3);
        colsField.setToolTipText("Nombre de colonnes de la grille");
        
        PlainDocument doc = (PlainDocument) colsField.getDocument();
        doc.setDocumentFilter(new NumberFilter());
        colsField.setText(String.valueOf(Cave.BASE_COLS));

        rowsField = new JTextField(3);
        rowsField.setToolTipText("Nombre de lignes de la grille");
        
        doc = (PlainDocument) rowsField.getDocument();
        doc.setDocumentFilter(new NumberFilter());
        rowsField.setText(String.valueOf(Cave.BASE_ROWS));

        gridSizePanel.add(new JLabel("collones"));
        gridSizePanel.add(colsField);
        gridSizePanel.add(new JLabel("lignes"));
        gridSizePanel.add(rowsField);

        center.add(sliderPanel);
        center.add(gridSizePanel);
        center.add(restartButton);
        center.add(quitter);

        add(center, BorderLayout.CENTER);
    }

    public static double sigmoid(double x) {
        double k = 0.025;
        return 0.4 + 0.2 / (1.0 + Math.exp(-k * (x - 50.0)));
    }
}