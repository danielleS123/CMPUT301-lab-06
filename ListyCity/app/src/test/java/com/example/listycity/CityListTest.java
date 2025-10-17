package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CityListTest {
    private CityList mockCityList()
    {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity()
    {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd()
    {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException()
    {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, ()-> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities()
    {
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCities()
    {
        CityList cityList = mockCityList();
        City city1 = new City("Yellowknife", "Northwest Territories");
        City city2 = new City("Toronto", "Ontario");
        assertEquals(1, cityList.hasCity(city1));
        assertEquals(0, cityList.hasCity(city2));
    }

    @Test
    void testDeleteCity()
    {
        CityList cityList = mockCityList();

        assertEquals(2, cityList.countCities());

        City city1 = new City("Yellowknife", "Northwest Territories");
        cityList.deleteCity(city1);

        assertEquals(2, cityList.countCities());

        assertEquals(0, cityList.hasCity(city1));
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.deleteCity(city1);
        });
    }

    @Test
    void testCountCities()
    {
        CityList cityList = new CityList();
        City city1 = new City("Vancouver", "BC");
        City city2 = new City("Toronto", "ON");

        assertEquals(0, cityList.countCities());

        cityList.add(city1);
        cityList.add(city2);
        assertEquals(2, cityList.countCities());

        cityList.deleteCity(city1);
        assertEquals(1, cityList.countCities());

    }
}
