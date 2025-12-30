package com.suoqi.archive.module.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.suoqi.archive.common.exception.BizException;
import com.suoqi.archive.module.system.entity.SysDictData;
import com.suoqi.archive.module.system.mapper.SysDictDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据字典服务
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DictService {

    private final SysDictDataMapper dictMapper;

    /**
     * 根据字典类型获取字典数据
     *
     * @param dictType 字典类型
     * @return 字典数据列表
     */
    public List<SysDictData> listByType(String dictType) {
        return dictMapper.selectList(
                new LambdaQueryWrapper<SysDictData>()
                        .eq(SysDictData::getDictType, dictType)
                        .eq(SysDictData::getStatus, 1)
                        .orderByAsc(SysDictData::getSort)
        );
    }

    /**
     * 新增字典数据
     *
     * @param dict 字典数据
     * @return 新建的字典ID
     */
    public Long create(SysDictData dict) {
        dict.setStatus(1);
        dictMapper.insert(dict);
        log.info("新增字典数据: {} - {}", dict.getDictType(), dict.getDictLabel());
        return dict.getDictCode();
    }

    /**
     * 更新字典数据
     *
     * @param dictCode 字典ID
     * @param dict     更新信息
     */
    public void update(Long dictCode, SysDictData dict) {
        SysDictData entity = dictMapper.selectById(dictCode);
        if (entity == null) {
            throw new BizException("字典项不存在");
        }

        entity.setDictLabel(dict.getDictLabel());
        entity.setDictValue(dict.getDictValue());
        entity.setSort(dict.getSort());
        dictMapper.updateById(entity);
        log.info("更新字典数据: {} - {}", entity.getDictType(), dict.getDictLabel());
    }

    /**
     * 删除字典数据
     *
     * @param dictCode 字典ID
     */
    public void delete(Long dictCode) {
        dictMapper.deleteById(dictCode);
        log.info("删除字典数据: dictCode={}", dictCode);
    }
}
