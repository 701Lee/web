package com.yjx.note.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;

public class MybatisUtils {
    static SqlSessionFactory ssf=null;
    // 初始化Log4j日志
    private static final Logger logger = Logger.getLogger(MybatisUtils.class);

    static {
        try{
            String resource = "mybatis-config.xml";
            InputStream is = null;
            is = Resources.getResourceAsStream(resource);
            ssf = new SqlSessionFactoryBuilder().build(is);
            // 打印数据库连接就绪
            logger.info("数据库连接成功 ✔");
        }catch (IOException e){
            // 将printStackTrace改为日志打印
            logger.error("数据库连接失败 ❌：" + e.getMessage());
            e.printStackTrace();
        }
    }

    public static SqlSession getSqlSession(){
        return ssf.openSession(true);
    }
}