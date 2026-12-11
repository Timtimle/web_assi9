package vn.edu.hcmute.week14.vd3.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductForm {
    @NotBlank
    private String name;
    private String description;
    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    public String getName() {
        return name;
    }

    public void setName(String v) {
        name = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal v) {
        price = v;
    }
}
