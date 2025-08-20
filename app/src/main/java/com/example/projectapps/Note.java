package com.example.projectapps;

import java.util.Date;

public class Note {
    String title;
    Date createdDate;
    String context;

    void getsummary(){
        System.out.println(title+":"+context+"("+createdDate+")");
    }
}
