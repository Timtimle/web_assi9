package vn.edu.hcmute.week14.vd3.mapper;

import org.springframework.stereotype.Component;
import vn.edu.hcmute.week14.vd3.dto.ProductDTO;
import vn.edu.hcmute.week14.vd3.dto.ProductForm;
import vn.edu.hcmute.week14.vd3.entity.Product;

@Component
public class ProductMapper {

    public ProductDTO toDto(Product entity) {
        if (entity == null) {
            return null;
        }

        ProductDTO dto = new ProductDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setPrice(entity.getPrice());
        dto.setImageUrl(entity.getImageUrl());

        if (entity.getOwner() != null) {
            dto.setOwnerName(entity.getOwner().getUsername());
        }

        return dto;
    }

    public Product toEntity(ProductForm form) {
        if (form == null) {
            return null;
        }

        Product entity = new Product();
        update(form, entity);
        return entity;
    }

    public void update(ProductForm form, Product entity) {
        if (form == null || entity == null) {
            return;
        }

        entity.setName(form.getName());
        entity.setDescription(form.getDescription());
        entity.setPrice(form.getPrice());
    }
}
