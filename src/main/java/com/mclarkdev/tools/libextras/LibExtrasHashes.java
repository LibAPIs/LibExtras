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

	/** Digest algorithms available for checksums. */
	public enum HashType {
		/** MD5 digest. */
		MD5,
		/** SHA-1 digest. */
		SHA1,
		/** SHA-256 digest. */
		SHA256;
	}

	/**
	 * Computes a hexadecimal checksum.
	 *
	 * @param type digest algorithm
	 * @param in text encoded with the platform default charset
	 * @return hexadecimal digest or {@code null} if digest computation fails
	 */
	public static String checksum(HashType type, String in) {
		return checksum(type, in.getBytes());
	}

	/**
	 * Computes a hexadecimal checksum.
	 *
	 * @param type digest algorithm
	 * @param in bytes to digest
	 * @return hexadecimal digest or {@code null} if digest computation fails
	 */
	public static String checksum(HashType type, byte[] in) {

		try {
			MessageDigest md = MessageDigest.getInstance(type.toString());
			return LibExtrasStrings.bytesToHex(md.digest(in));
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * Computes a hexadecimal checksum.
	 *
	 * @param type digest algorithm
	 * @param in stream read to EOF and left open for the caller
	 * @return hexadecimal digest or {@code null} if reading or digest computation fails
	 */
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
