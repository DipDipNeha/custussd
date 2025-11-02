package com.pscs.ussd.util;

import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

public class DBDesEncryption {

	private static final String UNICODE_FORMAT = "UTF8";
	public static final String DES_ENCRYPTION_SCHEME = "DES";
	private KeySpec myKeySpec;
	private SecretKeyFactory mySecretKeyFactory;
	private Cipher cipher;
	byte[] keyAsBytes;
	private String myEncryptionKey;
	private String myEncryptionScheme;
	SecretKey key;

	public DBDesEncryption() throws Exception {
		myEncryptionKey = "U5cp5ywS7byc8b75z8uF95swojlrXNX6";
 		myEncryptionScheme = DES_ENCRYPTION_SCHEME;
		keyAsBytes = myEncryptionKey.getBytes(UNICODE_FORMAT);
		myKeySpec = new DESKeySpec(keyAsBytes);
		mySecretKeyFactory = SecretKeyFactory.getInstance(myEncryptionScheme);
		cipher = Cipher.getInstance(myEncryptionScheme);
		key = mySecretKeyFactory.generateSecret(myKeySpec);
	}

	/**
	 * Method To Encrypt The String
	 */
	public String encrypt(String unencryptedString) {
		String encryptedString = null;
		try {
			cipher.init(Cipher.ENCRYPT_MODE, key);
			byte[] plainText = unencryptedString.getBytes(UNICODE_FORMAT);
			byte[] encryptedText = cipher.doFinal(plainText);

			encryptedString = Base64.getEncoder().encodeToString(encryptedText);;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return encryptedString;
	}

	/**
	 * Method To Decrypt An Ecrypted String
	 */
	public String decrypt(String encryptedString) {
		String decryptedText = null;
		try {
			cipher.init(Cipher.DECRYPT_MODE, key);
			byte[] encryptedText = Base64.getDecoder().decode(encryptedString);
			byte[] plainText = cipher.doFinal(encryptedText);
			decryptedText = bytes2String(plainText);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return decryptedText;
	}

	/**
	 * Returns String From An Array Of Bytes
	 */
	private static String bytes2String(byte[] bytes) {
		StringBuffer stringBuffer = new StringBuffer();
		for (int i = 0; i < bytes.length; i++) {
			stringBuffer.append((char) bytes[i]);
		}
		return stringBuffer.toString();
	}

	public static void main(String args[]) throws Exception {
		DBDesEncryption myEncryptor = new DBDesEncryption();

		//String strarry[] = { "UNIONCEVA", "UNIONCEVA" };
		//String strarry[] = { "CEVAMOBILE", "CEVAMOBILE" };
		String strarry[] = { "Union_456", "Union_456" };

		for (String stringToEncrypt : strarry) {
			String encrypted = myEncryptor.encrypt(stringToEncrypt);
			String decrypted = myEncryptor.decrypt("IUal74mquEK7gVU5B4wn/A==");
			String decrypted1 = myEncryptor.decrypt("IUal74mquEK7gVU5B4wn/A==");//ussddrc //ussddrc2$

			System.out.println("String To Encrypt: " + stringToEncrypt);
			System.out.println("Encrypted Value :" + encrypted);
			System.out.println("Decrypted Value :" + decrypted);
			System.out.println("Decrypted Value :" + decrypted1);
		}

	}

}