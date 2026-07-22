package praktikum.model;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderRequest {

    private final List<String> ingredients;

    public OrderRequest(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> body =
                new LinkedHashMap<>();

        if (ingredients != null) {
            body.put("ingredients", ingredients);
        }

        return body;
    }
}