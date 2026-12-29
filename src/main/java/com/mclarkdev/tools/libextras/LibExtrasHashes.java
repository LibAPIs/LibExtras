package com.mclarkdev.tools.libextras;

import java.io.InputStream;
import java.security.MessageDigest;

/**
 * LibExtras // LibExtrasHashes
 * 
 * A collection of tools for generating checksums.
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibExtrasHashes {

	public enum HashType {
		MD5, SHA1, SHA256;
	}

	/**
	 * Generate a checksum of the given string.
	 * 
	 * @param in raw data
	 * @return hexadecimal checksum
	 */
	public static String checksum(HashType type, String in) {
		return checksum(type, in.getBytes());
	}

	/**
	 * Generate a checksum of the given byte array.
	 * 
	 * @param in raw data
	 * @return hexadecimal checksum
	 */
	public static String checksum(HashType type, byte[] in) {

		try {
			MessageDigest md = MessageDigest.getInstance(type.toString());
			return LibExtrasStrings.bytesToHex(md.digest(in));
		} catch (Exception e) {
			return null;
		}
	}

	public static String checksum(HashType type, InputStream in) {

		byte[] bytes = new byte[1024];

		try {
			MessageDigest md = MessageDigest.getInstance(type.toString());

			int count;
			while ((count = in.read(bytes)) != -1) {
				md.update(bytes, 0, count);
			}

			byte[] checksum = md.digest();

			return LibExtrasStrings.bytesToHex(checksum);
		} catch (Throwable e) {
			return null;
		}
	}
}
