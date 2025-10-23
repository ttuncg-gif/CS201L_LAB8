import java.io.PrintWriter;

class StringInstrument extends Instrument {
    private int numStrings;
    private int numFrets;
    private boolean isBowed;

    // Overloaded constructor
    public StringInstrument(String type, String name, String manufacturer,
            int year, int cost, int strings, int frets, boolean bowed) {
        super(type, name, manufacturer, year, cost);
        this.numStrings = strings;
        this.numFrets = frets;
        this.isBowed = bowed;
    }

    // Getters
    public int getNumStrings() {
        return numStrings;
    }

    public int getNumFrets() {
        return numFrets;
    }

    public boolean getIsBowed() {
        return isBowed;
    }

    // Setters
    public void setNumStrings(int strings) {
        this.numStrings = strings;
    }

    public void setNumFrets(int frets) {
        this.numFrets = frets;
    }

    public void setIsBowed(boolean bowed) {
        this.isBowed = bowed;
    }

    // Print instrument details
    @Override
    public void printInstrument(PrintWriter writer) {
        String info = String.format("%d strings, %d frets, bowed: %b", numStrings, numFrets, isBowed);
        writer.write(String.format("%-20s%-20s%-20s%10d%10d%15s",
                instrumentType, instrumentName, instrumentManufacturer, yearBuilt, cost, info));
    }
}
