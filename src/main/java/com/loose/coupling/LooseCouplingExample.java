package com.loose.coupling;

import com.loose.coupling.UserManager;

public class LooseCouplingExample {

    public static void main(String[]args){
        UserDataProvider dataProvider = new UserDatabaseProvider();
        UserDataProvider webServiceProvider = new WebServiceDataProvider();
        UserManager userManagerWithDB = new UserManager(dataProvider);
        System.out.println(userManagerWithDB.getUserInfo());
        UserManager userManagerWithWS = new UserManager(webServiceProvider);
        System.out.println(userManagerWithWS.getUserInfo());

    }
}
