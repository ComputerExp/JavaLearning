package com.srimannr.varargs;

public class Varargs {
	public static <T extends Number> double Sum(T ... arr){
		double s = 0;
		for(T ele : arr){
			s += ele.doubleValue();
		}
		return s;
	}
	static void main(String[] args) {
	
	}
}
