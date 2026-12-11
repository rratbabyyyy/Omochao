/*
TextBounce

Created 11 December, 2026

README:
Because of course this needs a DVD screensaver.
*/

import java.awt.Rectangle;
import javax.swing.JLabel;

public class TextBounce {
    // Init
    JLabel label; // The JLabel object.
    Rectangle bounds; // The bounds of the window itself. i.e., where the edges are that we bounce off of.

    int speed;
    int[] vel;

    // Construction
    public TextBounce( JLabel label, Rectangle bounds, int speed ){
        this.label = label;
        this.bounds = bounds.getBounds();
        
        this.speed = speed;
        vel = new int[]{ speed, -speed };
    }

    public JLabel update(){
        // There's not a lot of overhead to worry about, so making the speed framerate dependant shouldn't be too big of an issue.
        // GTA VI moment.
        int x = (int) label.getX(); int y = (int) label.getY();

        // Check collision
        // Horizontal:
        if ( ( x <= 0 ) || ( x + label.getWidth() >= bounds.getWidth() ) ){
            vel[0] *= -1;
        }
        // Vertical
        if ( ( y <= bounds.getY() ) || ( y + label.getHeight() >= ( bounds.getHeight() + bounds.getY() ) ) ){
            vel[1] *= -1;
        }
        // After everything, update the bounds with the new positions.
        label.setLocation( x + vel[0], y + vel[1] );
        return label;
    } // </update()>

} // </TextBounce>
// </>