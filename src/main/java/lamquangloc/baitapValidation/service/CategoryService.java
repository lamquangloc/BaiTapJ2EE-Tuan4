package lamquangloc.baitapValidation.service;

import lamquangloc.baitapValidation.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    List<Category> listCategory = new ArrayList<>(List.of(
            new Category(1, "Điện thoại"),
            new Category(2, "Laptop")));

    public List<Category> getAll() {
        return listCategory;
    }

    public Category get(int id) {
        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
