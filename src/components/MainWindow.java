package components;

import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MainWindow extends JFrame {
  // Init
  public JLabel omochao;
  public JLabel coolLabel;
  public JLabel title;
  public JLabel time;
  public JLabel score;

  // Construction
  public MainWindow() throws Exception {
    int x = 600; int y = 600;

    setTitle("omochao.jar");
    setSize(x, y);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(null);
    setForeground( new Color(255, 255, 255) );
    setBackground( getForeground() );

    setIconImage( ImageIO.read( new File( "resources/images/omochao.png" ) ) );

    //Image icon = ImageIO.read( new File( "resources/images/omochao.png0001.png" ) );
    //setIconImage( icon );

    title = new JLabel( "Welcome to Omochao!", SwingConstants.CENTER );
    title.setBounds(0, 10, x, 40);
    title.setFont( new Font("PT Sans Caption", 1, 36) );
    this.add(title);

    time = new JLabel( "If you're seeing this, something went wrong.", SwingConstants.LEFT );
    time.setBounds(20, 60, 560, 30);
    time.setFont( new Font("PT Sans Caption", 1, 20 ) );
    this.add(time);

    score = new JLabel("Score: 1000", SwingConstants.RIGHT);
    score.setBounds( time.getBounds() );
    score.setFont( time.getFont() );
    this.add(score);

    // coolLabel
    coolLabel = new JLabel( "omochao", SwingConstants.CENTER );
    coolLabel.setBounds(60, 100, 85, 30);
    coolLabel.setFont( new Font("Comic Sans MS", 1, 20) );
    coolLabel.setForeground( new Color(0, 128, 128) );
    this.add(coolLabel);

    // Omochao
    omochao = new JLabel( new ImageIcon("resources/images/omochao_480.gif") );
    omochao.setBounds(60, 60, 480, 480);
    this.add(omochao);

    this.setResizable(false);

    setLocationRelativeTo(null);

  }

} // </MainWindow>
// </>