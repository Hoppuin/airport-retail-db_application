package Model.shelf;

// shelf.status ENUM in the database ('Stocked', 'Low', 'Empty')
public enum ShelfStatus {

    STOCKED("Stocked"),
    LOW("Low"),
    EMPTY("Empty");

    public static final int LOW_THRESHOLD_PERCENT = 20;

    private final String label;

    ShelfStatus(String label) {
        this.label = label;
    }

    // The text stored in the database and shown in the table / combo boxes
    public String getLabel() {
        return label;
    }

    public static ShelfStatus fromLabel(String label) {
        for (ShelfStatus status : values()) {
            if (status.label.equals(label)) {
                return status;
            }
        }
        return null;
    }

    // Status is computed from the numbers so it can never disagree with quantity / capacity
    public static ShelfStatus compute(int quantityOnShelf, int capacity) {
        if (quantityOnShelf == 0) {
            return EMPTY;
        }
        if (quantityOnShelf * 100 < capacity * LOW_THRESHOLD_PERCENT) {
            return LOW;
        }
        return STOCKED;
    }

}