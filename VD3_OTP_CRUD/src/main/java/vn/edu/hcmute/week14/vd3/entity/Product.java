package vn.edu.hcmute.week14.vd3.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 160)
    private String name;
    @Column(length = 1500)
    private String description;
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;
    @Column(length = 600)
    private String imageUrl;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private UserAccount owner;

    public Long getId() {
        return id;
    }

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

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String v) {
        imageUrl = v;
    }

    public UserAccount getOwner() {
        return owner;
    }

    public void setOwner(UserAccount v) {
        owner = v;
    }
}
