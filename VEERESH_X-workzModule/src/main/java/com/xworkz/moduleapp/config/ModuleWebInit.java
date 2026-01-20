package com.xworkz.moduleapp.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class ModuleWebInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    public ModuleWebInit(){
        System.out.println("ModuleWebInit object is created");
    }
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{ModuleConfiguration.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
}
