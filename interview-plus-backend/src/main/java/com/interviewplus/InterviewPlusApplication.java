package com.interviewplus;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Interview Plus 应用启动类
 * <p>
 * 技术面试题网站后端服务入口
 * </p>
 *
 * @author Interview Plus Team
 * @since 1.0.0
 */
@SpringBootApplication
@MapperScan("com.interviewplus.module.*.mapper")  // 扫描所有模块的Mapper接口
@EnableAsync      // 启用异步任务支持
@EnableScheduling // 启用定时任务支持
public class InterviewPlusApplication {

    /**
     * 应用程序入口方法
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(InterviewPlusApplication.class, args);
        System.out.println("""

            ╔═══════════════════════════════════════════════════════════════╗
            ║                                                               ║
            ║     Interview Plus 技术面试题网站 启动成功！                    ║
            ║                                                               ║
            ║     API文档: http://localhost:8080/doc.html                   ║
            ║                                                               ║
            ╚═══════════════════════════════════════════════════════════════╝
            """);
    }
}
