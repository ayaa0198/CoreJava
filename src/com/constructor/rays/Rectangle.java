package com.constructor.rays;

public class Rectangle extends Shape {

	private double lenght;
	private double breadth;
	public double getLenght() {
		return lenght;
	}
	public void setLenght(double lenght) {
		this.lenght = lenght;
	}
	public double getBreadth() {
		return breadth;
	}
	public void setBreadth(double breadth) {
		this.breadth = breadth;
	}
	@Override
	public void area() {
		System.out.println(lenght*breadth);
	}
	
	
	
	
}
