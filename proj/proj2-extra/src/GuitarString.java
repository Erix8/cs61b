/** A vibrating guitar string, simulated with the Karplus-Strong algorithm.
 *  The string's state lives in a Deque61B<Double> — this is where your
 *  ArrayDeque61B from Project 2 gets to make some noise.
 *
 *  Adapted from the Fall 2022 version of this assignment.
 */
public class GuitarString {
    /** Constants. Do not change. */
    private static final int SR = 44100;      // Sampling Rate
    private static final double DECAY = .996; // energy decay factor

    /* Buffer for storing sound data. */
    Deque61B<Double> buffer;

    /** Creates a guitar string of the given frequency. */
    public GuitarString(double frequency) {
        buffer = new ArrayDeque61B<>();
        while (buffer.size() < Math.round(SR / frequency)) {
            buffer.addLast(0.0);
        }
    }

    /** Plucks the guitar string by replacing the buffer with white noise. */
    public void pluck() {
        int bufferSize = buffer.size();
        for (int i = 0; i < bufferSize; ++i) {
            buffer.removeFirst();
            double r = Math.random() - 0.5;
            buffer.addLast(r);
        }
    }

    /** Advances the simulation one time step by performing one iteration of
     *  the Karplus-Strong algorithm. */
    public void tic() {
        double oldFront = buffer.removeFirst();
        double newFront = buffer.getFirst();
        buffer.addLast((oldFront + newFront) * DECAY / 2);
    }

    /** Returns the sample at the front of the buffer. */
    public double sample() {
        return buffer.getFirst();
    }
}
