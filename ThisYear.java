import org.code.theater.*;
import org.code.media.*;
import java.util.Arrays; // needed for copyOfRange

public class ThisYear extends Scene {

  // Variables
  private String[] pictures;
  private String[] captions = {
    "Good Grades", 
    "Get license",
    "Get Stronger",
    "Hang out with Family",
    "Get Faster"

  };
  public static final int SAMPLE_RATE = 44100; // for audioClip
  
  // Constructors
  public ThisYear() {
    pictures = FileReader.toStringArray("pictures2.txt");
  }

  public ThisYear(String[] pictures) {
    this.pictures = pictures;
  }

  /**
   * Top level drawScene method
   */
  public void drawScene() {
    // 12 seconds of background track
    playBackgroundTrack(12);
    // Title Screen
    drawTitleScreen();
    // pause here before Images
    pause(2.0);
    // Images With Captions (pause in method)
    drawImagesWithCaptions();
    // End Screen
    drawEndScreen();
  }
// creates title screen
  public void drawTitleScreen() {
    setTitleScreenStyle();
    clear("white");
    drawText("Goals", 100, 175);
    drawText("for", 140, 225);
    drawText("My 2026", 100, 275);
  }
// creates all images with captions at the bottom
  public void drawImagesWithCaptions() {
    setCaptionStyle();
    for (int index = 0; index < pictures.length; index++) {
      drawImage(pictures[index], 0, 0, 400, 400, 0.0);
      drawText(captions[index], 50, 350);
      pause(2.0);
    }
  }
//creates endscreen
  public void drawEndScreen() {
    setEndScreenStyle();
    clear("black");
    drawText("The End", 100, 175);
  }
// colors for captions on title screen
  public void setTitleScreenStyle() {
    setTextHeight(50);
    setTextColor("green");
    setTextStyle(Font.SANS, FontStyle.ITALIC);
  }
  //colors for captions
  public void setCaptionStyle() {
    setTextHeight(30);
    setTextColor("blue");
    setTextStyle(Font.SERIF, FontStyle.BOLD);
  }
// end screen captions
  public void setEndScreenStyle() {
    setTextHeight(60);
    setTextColor("white");
    setTextStyle(Font.MONO, FontStyle.BOLD_ITALIC);
  }
// plays music in the background
  public void playBackgroundTrack(int numSeconds) {
    double[] audio = SoundLoader.read("FNbackround.wav");
    double[] clip = createClip(audio, 0, numSeconds);
    playSound(clip);
  }

  /**
   * Creates an audio clip from a given start time to an end time
   */
  public static double[] createClip(double[] sound, int start, int end) {
    int startIndex = start * SAMPLE_RATE;
    int endIndex = end * SAMPLE_RATE;

    // Make sure endIndex does not exceed the array length
    if (startIndex >= sound.length) {
        return new double[0]; // empty array if start is beyond sound
    }
    if (endIndex > sound.length) {
        endIndex = sound.length;
    }

    // Use Arrays.copyOfRange for safer, cleaner code
    return Arrays.copyOfRange(sound, startIndex, endIndex);
  }
}
