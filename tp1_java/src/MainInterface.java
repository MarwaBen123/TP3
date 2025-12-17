import javax.swing.JFrame;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MainInterface extends JFrame {

    private Dungeon dungeon;
    private Hero hero;
    private GameRender gameRender;

    public MainInterface() {
        super("Mon interface graphique");

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        TileManager tileManager = new TileManager(32, 32);

        dungeon = new Dungeon("./levels/level1.txt", tileManager);
        hero = Hero.getInstance(50, 50, 24, 24);
        new javax.swing.Timer(60, e -> gameRender.repaint()).start();

        gameRender = new GameRender(dungeon, hero);
        this.add(gameRender);

        int w = (int) (dungeon.getWidth() * tileManager.getWidth());
        int h = (int) (dungeon.getHeight() * tileManager.getHeight());

        this.setSize(w + 16, h + 39); // petites marges Windows
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        this.setFocusable(true);
        this.requestFocusInWindow();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                int step = 10;

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        hero.moveIfPossible(-step, 0, dungeon);
                        break;
                    case KeyEvent.VK_RIGHT:
                        hero.moveIfPossible(step, 0, dungeon);
                        break;
                    case KeyEvent.VK_UP:
                        hero.moveIfPossible(0, -step, dungeon);
                        break;
                    case KeyEvent.VK_DOWN:
                        hero.moveIfPossible(0, step, dungeon);
                        break;
                }

                gameRender.repaint();
            }
        });
    }

    public static void main(String[] args) {
        new MainInterface();
    }
}