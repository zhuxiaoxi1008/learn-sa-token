package com.zxx.mydemo;

import java.util.Collections;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

public class CodeGenerator {
    public static void main(String[] args) {
        FastAutoGenerator.create(
                "jdbc:postgresql://127.0.0.1:5432/sa-token", "root", "123456")
            .globalConfig(builder -> builder
                .author("zxx")
                .outputDir(System.getProperty("user.dir") + "/src/main/java")
                .commentDate("yyyy-MM-dd")
                .disableOpenDir())
            .packageConfig(builder -> builder
                .parent("com.zxx.mydemo")
                .entity("entity")
                .mapper("mapper")
                .service("service")
                .serviceImpl("service.impl")
                .xml("mapper")                          // resources 下的子目录名
                // ★ 关键：把 XML 重定向到 resources 目录
                .pathInfo(Collections.singletonMap(
                    OutputFile.xml,
                    System.getProperty("user.dir") + "/src/main/resources/mapper")))
            .strategyConfig(builder -> builder
                .addInclude()         // ← 你代码里 addInclude() 是空的！记得填表名
                .entityBuilder()
                    .enableLombok()
                    .enableTableFieldAnnotation()
                .mapperBuilder()
                .controllerBuilder()
                    .enableRestStyle())
            .templateEngine(new FreemarkerTemplateEngine())
            .execute();
    }
}
