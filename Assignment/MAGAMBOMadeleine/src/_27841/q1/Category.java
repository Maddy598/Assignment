package _27841.q1;

import java.util.Date;

public class Category extends Warehouse {
    private final String categoryName;
    private final String categoryCode;

    public Category(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        this.categoryName = requireText(categoryName, "categoryName");
        if (categoryCode == null || !categoryCode.matches("[A-Za-z0-9]{3,}")) {
            throw new IllegalArgumentException("categoryCode must be alphanumeric with at least 3 characters");
        }
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    @Override
    public String toString() {
        return super.toString() + ", Category{" +
                "categoryName='" + categoryName + '\'' +
                ", categoryCode='" + categoryCode + '\'' +
                '}';
    }
}

