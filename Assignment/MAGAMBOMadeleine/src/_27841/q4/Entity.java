package _27841.q4;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Entity {
    private final int id;
    private final Date createdDate;
    private final Date updatedDate;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be greater than 0");
        }
        this.id = id;
        this.createdDate = requireDate(createdDate, "createdDate");
        this.updatedDate = requireDate(updatedDate, "updatedDate");
    }

    protected Date requireDate(Date date, String fieldName) {
        if (date == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        return date;
    }

    protected String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }

    protected double requirePositive(double value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than 0");
        }
        return value;
    }

    protected double requireNonNegative(double value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " cannot be negative");
        }
        return value;
    }

    protected String requirePattern(String value, String fieldName, String regex, String message) {
        value = requireText(value, fieldName);
        if (!value.matches(regex)) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }

    protected String formatDate(Date date) {
        return DATE_FORMAT.format(date);
    }

    public int getId() {
        return id;
    }

    public Date getCreatedDate() {
        return new Date(createdDate.getTime());
    }

    public Date getUpdatedDate() {
        return new Date(updatedDate.getTime());
    }

    @Override
    public String toString() {
        return "Entity{" +
                "id=" + id +
                ", createdDate=" + formatDate(createdDate) +
                ", updatedDate=" + formatDate(updatedDate) +
                '}';
    }
}

