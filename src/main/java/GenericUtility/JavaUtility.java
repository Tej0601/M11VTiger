package GenericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;


public class JavaUtility {
	
	/*
	 * This is a generic method to generate Calendar details for the given pattern
	 * @param pattern
	 * @return
	 */
	public String getCalendarDetails(String pattern) {
		
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat(pattern);
		String value=sdf.format(d);
		return value;
}
	
	
	/*
	 * This is a generic method to generate random numbers for the given boundary
	 * @param bound
	 * @return
	 */
	public int generateRandomNumbers(int bound) {
		Random r=new Random();
		int num=r.nextInt(bound);
		return num;
	}
}
