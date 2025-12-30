package com.suoqi.archive.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 档案系统配置属性
 *
 * @author shf
 * @since 2025-12-26
 */
@Data
@Component
@ConfigurationProperties(prefix = "archive")
public class ArchiveProperties {

    private String storageRoot = "D:/archive_data/";
    private String backupPath = "E:/backup/";
    private String tempPath = "D:/temp/";
    private Jwt jwt = new Jwt();

    @Data
    public static class Jwt {
        private String secret = "default-secret-key";
        private Long expiration = 86400000L;
        private String header = "Authorization";
        private String prefix = "Bearer ";
    }
}
