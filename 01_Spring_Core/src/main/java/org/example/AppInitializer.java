package org.example;

import org.example.bean.MyConnection;
import org.example.bean.SpringBean;
import org.example.bean.TestBean1;
import org.example.bean.TestBean2;
import org.example.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppInitializer {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(AppConfig.class);
        context.refresh();

        TestBean1 testBean1 = context.getBean( TestBean1.class);
        TestBean2 testBean2 = context.getBean( TestBean2.class);
        System.out.println(testBean1);
        System.out.println(testBean2);

        MyConnection myConnection1 = context.getBean( MyConnection.class);
        MyConnection MyConnection2 = context.getBean( MyConnection.class);
        System.out.println(myConnection1);
        System.out.println(MyConnection2);












//
//        MyConnection myConnection=context.getBean(MyConnection.class);
//        System.out.println(myConnection);
//
//        //beanid--> bean method name
//        MyConnection myConnection2=(MyConnection)  context.getBean("sakuni");
//        System.out.println(myConnection2);
//
//        //beanId+class Name
//        MyConnection myConnection3 = (MyConnection)  context.getBean("sakuni",MyConnection.class);
//        System.out.println(myConnection3);

        

//        //class name
//        SpringBean springBean = context.getBean(SpringBean.class);
//        System.out.println(springBean);
//
//        //Bean Id
//        SpringBean springBean1 = (SpringBean) context.getBean("springBean") ;
//        System.out.println(springBean1);
//        TestBean1 testBean1 = (TestBean1) new TestBean1();


//        TestBean1 testBean1 = context.getBean(TestBean1.class);
//        System.out.println(testBean1);

//
//        Runtime.getRuntime().addShutdownHook(new Thread() {
//
//            @Override
//            public void run() {
//                context.close();
//            }
//        });


        context.registerShutdownHook();


//        TestBean2 testBean2 = context.getBean(TestBean2.class);
//        System.out.println(testBean2);






    }
}