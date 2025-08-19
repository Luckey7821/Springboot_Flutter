package com.spring.config;

import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // ✅ CORS Configuration
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns("http://localhost:*")  // ✅ correct for Flutter web (dynamic ports)
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
    }
    

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path uploadDir = Paths.get("uploads/photos"); //pictures are stored
        String uploadPath = uploadDir.toFile().getAbsolutePath();

        registry.addResourceHandler("/photos/**") // URL  access /photos/ 
                .addResourceLocations("file:" + uploadPath + "/");
    }

//    // ✅ Static Resource Mapping
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        Path uploadDir = Paths.get("uploads"); // folder in project root
//        String uploadPath = uploadDir.toFile().getAbsolutePath();
//
//        registry.addResourceHandler("/uploads/**")
//                .addResourceLocations("file:" + uploadPath + "/");
//    }
}
