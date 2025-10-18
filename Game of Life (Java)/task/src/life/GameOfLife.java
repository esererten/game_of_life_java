package life;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class GameOfLife extends JFrame {
    /**
     * uses the model-delegate version of the Model-View Controller design pattern
     * this class combines the view and controller
     */

    private Life life; // the model component
    private Life initialLife; // field to store the initial state to return to, if reset button is pressed

    // variables to show in the view
    private int generation = 0;
    private int numberOfAliveCells;

    // swing timer to pause/resume the repaint
    private Timer timer;
    private boolean isPaused = false;

    /**
     * The view consists of a top JPanel and a bottom JPanel
     * the top JPanel shows information about the current generation
     * the bottom JPanel is the actual grid
     */
    private JPanel labelPanel;

    private JLabel generationLabel;
    private JLabel aliveLabel;
    private JToggleButton playToggleButton;
    private JButton resetButton;

    private GamePanel gridPanel;

    public GameOfLife() {
        // model settings
        life = new Life(30);
        numberOfAliveCells = life.getNumberOfAliveCells();

        // keep a record of the initial version of the grid - to be used in the reset operation later
        initialLife = life.copyLife();

        // JFrame settings
        setTitle("Game of Life");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(425, 450);
        setLayout(new BorderLayout());

        // generationLabel
        generationLabel = new JLabel();
        generationLabel.setName("GenerationLabel");
        generationLabel.setText("\u25ce Generation: " + generation);

        // aliveLabel
        aliveLabel = new JLabel();
        aliveLabel.setName("AliveLabel");
        aliveLabel.setText("\u2764 Alive: " + numberOfAliveCells);

        // playToggleButton
        playToggleButton = new JToggleButton();
        playToggleButton.doClick(); // initially the button will be pressed and therefore selected
        playToggleButton.setName("PlayToggleButton");
        playToggleButton.setText("\u23f8");
        playToggleButton.setFont(new Font("Times", Font.PLAIN, 14));


        // actionListener object for the playToggleButton
        ActionListener actionListener = actionEvent -> {
            AbstractButton abstractButton = (AbstractButton) actionEvent.getSource();

            // selected means continue, unselected means pause
            isPaused = !abstractButton.getModel().isSelected();
            if (isPaused) {
                // change the symbol of the button to "play"
                playToggleButton.setText("\u23F5");
            } else {
                // change the symbol of the button to "pause"
                playToggleButton.setText("\u23F8");
            }
        };
        playToggleButton.addActionListener(actionListener);

        // resetButton
        resetButton = new JButton();
        resetButton.setName("ResetButton");
        resetButton.setText("\u21bb");
        resetButton.setFont(new Font("Times", Font.PLAIN, 14));
        resetButton.setToolTipText("Start over");
        resetButton.addActionListener(e -> {
            /*
             IMPORTANT: note that we do not actually initialize a new Life object here, rather, we only reset its values.
             The repaint method fails if a new object is initialized because it still points to the old object.
             */
            life.resetValues(initialLife);
            generation = 0;
            generationLabel.setText("\u25ce Generation: " + generation);
            aliveLabel.setText("\u2764 Alive: " + life.getNumberOfAliveCells());
            this.repaint();
        });

        // labelPanel
        labelPanel = new JPanel();
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.X_AXIS));
        labelPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        labelPanel.add(generationLabel);
        labelPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        labelPanel.add(aliveLabel);
        labelPanel.add(Box.createHorizontalGlue());
        labelPanel.add(playToggleButton);
        labelPanel.add(Box.createRigidArea(new Dimension(5, 0)));
        labelPanel.add(resetButton);

        labelPanel.setBackground(Color.YELLOW);

        add(labelPanel, BorderLayout.NORTH);

        // gridPanel
        gridPanel = new GamePanel(life);
        gridPanel.setBackground(Color.ORANGE);

        add(gridPanel, BorderLayout.CENTER);

        timer = new Timer(50, e -> {
            if (!isPaused) {
                life = Life.getMPlusFirstGeneration(life, 1);
                generation++;
                generationLabel.setText("\u25ce Generation: " + generation);
                aliveLabel.setText("\u2764 Alive: " + life.getNumberOfAliveCells());
                this.repaint();
            }
        });
        timer.start();

        setVisible(true);
    }
}