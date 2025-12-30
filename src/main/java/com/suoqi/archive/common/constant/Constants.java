package com.suoqi.archive.common.constant;

/**
 * 系统常量定义
 *
 * @author shf
 * @since 2025-12-26
 */
public final class Constants {

    private Constants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String DEFAULT_PASSWORD = "123456";
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;

    public static final int CODE_SUCCESS = 200;
    public static final int CODE_BAD_REQUEST = 400;
    public static final int CODE_UNAUTHORIZED = 401;
    public static final int CODE_FORBIDDEN = 403;
    public static final int CODE_NOT_FOUND = 404;
    public static final int CODE_ERROR = 500;

    public static final String[] ALLOWED_IMAGE_TYPES = {"jpg", "jpeg", "png", "gif", "bmp"};
    public static final String[] ALLOWED_VIDEO_TYPES = {"mp4", "avi", "mov", "wmv", "flv"};
    public static final String[] ALLOWED_DOC_TYPES = {"pdf", "doc", "docx", "xls", "xlsx"};

    public static final String VAR_CASE = "{CASE}";
    public static final String VAR_TAG = "{TAG}";
    public static final String VAR_DATE = "{DATE}";
    public static final String VAR_TIME = "{TIME}";
    public static final String VAR_SEQ = "{SEQ}";
}
