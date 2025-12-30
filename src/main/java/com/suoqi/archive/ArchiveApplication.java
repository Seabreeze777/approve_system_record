package com.suoqi.archive;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 智慧档案管理系统 - 启动类
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@SpringBootApplication
@MapperScan("com.suoqi.archive.module.*.mapper")
@EnableConfigurationProperties
@EnableScheduling
@EnableAsync
public class ArchiveApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ArchiveApplication.class, args);
        Environment env = context.getEnvironment();
        String port = env.getProperty("server.port", "8080");
        log.info("智慧档案管理系统启动成功! 访问: http://localhost:{} 文档: http://localhost:{}/doc.html", port, port);
    }
}
