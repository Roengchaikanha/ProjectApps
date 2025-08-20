package com.example.projectapps;

import java.util.Date;

public class User {
    String Author;
    Date date;
    String context;

    void getSummary(){
        System.out.println(Author+":"+context+"("+date+")");
    }
}
