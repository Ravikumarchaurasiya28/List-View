package com.ravi.listview;

import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    String[] arr = {"Hello", "I", "Am", "Ravi", "Kumar", "Chourasiya", "I", "Am", "A", "Engineering", "Student",
            "I", "Am", "A", "Student", "I", "Am", "A", "Student"};
    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listView);
        //Using inbuilt adapter
//        ArrayAdapter ad = new ArrayAdapter(this, android.R.layout.simple_list_item_1, arr);
//        listView.setAdapter(ad);
        //using custom adapter
        RaviAdapter rd = new RaviAdapter(this, R.layout.ravi_layout, arr);
        listView.setAdapter(rd);

    }
}