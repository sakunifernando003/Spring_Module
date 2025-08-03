package org.example.bean;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class MyConnection implements DisposableBean, BeanNameAware , BeanFactoryAware, ApplicationContextAware, InitializingBean {


    //the state of insatantiation
    public MyConnection() {
        System.out.println("MyConnection constructor");
    }

    //there is no method to find state of populate properties


    //bean name aware -> bean ID
    @Override
    public void setBeanName(String name) {
        System.out.println("MyConnection.setBeanName");

    }


    //add DI to bean
    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        System.out.println("MyConnection.setBeanFactory");
    }

    //AOP & DP
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("MyConnection.setApplicationContext");
    }

    //complete bean
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("MyConnection.afterPropertiesSet");
    }

    //context close and remove all available beans from context
    @Override
    public void destroy() throws Exception {
        System.out.println("MyConnection is destroyed");
    }



}
