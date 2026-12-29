package com.mclarkdev.tools.libextras;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/**
 * LibExtras // LibExtrasStreams
 * 
 * A collection of tools for working with Streams.
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibExtrasStreams {

	/**
	 * Reads and closes the stream using the platform default charset.
	 *
	 * @param in input stream to decode
	 * @return the complete decoded text
	 * @throws IOException if reading or closing fails
	 */
	public static String readStream(InputStream in) throws IOException {
		return readStream(in, 256);
	}

	/**
	 * Reads and closes the stream using the platform default charset.
	 *
	 * @param in input stream to decode
	 * @param chunk positive buffer size in characters
	 * @return the complete decoded text
	 * @throws IOException if reading or closing fails
	 * @throws IllegalArgumentException if the buffer size is not positive
	 */
	public static String readStream(InputStream in, int chunk) throws IOException {
		return readStream(in, chunk, Charset.defaultCharset());
	}

	/**
	 * Reads and closes the stream using the specified charset.
	 *
	 * @param in input stream to decode
	 * @param charset encoding used to decode the stream
	 * @return the complete decoded text
	 * @throws IOException if reading or closing fails
	 */
	public static String readStream(InputStream in, Charset charset) throws IOException {
		return readStream(in, 256, charset);
	}

	/**
	 * Decode the entire stream, keeping partial characters across reads.
	 *
	 * @param in stream to read and close
	 * @param chunk positive size of the character buffer
	 * @param charset encoding of the stream
	 * @return the decoded text
	 * @throws IllegalArgumentException if the buffer size is not positive
	 * @throws IOException if reading or closing fails
	 */
	public static String readStream(InputStream in, int chunk, Charset charset) throws IOException {
		if (chunk <= 0) {
			throw new IllegalArgumentException("chunk must be positive");
		}
		try (InputStreamReader reader = new InputStreamReader(in, charset)) {
			char[] buffer = new char[chunk];
			StringBuilder out = new StringBuilder();
			int read;
			while ((read = reader.read(buffer)) != -1) {
				out.append(buffer, 0, read);
			}
			return out.toString();
		}
	}

	/**
	 * Read a complete File for its contents.
	 * 
	 * @param f the input file
	 * @return the data read
	 * @throws IOException failure opening file
	 */
	public static String readFile(File f) throws IOException {

		try (FileInputStream fis = new FileInputStream(f)) {

			return readStream(fis);
		} catch (IOException e) {
			throw e;
		}
	}

	/**
	 * Write the given contents to a file.
	 * 
	 * @param f the output file
	 * @param b the data to write
	 * @throws IOException failure writing file
	 */
	public static void writeFile(File f, byte[] b) throws IOException {

		try (FileOutputStream s = new FileOutputStream(f)) {
			s.write(b);
			s.flush();
		} catch (IOException e) {
			throw e;
		}
	}
}
