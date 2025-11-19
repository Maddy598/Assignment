package _27841.q3;

import java.util.Date;

public class Taxpayer extends TaxCategory {
    private final String tin;
    private final String taxpayerName;
    private final String address;

    public Taxpayer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code);
        this.tin = requirePattern(tin, "tin", "\\d{9}", "TIN must be 9 digits");
        this.taxpayerName = requireText(taxpayerName, "taxpayerName");
        this.address = requireText(address, "address");
    }

    public String getTin() {
        return tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() + ", Taxpayer{" +
                "tin='" + tin + '\'' +
                ", taxpayerName='" + taxpayerName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

