package com.example.pr17

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.ContentValues
import android.util.Log
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dbHelper = DBHelper(this)

        val etAnimal =
            findViewById<EditText>(R.id.editTextAnimalName)

        val etOwner =
            findViewById<EditText>(R.id.editTextAnimalName2)

        val etSize =
            findViewById<EditText>(R.id.editTextSize)

        val etWeight =
            findViewById<EditText>(R.id.editTextWeight)

        val btnAdd =
            findViewById<Button>(R.id.button1)

        val btnRead =
            findViewById<Button>(R.id.button2)

        val btnClear =
            findViewById<Button>(R.id.button3)

        btnAdd.setOnClickListener {

            val db = dbHelper.writableDatabase

            val cv = ContentValues()

            cv.put(
                "animal_name",
                etAnimal.text.toString()
            )

            cv.put(
                "owner_name",
                etOwner.text.toString()
            )

            cv.put(
                "size",
                etSize.text.toString().toIntOrNull() ?: 0
            )

            cv.put(
                "weight",
                etWeight.text.toString().toDoubleOrNull() ?: 0.0
            )

            val rowId =
                db.insert("animals", null, cv)

            Log.d("MY_DB", "Inserted ID = $rowId")
        }

        btnRead.setOnClickListener {

            val db = dbHelper.readableDatabase

            val cursor =
                db.query(
                    "animals",
                    null,
                    null,
                    null,
                    null,
                    null,
                    null
                )

            if (cursor.moveToFirst()) {

                do {

                    val id =
                        cursor.getInt(
                            cursor.getColumnIndexOrThrow("id")
                        )

                    val animal =
                        cursor.getString(
                            cursor.getColumnIndexOrThrow("animal_name")
                        )

                    val owner =
                        cursor.getString(
                            cursor.getColumnIndexOrThrow("owner_name")
                        )

                    val size =
                        cursor.getInt(
                            cursor.getColumnIndexOrThrow("size")
                        )

                    val weight =
                        cursor.getDouble(
                            cursor.getColumnIndexOrThrow("weight")
                        )

                    Log.d(
                        "MY_DB",
                        "ID=$id, Animal=$animal, Owner=$owner, Size=$size, Weight=$weight"
                    )

                } while (cursor.moveToNext())
            }

            cursor.close()
        }

        btnClear.setOnClickListener {

            val db = dbHelper.writableDatabase

            val deleted =
                db.delete(
                    "animals",
                    null,
                    null
                )

            Log.d(
                "MY_DB",
                "Deleted rows = $deleted"
            )
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}