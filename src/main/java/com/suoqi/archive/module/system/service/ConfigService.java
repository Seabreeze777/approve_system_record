package com.suoqi.archive.module.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.suoqi.archive.common.exception.BizException;
import com.suoqi.archive.module.system.entity.SysConfig;
import com.suoqi.archive.module.system.mapper.SysConfigMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统配置服务
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ConfigService {

    private final SysConfigMapper configMapper;

    /**
     * 获取所有配置项
     *
     * @return 配置项列表
     */
    public List<SysConfig> listAll() {
        return configMapper.selectList(new LambdaQueryWrapper<>());
    }

    /**
     * 根据配置键获取配置值
     *
     * @param configKey 配置键
     * @return 配置值
     */
    public String getValue(String configKey) {
        SysConfig config = configMapper.selectOne(
                new LambdaQueryWrapper<SysConfig>().eq(SysConfig::getConfigKey, configKey)
        );
        return config != null ? config.getConfigValue() : null;
    }

    /**
     * 更新配置值
     *
     * @param configKey   配置键
     * @param configValue 配置值
     */
    public void updateValue(String configKey, String configValue) {
        SysConfig config = configMapper.selectOne(
                new LambdaQueryWrapper<SysConfig>().eq(SysConfig::getConfigKey, configKey)
        );
        if (config == null) {
            throw new BizException("配置项不存在: " + configKey);
        }

        config.setConfigValue(configValue);
        configMapper.updateById(config);
        log.info("更新系统配置: {} = {}", configKey, configValue);
    }
}
