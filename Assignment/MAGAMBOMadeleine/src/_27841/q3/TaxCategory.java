package _27841.q3;

import java.util.Date;

public class TaxCategory extends TaxAuthority {
    private final String categoryName;
    private final double rate;
    private final String code;

    public TaxCategory(int id, Date createdDate, Date updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        this.categoryName = requireText(categoryName, "categoryName");
        this.rate = requirePositive(rate, "rate");
        this.code = requirePattern(code, "code",
                "[A-Za-z0-9]{3,}",
                "code must be alphanumeric with at least 3 characters");
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getRate() {
        return rate;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return super.toString() + ", TaxCategory{" +
                "categoryName='" + categoryName + '\'' +
                ", rate=" + rate +
                ", code='" + code + '\'' +
                '}';
    }
}

