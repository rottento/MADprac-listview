package com.example.madprac_listview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contactList = findViewById(R.id.contactList);

        ArrayList<String> contacts = new ArrayList<>();

        contacts.add("Vidhi - 9876543210");
        contacts.add("Poonam - 9876543211");
        contacts.add("Rahul - 9876543212");
        contacts.add("Niyati - 9876543213");
        contacts.add("Kiran - 9876543214");
        contacts.add("Janki - 9876543215");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                MainActivity.this,
                android.R.layout.simple_list_item_1,
                contacts
        );

        contactList.setAdapter(adapter);
    }
}
 