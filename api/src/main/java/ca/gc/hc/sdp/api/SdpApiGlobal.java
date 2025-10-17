package ca.gc.hc.sdp.api;

import java.text.SimpleDateFormat;

public class SdpApiGlobal {

	public static final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

	public static final String EMAIL_PATTERN = "^.+@[^\\.].*\\.[a-z]{2,}$";

	public static final long ONE_MONTH_MILLISECONDS = 1000 * 60 * 60 * 24 * 30;
	public static final int MAX_EMPLOYEES = 100;
	public static final double MIN_REVENUE = 30000d;
	public static final double MAX_REVENUE = 5000000d;

	public static final Integer GRANTED = 1;
	public static final Integer DENIED = 2;

}
