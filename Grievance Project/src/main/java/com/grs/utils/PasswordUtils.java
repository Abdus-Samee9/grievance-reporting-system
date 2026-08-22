package com.grs.utils;

import java.security.MessageDigest;

public class PasswordUtils {

	public static String hash(String rawPass)
	{
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = digest.digest(rawPass.getBytes("UTF-8"));
			StringBuilder sb = new StringBuilder();
			
			for(byte b : hashBytes)
			{
				sb.append(String.format("%2x", b));
			}
			return sb.toString();
		} catch (Exception e) {
			
			throw new RuntimeException("Password Hashing Failed...", e);
		}
		
	}
	
	public static boolean matches(String rawPass, String hashedPass)
	{
		return PasswordUtils.hash(rawPass).equals(hashedPass);
	}
	
}
