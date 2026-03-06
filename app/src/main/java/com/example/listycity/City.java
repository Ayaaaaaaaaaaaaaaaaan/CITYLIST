package com.example.listycity;

import java.util.Objects;

/**
 * This class defines a City with a name and province.
 *
 * @author YourName
 * @version 1.0
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The province the city belongs to. */
    private String province;

    /**
     * Constructor for a City object.
     * @param city     The name of the city.
     * @param province The province the city is in.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city alphabetically by city name.
     * @param city The city to compare to.
     * @return A negative integer, zero, or positive integer as this city
     *         is less than, equal to, or greater than the other.
     */
    @Override
    public int compareTo(City city) {
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks equality based on city name and province.
     * @param o The object to compare.
     * @return True if both city name and province match.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City c = (City) o;
        return Objects.equals(city, c.city) && Objects.equals(province, c.province);
    }

    /**
     * Returns a hash code based on city name and province.
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
