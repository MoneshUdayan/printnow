package com.example.printing.model;

import org.hibernate.internal.build.AllowSysOut;

public class location {
	public Double lat;
	public Double lon;
	public static String city;
	
	
	public String getCity() {

		return city;
		

	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public Double getLat() {
		return lat;
	}
	public void setLat(Double lat) {
		this.lat = lat;
	}
	public Double getLon() {
		return lon;
	}
	public void setLon(Double lon) {
		this.lon = lon;
	}
}
