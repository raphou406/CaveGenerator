package raphou406;

import javax.swing.SwingUtilities;

public class Simulation {
    Cave cave;
    Gestionnaire gestionnaireCave;
    
    
    public Simulation(int col, int row){
        SwingUtilities.invokeLater(() -> {
            cave = new Cave(1200, 1200, col, row);
            cave.setSimulation(this);
        });
        SwingUtilities.invokeLater(() -> gestionnaireCave = new Gestionnaire(this));

        
    }
    
    public void setGestionnaireCave(Gestionnaire gestionnaireCave) {
        this.gestionnaireCave = gestionnaireCave;
    }

    public void restartCave(double probaCell){
        restartCave(Cave.BASE_COLS, Cave.BASE_ROWS, probaCell);
    }
    
    public void restartCave(int col, int row){
        restartCave(col, row, Cave.BASE_CELL_DENSITY);
    }
    
    public void restartCave(int col, int row, double probaCell){
        cave.dispose();
        cave = new Cave(1200, 1200, col, row, probaCell);
        cave.setSimulation(this);
    }
}
