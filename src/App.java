/*
App

Created 10 December, 2026

*/
import components.MainWindow;
import java.awt.Rectangle;

public class App {
    public static void main(String[] args) throws Exception {

        MainWindow frame = new MainWindow();
        frame.setVisible(true);

        Player p = new Player( "resources/sounds/Omochao" );
        Timer t = new Timer();

        /*
         *
         */

        int max = 10; int min = 1;
        int score = 0;

        TextBounce tb = new TextBounce( frame.coolLabel, new Rectangle( 0, 90, 600, 480 ), 3 );

        long tick = 1000/60; // Millisecond delay between ticks
        long elapsed;
        long delay = t.delay(max, min);
        //long dt = 60;

        // Main Loop
        try{
            while (true){
                // Check delay
                elapsed = t.elapsed();

                if ( elapsed > delay ){
                    p.playRandom();
                    score += 1;
                    delay = elapsed + t.delay(max, min);
                }

                // Update
                frame.time.setText( String.format("Time: %s", t.get_timeOut() ) );
                frame.score.setText( String.format("Score: %s", score ) );
                frame.coolLabel = tb.update();

                // Sleep and reset
                Thread.sleep( tick );
                //dt = System.nanoTime() - elapsed;
            } // </Main Loop>
        } catch ( Exception e ){
            e.printStackTrace();
            frame.dispose();
        }

    } // </main()>
} // </App>
// </>
