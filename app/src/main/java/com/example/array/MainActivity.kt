package com.example.array

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Populate sample data
        val arrayOfUsers = ArrayList<User>()
        arrayOfUsers.add(User("Nathan", "San Diego"))
        arrayOfUsers.add(User("Jane", "San Francisco"))
        arrayOfUsers.add(User("John", "New York"))
        arrayOfUsers.add(User("Emily", "Los Angeles"))
        arrayOfUsers.add(User("Michael", "Chicago"))

        // 2. Create the adapter to convert the array to views
        val adapter = UsersAdapter(this, arrayOfUsers)

        // 3. Attach the adapter to a ListView
        val listView: ListView = findViewById(R.id.lvItems)
        listView.adapter = adapter
    }
}
