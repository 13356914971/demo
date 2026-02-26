package com.ljcds.demo.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ljcds.demo.entity.MybatisBatch;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @类名 MybatisBatchDao
 * @描述 TODO
 * @作者 syn
 * @创建日期 2024/4/3 0003 10:42
 * @版本号 1.0
 * @参考地址
 **/
@Mapper
public interface MybatisBatchDao extends BaseMapper<MybatisBatch> {
    @Insert("insert into MYBATIS_BATCH_TEST(id,name,phone) values (MYBATIS_BATCH_TEST_SEQ.NEXTVAL,#{mybatisBatch.name},#{mybatisBatch.phone})")
    int batchInsert(@Param("mybatisBatch") MybatisBatch mybatisBatch);
}
 