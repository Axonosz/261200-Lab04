//Nattapat Khumdee 680610747
//Nattapat Khumdee 680610747
public class HealthRecord {
    private int height;
    private static final int MIN_PERMITTED_HIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Initialized to opposite bounds so the first valid entry updates both trackers
    private static int tallestHeight = MIN_PERMITTED_HIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;         // count number of objects
    private static double averageHeight;    // track average height

    public HealthRecord(int height) {
        this.setHeight(height);
        counter++;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        // Validate height against permitted bounds; fall back to default if out of range
        if (height >= MIN_PERMITTED_HIGHT && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // Update tallest height if this record exceeds the current maximum
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        // Update shortest height if this record is below the current minimum
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update average height using the validated value (this.height)
        if (counter == 0) {
            averageHeight = this.height;
        } else {
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        }
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
}}
