package com.ninja.genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int generateRandomNumber()
	{
		Random ran = new Random();
		int randomNumber = ran.nextInt(1000);
		return randomNumber;
		
	}
	
	public String getCurrentDate()
	{
		Date date = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("MM-dd-yyyy");
		String currentDate = simple.format(date);
		return currentDate;
	}
	
	public String getExpectedDate()
	{
		Date date = new Date();
		SimpleDateFormat simple = new SimpleDateFormat("MM-dd-yyyy");
		simple.format(date);
		Calendar cal = simple.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 15);
		String expecteddate = simple.format(cal.getTime());
		return expecteddate;
	}

}











