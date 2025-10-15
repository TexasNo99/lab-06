package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *      This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
    /**
     * This returns a sorted list of cities
     * @return
     *      Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

// The following methods was assisted by OpenAI ChatGPT.
// "How to test hasCity(), delete(), countCities()?" 2025-10-15  
    
    /**
     * This checks if a city exists in the list
     * @param city
     *      This is the city to check
     * @return
     *      Return true if the city exists
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * This deletes a exist city in the list
     * @param city
     *      This is the city to delete
     * @throws IllegalArgumentException
     *      If the city does not exist in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * This counts the number of city in the list
     * @return
     *      Return the number of city
     */
    public int countCities() {
        return cities.size();
    }
}

