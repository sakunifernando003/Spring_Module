package org.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Test2 {

    //property injection
    @Autowired
    DI di;


//
//    public Test2(DI di) {
//        //constructor thru injection
//        this.di = di;
//
//    }
    public void test() {
        di.sayHello();
    }

    public DI getDi() {
        return di;
    }

    @Autowired
    public void setterMethodDi(DI di) {
        this.di = di;
    }


    public void injected(DI test1) {

        this.di  = test1;
    }

}
