package raphou406;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class Cave extends JFrame{
    private JPanel gridPanel;
    private ArrayList<ColorSquare> gridCell;
    public final int COL;
    public final int ROW;

    public Cave(int width, int height, int colCell, int rowCell){
        super("cave");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(width, height);
        
        ROW = rowCell;
        COL = colCell;

        gridCell = new ArrayList<>();
        init();
        initKeyMap();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void init(){
        gridPanel = new JPanel(new GridLayout(COL, ROW));
        Random rand = new Random();
        Dimension cellDimension = new Dimension(COL / WIDTH, ROW / HEIGHT);

        ColorSquare cell;
        for (int i = 0; i < COL; i++) {
            for (int j = 0; j < ROW; j++) {
                
                boolean isAlise = rand.nextBoolean();
                if (isAlise)
                    cell = new ColorSquare(Color.BLACK, cellDimension);
                else
                    cell = new ColorSquare(Color.WHITE, cellDimension);

                gridCell.add(cell);
                gridPanel.add(cell);
            }
        }

        setContentPane(gridPanel);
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
                    gridCell.get(i * COL + j).color = neighbord >= 4 ? Color.WHITE : Color.BLACK;
                else
                    gridCell.get(i * COL + j).color = neighbord >= 4 ? Color.BLACK : Color.WHITE;

            }
        }
    }

    private boolean isOnGrid(int x, int y){
        return  x < COL && x >= 0 &&  
                y < ROW && y >= 0;
    }
}
