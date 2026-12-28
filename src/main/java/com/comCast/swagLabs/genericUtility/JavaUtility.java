package com.comCast.swagLabs.genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class JavaUtility {
//	To get a random Number
	public int getRandomnumber() {
		Random ran=new Random();
		int random_num=ran.nextInt(2000);
		return random_num;
	}
//	To get the system date
	public String getSystemDate() {
		Date date=new Date();
		String System_date=date.toString();
		return System_date;
	}
//	To Current Date in required Format
	public String getCurrentDate() {
		Date date=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy");
		String formattedDate=sdf.format(date);
		return formattedDate;
	}
//	To get date in required format
	public String getCurrentdatewithRequired_date(int days) {
		Date date=new Date();
		SimpleDateFormat sid=new SimpleDateFormat("dd-MM-yyyy");
		//String formatdate=
				sid.format(date);
		Calendar cal=sid.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String dateRequired =sid.format(cal.getTime());
		return dateRequired;
	}
//	To get a 10 digit random number
	public Long getTenDigitRandomnum() {
		Random ran=new Random();
		Long number =(long) (10000000000L+(ran.nextDouble()*9999999999L));
		return number;
	}
//	To get random Data
	public String getRandomData() {
		UUID data=UUID.randomUUID();
		String ranDATA=data.toString().replaceAll("[^a-zA-Z","");
		return ranDATA;
	}
//	To get Current Date with Time
	public String getCurrentDateWithTime() {
		Date dt=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy-hh-mm-ss");
		String currentdate=sdf.format(dt);
		return currentdate;
	}
	public static void main(String[] args) {
		JavaUtility j=new JavaUtility();
		int i=j.getRandomnumber();
		System.out.println(i);
	}
	
}