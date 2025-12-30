package com.suoqi.archive.common.utils;

import com.suoqi.archive.common.constant.Constants;

import java.text.DecimalFormat;
import java.util.Arrays;

/**
 * 文件工具类
 *
 * @author shf
 * @since 2025-12-26
 */
public final class FileUtils {

    private FileUtils() {
    }

    private static final String[] SIZE_UNITS = {"B", "KB", "MB", "GB", "TB"};
    private static final DecimalFormat SIZE_FORMAT = new DecimalFormat("#.##");

    public static String formatSize(long bytes) {
        if (bytes <= 0) {
            return "0 B";
        }
        int digitGroups = (int) (Math.log10(bytes) / Math.log10(1024));
        digitGroups = Math.min(digitGroups, SIZE_UNITS.length - 1);
        return SIZE_FORMAT.format(bytes / Math.pow(1024, digitGroups)) + " " + SIZE_UNITS[digitGroups];
    }

    public static String getExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex == -1 || dotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(dotIndex + 1).toLowerCase();
    }

    public static boolean isImage(String ext) {
        return Arrays.asList(Constants.ALLOWED_IMAGE_TYPES).contains(ext.toLowerCase());
    }

    public static boolean isVideo(String ext) {
        return Arrays.asList(Constants.ALLOWED_VIDEO_TYPES).contains(ext.toLowerCase());
    }

    public static boolean isDocument(String ext) {
        return Arrays.asList(Constants.ALLOWED_DOC_TYPES).contains(ext.toLowerCase());
    }

    public static boolean isAllowedType(String ext) {
        return isImage(ext) || isVideo(ext) || isDocument(ext);
    }

    public static String formatDuration(int seconds) {
        if (seconds < 0) {
            return "00:00";
        }
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;

        if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, secs);
        }
        return String.format("%02d:%02d", minutes, secs);
    }

    public static String sanitizeFilename(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "unnamed";
        }
        return filename.replaceAll("[\\\\/:*?\"<>|]", "_");
    }
}
