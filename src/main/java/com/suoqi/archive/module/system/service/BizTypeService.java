package com.suoqi.archive.module.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.suoqi.archive.common.exception.BizException;
import com.suoqi.archive.module.system.dto.BizTypeDTO;
import com.suoqi.archive.module.system.entity.SysBizType;
import com.suoqi.archive.module.system.mapper.SysBizTypeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务类型管理服务
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BizTypeService {

    private final SysBizTypeMapper bizTypeMapper;

    /**
     * 获取所有业务类型列表
     *
     * @return 业务类型列表
     */
    public List<SysBizType> listAll() {
        return bizTypeMapper.selectList(
                new LambdaQueryWrapper<SysBizType>().orderByAsc(SysBizType::getSortOrder)
        );
    }

    /**
     * 新建业务类型
     *
     * @param dto 业务类型信息
     * @return 新建的业务类型ID
     */
    public Long create(BizTypeDTO dto) {
        if (bizTypeMapper.selectByCode(dto.getCode()) != null) {
            throw new BizException("业务代码已存在: " + dto.getCode());
        }

        SysBizType entity = new SysBizType();
        entity.setCode(dto.getCode());
        entity.setName(dto.getName());
        entity.setNamingRule(dto.getNamingRule());
        entity.setStoragePath(dto.getStoragePath());
        entity.setSortOrder(dto.getSortOrder());

        bizTypeMapper.insert(entity);
        log.info("新建业务类型: {} - {}", dto.getCode(), dto.getName());
        return entity.getId();
    }

    /**
     * 更新业务类型
     *
     * @param id  业务类型ID
     * @param dto 更新信息
     */
    public void update(Long id, BizTypeDTO dto) {
        SysBizType entity = bizTypeMapper.selectById(id);
        if (entity == null) {
            throw new BizException("业务类型不存在");
        }

        entity.setName(dto.getName());
        entity.setNamingRule(dto.getNamingRule());
        entity.setStoragePath(dto.getStoragePath());
        entity.setSortOrder(dto.getSortOrder());

        bizTypeMapper.updateById(entity);
        log.info("更新业务类型: {} - {}", entity.getCode(), dto.getName());
    }

    /**
     * 删除业务类型
     *
     * @param id 业务类型ID
     */
    public void delete(Long id) {
        SysBizType entity = bizTypeMapper.selectById(id);
        if (entity == null) {
            throw new BizException("业务类型不存在");
        }

        // 检查是否有关联案卷
        int caseCount = bizTypeMapper.countCasesByBizCode(entity.getCode());
        if (caseCount > 0) {
            throw new BizException("该业务类型下存在 " + caseCount + " 个案卷，无法删除");
        }

        bizTypeMapper.deleteById(id);
        log.info("删除业务类型: {} - {}", entity.getCode(), entity.getName());
    }

    /**
     * 根据业务代码查询
     *
     * @param code 业务代码
     * @return 业务类型
     */
    public SysBizType getByCode(String code) {
        return bizTypeMapper.selectByCode(code);
    }
}
