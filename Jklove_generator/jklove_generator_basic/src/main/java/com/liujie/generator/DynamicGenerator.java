package com.liujie.generator;

import com.liujie.model.MainTemplateConfig;
import com.sun.xml.internal.bind.v2.TODO;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//动态模版
public class DynamicGenerator {

    public static void MainTemplate(String author,String outPutText,boolean isLoop) throws IOException, TemplateException {
        // new 出 Configuration 对象，参数为 FreeMarker 版本号
        Configuration configuration = new Configuration(Configuration.VERSION_2_3_32);


        //TODO 拼接路径
        System.out.println("输出路径："+System.getProperty("user.dir").toString());


        // 指定模板文件所在的路径
        configuration.setDirectoryForTemplateLoading(new File("src/main/resources/template"));

        //指定多个目录
        //configuration.setDirectoryForTemplateLoading(new File("src/main/resources/templates"));

        // 设置模板文件使用的字符集
        configuration.setDefaultEncoding("utf-8");
        //时间格式
        configuration.setNumberFormat("0.######");

        //创建模版
        Template template= configuration.getTemplate("MainTemplate.java.ftl");

        //使用数据模型
        MainTemplateConfig mainTemplateConfig=new MainTemplateConfig();
        mainTemplateConfig.setAuthor(author);
        mainTemplateConfig.setOutputText(outPutText);
        mainTemplateConfig.setLoop(isLoop);

        Writer out = new FileWriter("myMainTemplate.html");

        template.process(mainTemplateConfig, out);

        // 生成文件后别忘了关闭
        out.close();
    }

    public static void main(String[] args) throws TemplateException, IOException {

        MainTemplate("作者","输出内容",false);
    }

}
