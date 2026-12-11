/*
Player

Created 10 December, 2026

README:
This is the object that handles playing back the sounds, as well as storing the files.

*/

import java.io.File;
import javax.sound.sampled.*;

public class Player {
    // Init
    //ArrayList<File> files;
    File[] farray;
    long delay;
    AudioInputStream ais;

    // Construction Methods
    public Player(){
        //files = new ArrayList<File>();
    }
    // With a pathname
    public Player( String pathname ){
        try{
            this.farray = new File( pathname ).listFiles();
        }
        catch ( Exception e ){ e.printStackTrace(); }
    } // </>

    // Important Ass Methods

    public void play( File f ){
        Clip clip;
        try{
            ais = AudioSystem.getAudioInputStream( f );
            clip = AudioSystem.getClip();
            clip.open( ais );
            clip.start();
        }
        catch ( UnsupportedAudioFileException e ) { e.printStackTrace(); }
        catch ( Exception e1 ) { e1.printStackTrace(); }
    }

    public void playRandom(){
        int i = (int) ( Math.random() * farray.length );
        play( farray[i].getAbsoluteFile() );
    }

} // </Player>
// </>