package com.dongkuk.eim.util;

import java.util.Base64;


public class Base64Util
{
	public static String decode(String encodedString)
	{
		byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
		String decodedString = new String(decodedBytes);
//		log.debug("encodedString : {}", encodedString);
//		log.debug("decodedString : {}", decodedString);
		
		return decodedString;
	}
	
	public static String encode(String originalInput)
	{
		String encodedString = Base64.getEncoder().encodeToString(originalInput.getBytes());
//		log.debug("originalInput : {}", originalInput);
//		log.debug("encodedString : {}", encodedString);
		
		return encodedString;
	}
}
