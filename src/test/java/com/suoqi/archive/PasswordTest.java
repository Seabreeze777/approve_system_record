package com.suoqi.archive;

import cn.hutool.crypto.digest.BCrypt;

public class PasswordTest {
    public static void main(String[] args) {
        String password = BCrypt.hashpw("123456");
        System.out.println("BCrypt密码: " + password);
        
        // 验证
        boolean match = BCrypt.checkpw("123456", password);
        System.out.println("验证结果: " + match);
    }
}
