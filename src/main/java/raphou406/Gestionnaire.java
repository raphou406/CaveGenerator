package raphou406;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;

import raphou406.actions.ActionQuitter;

public class Gestionnaire extends JFrame{
    private JButton restartButton;
    private JLabel pourcentage = new JLabel("5");
    private JSlider slider;
    private Simulation simulation;

    public Gestionnaire(Simulation simu){
        super();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        simulation = simu;

        init();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void init(){
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JPanel sliderPanel = new JPanel();

        slider = new JSlider(JSlider.HORIZONTAL, 0, 100, 50);
        slider.setMaximumSize(new Dimension(200, 50));
        slider.setMajorTickSpacing(10);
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
        restartButton.addActionListener(e -> simulation.restartCave(sigmoid(slider.getValue())));

        JButton quitter = new JButton(new ActionQuitter(this));

        center.add(sliderPanel);
        center.add(restartButton);
        center.add(quitter);

        add(center, BorderLayout.CENTER);
    }

    public static double sigmoid(double x) {
        double k = 0.025;
        return 0.4 + 0.2 / (1.0 + Math.exp(-k * (x - 50.0)));
    }



}