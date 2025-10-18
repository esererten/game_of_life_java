package life;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    /**
     * This class exists to re-paint the grid as generations pass
     */
    private Life life;

    public GamePanel(Life life) {
        this.life = life;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // get grid size
        int size = life.getUniverse().length;

        // assume a fixed cell size
        int cellSize = 12;

        int gridWidth = size * cellSize;
        int gridHeight = size * cellSize;

        int xGap = (getWidth() - gridWidth) / 2;
        int yGap = (getHeight() - gridHeight) / 2;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int x = xGap + column * cellSize;
                int y = yGap + row * cellSize;
                // fill the inside
                if (life.getUniverse()[row][column].isAlive()) {
                    g.setColor(new Color(96, 243, 70, 255));
                    g.fillRect(x, y, cellSize, cellSize);
                } else {
                    g.setColor(new Color(250, 107, 107, 255));
                    g.fillRect(x, y, cellSize, cellSize);
                }
                // draw the border
                g.setColor(Color.BLACK);
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
    }
}
