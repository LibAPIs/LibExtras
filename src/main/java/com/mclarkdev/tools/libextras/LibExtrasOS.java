package com.mclarkdev.tools.libextras;

import java.io.File;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * LibExtras // LibExtrasOS
 * 
 * A collection of tools for working with the Operating System.
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibExtrasOS {

	/**
	 * Returns the system host-name.
	 * 
	 * @return system hostname or {@code "UnKnown"} if lookup fails
	 */
	public static String getHostname() {

		try {

			return InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {

			return "UnKnown";
		}
	}

	/**
	 * Get the home directory of the user.
	 * 
	 * @return user home directory
	 */
	public static String userHome() {

		return System.getProperty("user.home");
	}

	/**
	 * Returns true if running in a Windows environment.
	 * 
	 * @return running on Windows
	 */
	public static boolean isWindows() {

		String os = System.getProperty("os.name").toLowerCase();
		return os.contains("windows");
	}

	/**
	 * Returns true if running in a MacOS environment.
	 * 
	 * @return running on MacOS
	 */
	public static boolean isMacOS() {

		String os = System.getProperty("os.name").toLowerCase();
		return (os.contains("mac") || os.contains("darwin"));
	}

	/**
	 * Checks the architecture name for the substring {@code 64}. This also
	 * matches non-x86 architectures such as {@code aarch64}.
	 *
	 * @return whether {@code os.arch} contains {@code 64}
	 */
	public static boolean isX86_64() {

		return System.getProperty("os.arch").contains("64");
	}

	/**
	 * Attempts to create the directory and replace any existing PID file.
	 * Writes the value from {@link #getPID()} as UTF-8. Errors suppressed by
	 * {@link java.io.PrintWriter} are not checked.
	 *
	 * @param pidPath directory for the PID file
	 * @param pidFile file name within the directory
	 * @return the file, or {@code null} if opening or writing it throws an exception
	 */
	public static File writePIDFile(String pidPath, String pidFile) {

		File path = new File(pidPath);
		if (!path.exists()) {

			path.mkdirs();
		}

		File file = new File(pidPath, pidFile);
		if (file.exists()) {

			file.delete();
		}

		try {

			PrintWriter writer = new PrintWriter(file, "UTF-8");
			writer.print(Integer.toString(getPID()));
			writer.close();

			return file;
		} catch (Exception e) {

			return null;
		}
	}

	/**
	 * Gets the current PID.
	 * 
	 * @return parsed process ID or {@code -1} if the JVM name has no numeric prefix before {@code @}
	 */
	public static int getPID() {

		String jvmName = ManagementFactory.getRuntimeMXBean().getName();

		String[] parts = jvmName.split("@");

		try {

			return Integer.parseInt(parts[0]);
		} catch (NumberFormatException e) {

		}

		return -1;
	}

	/**
	 * Uses the operating system name as a signal support heuristic.
	 *
	 * @return {@code false} on Windows and {@code true} otherwise
	 */
	public static boolean supportsSignals() {

		if (isWindows()) {
			return false;
		}

		return true;
	}
}
