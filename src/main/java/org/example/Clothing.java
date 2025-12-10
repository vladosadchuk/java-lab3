package org.example;

import java.util.Objects;

public class Clothing {

    /**
     * The general type of the clothing (e.g., "T-Shirt", "Jeans", "Jacket").
     */
    private String type;

    /**
     * The brand or manufacturer of the clothing (e.g., "Nike", "Adidas").
     * Used for sorting in ascending order.
     */
    private String brand;

    /**
     * The size of the clothing (e.g., "M", "L", "42", "32/34").
     */
    private String size;

    /**
     * The color of the clothing.
     */
    private String color;

    /**
     * The price of the clothing item in USD.
     * Used for sorting in descending order.
     */
    private double price;

    /**
     * Constructs a new Clothing object with the specified details.
     *
     * @param type  The category of clothing (must not be null).
     * @param brand The brand name (must not be null).
     * @param size  The size label.
     * @param color The primary color.
     * @param price The cost of the item.
     */
    public Clothing(String type, String brand, String size, String color, double price) {
        this.type = type;
        this.brand = brand;
        this.size = size;
        this.color = color;
        this.price = price;
    }

    /**
     * Gets the type of the clothing.
     * @return The clothing type.
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the brand name.
     * @return The brand name.
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Gets the size of the item.
     * @return The size.
     */
    public String getSize() {
        return size;
    }

    /**
     * Gets the color of the item.
     * @return The color.
     */
    public String getColor() {
        return color;
    }

    /**
     * Gets the price of the item.
     * @return The price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns a string representation of the Clothing object.
     * The format is compliant with standard logging requirements.
     *
     * @return A string containing all field values.
     */
    @Override
    public String toString() {
        return String.format("Clothing{type='%s', brand='%s', size='%s', color='%s', price=%.2f}",
                type, brand, size, color, price);
    }

    /**
     * Compares this clothing item to another object for equality.
     * Two items are considered equal if all their fields (type, brand, size, color, price) match.
     *
     * @param o The object to compare with.
     * @return true if the objects are identical, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Clothing clothing = (Clothing) o;
        return Double.compare(clothing.price, price) == 0 &&
                Objects.equals(type, clothing.type) &&
                Objects.equals(brand, clothing.brand) &&
                Objects.equals(size, clothing.size) &&
                Objects.equals(color, clothing.color);
    }

    /**
     * Generates a hash code for the clothing item.
     *
     * @return An integer hash code based on all fields.
     */
    @Override
    public int hashCode() {
        return Objects.hash(type, brand, size, color, price);
    }
}