/*
Timer

Created 11 December, 2026
*/

public class Timer {
    // Init
    long start;
    long elapsed;
    String timeOut;

    // Construction
    public Timer(){
        this.start = System.nanoTime();
        this.timeOut = "0:00";
    }

    // Access Methods
    public long elapsed(){ return ( System.nanoTime() - start ); }
    public long start()  { return start; }
    //
    public long delay( long max, long min ) { // Returns the delay (milliseconds) until playing the next sound.
        max -= min;

        long delay = (long) ( ( Math.random() * max ) + min ) * 1000000000 ;
        return delay;
    } // </get_delay()>

    String get_timeOut() {
        long elpsd = elapsed() / 1000000000;

        long seconds = ( elpsd % 60l );
        long minutes = ( elpsd / 60l );

        // Do we have to count hours?
        if ( elpsd >= 3600 ){
            long hours = ( minutes / 60l );
            return ( String.format( "%s:%s:%s%s", hours, minutes, seconds/10, seconds % 10 ) );
        }
        return ( String.format( "%s:%s%s", minutes, seconds/10, seconds % 10 ) );
    } // </get_timeOut()>
    
} // </B_MainWindow>
// </>