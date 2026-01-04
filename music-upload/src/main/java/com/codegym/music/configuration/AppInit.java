package com.codegym.music.configuration;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[]{};
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{
                AppConfiguration.class    // nạp cấu hình MVC
        };
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{ "/" };
    }

    // ----------- Cấu hình upload file -----------
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(
                new MultipartConfigElement(
                        "",            // folder tạm
                        50 * 1024 * 1024,  // 50MB/file
                        50 * 1024 * 1024,  // tổng 50MB
                        0                 // lưu toàn bộ xuống disk
                )
        );
    }
}
