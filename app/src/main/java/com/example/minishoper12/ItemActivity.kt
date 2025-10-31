package com.example.minishoper12

import android.content.Intent
import android.widget.ListView
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Toast

class ItemActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item)

        val listViewItems = findViewById<ListView>(R.id.listViewItems)
        // Récupérer la catégorie envoyée
        val categoryName = intent.getStringExtra("category_name")
        // Sélectionner le tableau correspondant
        val itemsArray = when (categoryName) {
            "Téléphone" -> R.array.typetelephone
            "Casque bluetooth" -> R.array.typecasque
            "Montre connectée" -> R.array.typemontre
            else -> R.array.typetelephone // par défaut
        }

        val items = resources.getStringArray(itemsArray)

        // Créer l’adaptateur pour la ListView
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        listViewItems.adapter = adapter
        listViewItems.setOnItemClickListener { parent, _, position, _ ->
            val item = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "article sélectionné : $item", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("item_name", item) // envoyer le nom de l'item
            startActivity(intent)
        }

        val btnRetour = findViewById<Button>(R.id.btnRetour)
        btnRetour.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    } }


