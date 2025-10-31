package com.example.minishoper12

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val textViewName = findViewById<TextView>(R.id.textItemName)
        val textViewDescription = findViewById<TextView>(R.id.textItemDescription)
        val textViewPrice = findViewById<TextView>(R.id.textItemPrice)
        val imageViewItem = findViewById<ImageView>(R.id.imageItem)

        // Récupérer le nom de l'item envoyé depuis ItemActivity
        val itemName = intent.getStringExtra("item_name")
        when (itemName) {
            "iPhone" -> {
                textViewName.text = "iPhone 17 pro max"
                textViewDescription.text =
                    "L'iPhone 17 Pro Max est un téléphone haut de gamme avec un écran Super Retina XDR de 6,9 pouces, une puce A19 Pro refroidie par vapeur, un triple appareil photo de 48 MP avec un zoom optique étendu et un design unibody en aluminium."
                textViewPrice.text = "5050TND"
                imageViewItem.setImageResource(R.drawable.iphone)
            }

            "Samsung" -> {
                textViewName.text = "Samsung Galaxy S25 Ultra"
                textViewDescription.text =
                    "Lancé le début de cette année 2025, le Galaxy S25 Ultra sera le smartphone le plus haut de gamme de Samsung."
                textViewPrice.text = "6000TND"
                imageViewItem.setImageResource(R.drawable.samsung)
            }

            "Huawei" -> {
                textViewName.text = "HUAWEI Pura 80 Pro"
                textViewDescription.text = "HUAWEI Pura 80 Pro"
                textViewPrice.text = " 4 400,00TND"
                imageViewItem.setImageResource(R.drawable.huawei)
            }

            "JBL" -> {
                textViewName.text = "JBL"
                textViewDescription.text =
                    "Micro Casque JBL Tune T510 Bluetooth Bleu - SpaceNet Tunisie"
                textViewPrice.text = " 2900,00TND"
                imageViewItem.setImageResource(R.drawable.casque)
            }

            "Sony" -> {
                textViewName.text = "Sony"
                textViewPrice.text = " 500,00TND"
                textViewDescription.text = "Casque sans fil Bluetooth Sony WH-CH500 / Noir"
                imageViewItem.setImageResource(R.drawable.casquee)
            }

            "Bose" -> {
                textViewName.text = "Bose"
                textViewDescription.text =
                    "Casque Bose Noise Cancelling Headphones 700 Tunisie chez Tunisiatech"
                textViewPrice.text = " 500,00TND"
                imageViewItem.setImageResource(R.drawable.bose)
            }

            "Apple Watch" -> {
                textViewName.text = "Apple watch "
                textViewDescription.text =
                    "Apple Watch Series 9 - Caractéristiques techniques - Assistance Apple (CM)"
                textViewPrice.text = " 700,00TND"
                imageViewItem.setImageResource(R.drawable.applewatch)
            }

            "Fitbit" -> {
                textViewName.text = "Fitbit"
                textViewDescription.text =
                    "Fitbit Versa Smart Watch, GrisArgent Aluminium avec Plusieurs Bandes"
                textViewPrice.text = " 280,00TND"
                imageViewItem.setImageResource(R.drawable.fitbit)
            }

            "Garmin" -> {
                textViewName.text = "Garmin"
                textViewDescription.text =
                    "Smart Watch Garmin Mixte Vivoactive 5 Au Meilleur Prix En Tunisie"
                textViewPrice.text = " 389,00TND"
                imageViewItem.setImageResource(R.drawable.garmin)
            }
        }
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        btnRetour.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
