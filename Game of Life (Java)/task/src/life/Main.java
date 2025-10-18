package life;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Runnable initFrame = GameOfLife::new;
        SwingUtilities.invokeAndWait(initFrame);
    }
}
