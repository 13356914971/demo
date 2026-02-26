package com.ljcds.demo.utils;

import com.ljcds.demo.dao.MybatisBatchDao;
import com.ljcds.demo.entity.MybatisBatch;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;

/**
 * @类名 MybatisBatchUtils
 * @描述 TODO
 * @作者 syn
 * @创建日期 2024/4/3 0003 13:25
 * @版本号 1.0
 * @参考地址
 **/
public class MybatisBatchUtils {
    public static int insertBatch(List<MybatisBatch> list) {
        if (list == null || list.size() <= 0) {
            return -1;
        }
        SqlSessionFactory sqlSessionFactory = (SqlSessionFactory) SpringContextUtil.getBean("sqlSessionFactory");
        SqlSession sqlSession = null;
        try {
            sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
            MybatisBatchDao mapper = sqlSession.getMapper(MybatisBatchDao.class);
            int batchCount = 1000;//提交数量,到达这个数量就提交
            for (int index = 0; index < list.size(); index++) {
                MybatisBatch mybatisBatch = list.get(index);
                mapper.batchInsert(mybatisBatch);
                if ((index != 0 && index % batchCount == 0) || index+1 == list.size()) {
                    sqlSession.commit();
                }
            }
            return 0;
        } catch (Exception e) {
            sqlSession.rollback();
            return -2;
        } finally {
            if (sqlSession != null) {
                sqlSession.close();
            }
        }

    }
}
