package com.insta.GenericUtils;

import java.util.Random;

public class JavaUtils {
	
	/**
	 * This Method is used to get RandomName
	 * @author NG3109
	 * @return String
	 */

	public String GetRandomName() {
		int stringLength = 5;
		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		StringBuilder randomString = new StringBuilder(stringLength);
		Random random = new Random();

		for (int i = 0; i < stringLength; i++) {
			int index = random.nextInt(alphabet.length());
			char randomChar = alphabet.charAt(index);
			randomString.append(randomChar);
		}
	
		return randomString.toString();
	
	}

	/**
	 * This Method is used to Get RandomMobileNumber
	 * @author NG3109
	 * @return String
	 */

	public String getrandommobilenumber() {

		Random random = new Random();
		int firstDigit = 8 + random.nextInt(2);
		StringBuilder mobileNumber = new StringBuilder(String.valueOf(firstDigit));
		for (int i = 0; i < 9; i++) {
			mobileNumber.append(random.nextInt(10));
		}
		return mobileNumber.toString();

	}

}
