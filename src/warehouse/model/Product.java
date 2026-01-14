package warehouse.model;

import warehouse.utils.ProductValidator;
import warehouse.utils.StringNormalizer;

public class Product {
    
    int id;
    String name; 
    int categoryId; //связь с категорией
    Unit unit; //единица измерения
    int quantity;  //количество на складе
    int minQuantity;  //минимальное количество для заказа
    double price;  //цена за единицу
    String addedAt;//дата добавления в формате YYYY-MM-DD HH:mm

    public Product(int id, String name, int categoryId, Unit unit, int quantity, int minQuantity, double price, String addedAt) {
        ProductValidator.validate(id, name, categoryId, unit, quantity, minQuantity, price, addedAt);
        this.id = id;
        this.name = StringNormalizer.normalize(name);
        this.categoryId = categoryId;
        this.unit = unit;
        this.quantity = quantity;
        this.minQuantity = minQuantity;
        this.price = price;
        this.addedAt = addedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getMinQuantity() {
        return minQuantity;
    }

    public void setMinQuantity(int minQuantity) {
        this.minQuantity = minQuantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(String addedAt) {
        this.addedAt = addedAt;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", categoryId=" + categoryId + ", unit=" + unit + ", quantity="
                + quantity + ", minQuantity=" + minQuantity + ", price=" + price + ", addedAt=" + addedAt + "]";
    } 

}