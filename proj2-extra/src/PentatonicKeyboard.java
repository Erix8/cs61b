import edu.princeton.cs.algs4.StdAudio;
import edu.princeton.cs.algs4.StdDraw;

/** A five-key pentatonic keyboard played with the computer keyboard.
 *  No graphics required — the StdDraw window just needs to exist (and have
 *  focus!) so it can receive your key presses. */
public class PentatonicKeyboard {
    // The C major pentatonic scale: C4, D4, E4, G4, A4.
    // Suggested keys: a s d f g.
    public GuitarString[] guitarStrings;
    private static final double[] FREQUENCIES = {261.63, 293.66, 329.63, 392.00, 440.00};
    private static final int SIZE = 5;
    private static final String KEYS = "asdfg";

    public PentatonicKeyboard() {
        guitarStrings = new GuitarString[SIZE];
        for (int i = 0; i < SIZE; ++i) {
            guitarStrings[i] = new GuitarString(FREQUENCIES[i]);
        }
    }

    public void pluckString(char key) {
        int index = KEYS.indexOf(key);
        if (index != -1) {
            guitarStrings[index].pluck();
        }
    }

    public double currentSum() {
        double sum = 0.0;
        for (GuitarString s: guitarStrings) {
            sum += s.sample();
        }
        return sum;
    }

    public void ticStrings() {
        for (GuitarString s: guitarStrings) {
            s.tic();
        }
    }

    static void main() {
        // StdDraw needs a window to capture keystrokes. This is enough:
        StdDraw.setCanvasSize(400, 100);
        StdDraw.text(0.5, 0.5, "click here, then play: a s d f g");
        PentatonicKeyboard keyboard = new PentatonicKeyboard();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                keyboard.pluckString(key);
            }
            StdAudio.play(keyboard.currentSum());
            keyboard.ticStrings();
        }
    }
}
