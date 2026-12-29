package com.mclarkdev.tools.libextras;

import static java.nio.charset.StandardCharsets.*;
import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.Test;

public class LibExtrasStreamsTest {

	@Test
	public void defaultBufferBoundaryPreservesText() throws IOException {
		String input = String.join("", Collections.nCopies(255, "a")) + "東京é";
		byte[] bytes = input.getBytes(UTF_8);
		assertEquals(input, LibExtrasStreams.readStream(new ByteArrayInputStream(bytes), UTF_8));
		assertEquals(new String(bytes, Charset.defaultCharset()),
				LibExtrasStreams.readStream(new ByteArrayInputStream(bytes)));
	}

	@Test
	public void singleByteReadsAndSingleCharacterBuffersPreserveUnicode() throws IOException {
		String input = "東京é🌍";
		AtomicBoolean closed = new AtomicBoolean();
		InputStream in = new ByteArrayInputStream(input.getBytes(UTF_8)) {
			@Override public int read(byte[] bytes, int offset, int length) {
				return super.read(bytes, offset, Math.min(1, length));
			}
			@Override public void close() { closed.set(true); }
		};
		assertEquals(input, LibExtrasStreams.readStream(in, 1, UTF_8));
		assertTrue(closed.get());
		assertEquals(input, LibExtrasStreams.readStream(
				new ByteArrayInputStream(input.getBytes(UTF_16LE)), UTF_16LE));
	}

	@Test
	public void emptyInputAndInvalidChunks() throws IOException {
		assertEquals("", LibExtrasStreams.readStream(new ByteArrayInputStream(new byte[0])));
		assertThrows(IllegalArgumentException.class, () ->
				LibExtrasStreams.readStream(new ByteArrayInputStream(new byte[0]), 0));
	}

	@Test
	public void closesOnReadFailure() {
		AtomicBoolean closed = new AtomicBoolean();
		InputStream in = new InputStream() {
			@Override public int read() throws IOException { throw new IOException("read failed"); }
			@Override public void close() { closed.set(true); }
		};
		assertThrows(IOException.class, () -> LibExtrasStreams.readStream(in));
		assertTrue(closed.get());
	}
}
