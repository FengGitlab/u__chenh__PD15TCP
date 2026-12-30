package com.pancoit.bdlsp.common.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;


public class CalendarUtils {

	/**
	 * 将Calendar转为字符串格式
	 * @param calendar 如果为null，则返回当前时间
	 * @param format 如果为null，默认使用：yyyy-MM-dd HH:mm:ss
	 * @return 
	 */
	public static String parseTo(Calendar calendar, String format)
	  {
	    if (calendar == null) {
	      calendar = Calendar.getInstance();
	    }
	    if (format == null) {
	      format = "yyyy-MM-dd HH:mm:ss";
	    }
	    SimpleDateFormat sdf = new SimpleDateFormat(format);
	    String dateStr = sdf.format(calendar.getTime());
	    return dateStr;
	  }

}
