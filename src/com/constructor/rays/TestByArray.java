package com.constructor.rays;

public class TestByArray {
	
	public static void main (String []args) {
		
		Shape[] s= new Shape[3];
		
		s[0]=new Circle();
		s[1]=new Rectangle();
		s[2]=new Triangle();
		
		Circle c=(Circle) s[0];
		c.setRadius(2);
		
		Rectangle r=(Rectangle) s[1];
		r.setBreadth(5);
		r.setLenght(10);
		
		Triangle t=(Triangle) s[2];
		t.setBase(20);
		t.setHeight(10);
		
		for(int i=0;i<3;i++) {
			s[i].area();
		}
		
		
	}

}
