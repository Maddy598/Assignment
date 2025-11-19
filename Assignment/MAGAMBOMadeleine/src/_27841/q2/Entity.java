package _27841.q2;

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

