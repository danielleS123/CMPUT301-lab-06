package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city This is a candidate city to add
     */
    public void add(City city)
    {
        if (cities.contains(city))
        {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return Return the sorted list
     */
    public List<City> getCities()
    {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns an int whether a cityList has a city
     * @param city City to check
     * @return 0 if CityList does not have city, 1 if CityList has city
     */
    public int hasCity(City city)
    {
        for (int i = 0; i < cities.size(); i++)
        {
            if (city.compareTo(cities.get(i)) == 0)
            {
                return 1;
            }
        }
        return 0;
    }

    /**
     * This deletes a city from the list if it exists in the list
     * @param city City to delete
     */
    public void deleteCity(City city)
    {
        if (hasCity(city) == 1) {
            cities.remove(city);
        } else {
            throw new IllegalArgumentException("City not found in list");
        }
    }

    /**
     * This returns the number of cities in the list
     * @return number of cities in cityList
     */
    public int countCities()
    {
        return cities.size();
    }
}


