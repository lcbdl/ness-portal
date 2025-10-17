package ca.gc.hc.sdp.common.util;

import java.math.BigInteger;
import java.security.MessageDigest;

public class CheckSumUtil {

	public static String getSHA256FromBytes(byte[] bytes) {
		try {
			return toHex(MessageDigest.getInstance("SHA-256").digest(bytes));
		} catch (Exception ex) {
			return "ERROR";
		}
	}

	public static String toHex(byte[] bytes) {
		BigInteger bigInteger = new BigInteger(1, bytes);
		return String.format("%0" + (bytes.length << 1) + "X", bigInteger);
	}
}
