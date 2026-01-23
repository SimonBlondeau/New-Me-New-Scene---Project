import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // Create scene objects
    ThisYear thisYear = new ThisYear();

    //Create scene
        LastYear lastYear = new LastYear();

    // Call top level methods
    thisYear.drawScene();

    lastYear.drawScene();
 
    // Play scenes
    
    Theater.playScenes(lastYear, thisYear);
    
  }
}