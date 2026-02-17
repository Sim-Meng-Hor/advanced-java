package OOP.Polymorphism;

import OOP.Polymorphism.Service;

public class ServiceImpl extends Service {
    @Override
    public void get (){
        System.out.println("From ServiceImpl");
    }
}