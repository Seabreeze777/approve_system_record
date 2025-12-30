package com.suoqi.archive.common.security;

/**
 * 用户上下文
 *
 * @author shf
 * @since 2025-12-26
 */
public class UserContext {

    private static final ThreadLocal<SessionUser> USER_HOLDER = new ThreadLocal<>();

    public static void set(SessionUser user) {
        USER_HOLDER.set(user);
    }

    public static SessionUser get() {
        return USER_HOLDER.get();
    }

    public static Long getUserId() {
        SessionUser user = get();
        return user != null ? user.getUserId() : null;
    }

    public static String getUsername() {
        SessionUser user = get();
        return user != null ? user.getUsername() : null;
    }

    public static boolean isAdmin() {
        SessionUser user = get();
        return user != null && user.isAdmin();
    }

    public static void clear() {
        USER_HOLDER.remove();
    }
}
