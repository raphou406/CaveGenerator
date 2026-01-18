package raphou406;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class Cave extends JFrame{
    private JPanel gridPanel;
    private ArrayList<ColorSquare> gridCell;
    private Simulation simulation;
    public final int COL;
    public final int ROW;
    private double probaCell;

    public Cave(int width, int height, int colCell, int rowCell){
        this(width, height, colCell, rowCell, 0.5);
    }

    public Cave(int width, int height, int colCell, int rowCell, double probaCell){
        super("cave");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(width, height);

        
        
        ROW = rowCell;
        COL = colCell;
        this.probaCell = probaCell;
        
        gridPanel = new JPanel(new GridLayout(COL, ROW));
        setContentPane(gridPanel);
        gridCell = new ArrayList<>();
        initGrid();
        initKeyMap();
        initMenu();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void setSimulation(Simulation simu) {
        simulation = simu;
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu configMenu = new JMenu("Config");

        JMenuItem configItem = new JMenuItem("configuration");
        configItem.setToolTipText("Panneau de configuration");
        configItem.addActionListener(ea -> {
            if (simulation == null){
                JOptionPane.showMessageDialog(this, "Impossible de lancer la fenetre de configuartion, simulation non initialisé.", "Config Simulation",JOptionPane.ERROR_MESSAGE);
            }else{
                simulation.setGestionnaireCave(new Gestionnaire(simulation));
            }
        });
        configItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_DOWN_MASK));

        JMenuItem restartItem = new JMenuItem("relancer");
        restartItem.setToolTipText("Relance la simulation avec les memes parametres");
        restartItem.addActionListener(ea -> initGrid());
        restartItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK));

        configMenu.add(configItem);
        configMenu.add(restartItem);

        menuBar.add(configMenu);

        setJMenuBar(menuBar);
    }

    public void initGrid(){
        Random rand = new Random();
        Dimension cellDimension = new Dimension(COL / WIDTH, ROW / HEIGHT);

        gridPanel.removeAll();
        gridCell.clear();

        ColorSquare cell;
        for (int i = 0; i < COL; i++) {
            for (int j = 0; j < ROW; j++) {
                
                boolean isAlise = rand.nextDouble() < probaCell;
                if (isAlise)
                    cell = new ColorSquare(Color.BLACK, cellDimension);
                else
                    cell = new ColorSquare(Color.WHITE, cellDimension);

                gridCell.add(cell);
                gridPanel.add(cell);
            }
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private void initKeyMap(){
        InputMap im = gridPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = gridPanel.getActionMap();

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "SPACE_ACTION");

        am.put("SPACE_ACTION", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                update();
                repaint();
            }
        });
    }

    private void update(){
        ArrayList<ColorSquare> newGridCell = new ArrayList<>(gridCell);
        for (int i = 0; i < COL; i++) {
            for (int j = 0; j < ROW; j++) {
                int neighbord = 0;
                Color currentCellColor = gridCell.get(i * COL + j).color;

                for (int ni = -1; ni <= 1; ni++) {
                    for (int nj = -1; nj <= 1; nj++) {
                        int neighborCellPosition = (i + ni) * COL + (j + nj); 
                        if (isOnGrid(i + ni, j + nj)){
                            neighbord += gridCell.get(neighborCellPosition).color == currentCellColor ? 1 : 0; 
                        }
                    }
                }
                neighbord--;

                if (gridCell.get(i * COL + j).color == Color.WHITE)
                    newGridCell.get(i * COL + j).color = neighbord >= 4 ? Color.WHITE : Color.BLACK;
                else
                    newGridCell.get(i * COL + j).color = neighbord >= 4 ? Color.BLACK : Color.WHITE;

            }
        }
        gridCell = newGridCell;
    }

    private boolean isOnGrid(int x, int y){
        return  x < COL && x >= 0 &&  
                y < ROW && y >= 0;
    }
}
