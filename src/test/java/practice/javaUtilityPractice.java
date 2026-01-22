package practice;

import GenericUtility.JavaUtility;

public class javaUtilityPractice {

	public static void main(String[] args) {
		JavaUtility jUtil=new JavaUtility();
		String date=jUtil.getCalendarDetails("dd-mm-YYYY");
		System.out.println(date);
		int num=jUtil.generateRandomNumbers(20);
		System.out.println(num);
		

	}

}
