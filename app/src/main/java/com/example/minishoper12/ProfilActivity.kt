package com.example.minishoper12
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)
        val listView = findViewById<ListView>(R.id.listViewArticles)
        // Charger le tableau de pays défini dans strings.xml
        val countries = resources.getStringArray(R.array.articles)
        // Créer l’adaptateur : lie les données au ListView
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, countries)
        listView.adapter = adapter
        // Gérer le clic sur un élément
        listView.setOnItemClickListener { parent, _, position, _ ->
            val item = parent.getItemAtPosition(position).toString()
            Toast.makeText(this, "article sélectionné : $item", Toast.LENGTH_SHORT).show()
            val category = parent.getItemAtPosition(position).toString()
            val intent = Intent(this, ItemActivity::class.java)
            intent.putExtra("category_name", category)
            startActivity(intent)

        }
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        btnRetour.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }


}