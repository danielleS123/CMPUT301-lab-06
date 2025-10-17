package com.example.listycity;

/**
 * This is a class that defines a city
 */
public class City implements Comparable{

    /** The name of the city. */
    private String city;
    /** The name of the province where the city is located. */
    private String province;

    /**
     * Constructs a new {@code City}.
     *
     * @param city the name of the city
     * @param province the name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the name of the city
     */
    String getCityName()
    {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return the name of the province
     */
    String getProvinceName()
    {
        return this.province;
    }

    @Override
    public int compareTo(Object o)
    {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

}
