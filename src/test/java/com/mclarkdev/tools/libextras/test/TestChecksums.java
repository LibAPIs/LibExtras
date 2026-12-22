package com.mclarkdev.tools.libextras.test;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

import org.junit.Assert;
import org.junit.Test;

import com.mclarkdev.tools.libextras.LibExtrasHashes;
import com.mclarkdev.tools.libextras.LibExtrasHashes.HashType;

public class TestChecksums {

	@Test
	public void streamChecksumMatchesBytesAcrossBufferBoundaries() {
		for (int length : new int[] { 0, 1, 1023, 1024, 1025, 2049 }) {
			byte[] data = new byte[length];
			Arrays.fill(data, (byte) 42);
			for (HashType type : HashType.values()) {
				Assert.assertEquals(LibExtrasHashes.checksum(type, data),
						LibExtrasHashes.checksum(type, new ByteArrayInputStream(data)));
			}
		}
	}

	@Test
	public void testMD5Sum() {

		final String HASH_IN = "test";
		final String HASH_OUT = "098F6BCD4621D373CADE4E832627B4F6";

		Assert.assertEquals(HASH_OUT, LibExtrasHashes.checksum(HashType.MD5, HASH_IN));
	}
	
	@Test
	public void testSHA1Sum() {
		
		final String HASH_IN = "test";
		final String HASH_OUT = "A94A8FE5CCB19BA61C4C0873D391E987982FBBD3";
		
		Assert.assertEquals(HASH_OUT, LibExtrasHashes.checksum(HashType.SHA1, HASH_IN));
	}
	
	@Test
	public void testSHA256Sum() {
		
		final String HASH_IN = "test";
		final String HASH_OUT = "9F86D081884C7D659A2FEAA0C55AD015A3BF4F1B2B0B822CD15D6C15B0F00A08";
		
		Assert.assertEquals(HASH_OUT, LibExtrasHashes.checksum(HashType.SHA256, HASH_IN));
	}
}
