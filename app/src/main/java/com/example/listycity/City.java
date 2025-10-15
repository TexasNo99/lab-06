package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    private String city;
    private String province;

    /**
     * Creates a new City with its city name and province name
     * @param city 
     *      the name of the city
     * @param province 
     *      the name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return 
     *      the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province
     * @return 
     *      the province name
     */
    public String getProvinceName() {
        return this.province;
    }
    
    /**
     * Compares the city with another city for sorting
     * @param o 
     *      the other City to compare with
     * @return  
     *      a integer
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}




