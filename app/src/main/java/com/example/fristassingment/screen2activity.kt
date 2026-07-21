package com.example.fristassingment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class screen2activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_screen2)

        // 1. Fix Layout Overlapping with Top System Status Bar
        val mainLayout = findViewById<View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. Find Dashboard Components from Layout XML File
        val ai = findViewById<CardView>(R.id.cardView1)
        val ml = findViewById<CardView>(R.id.cardView2)
        val sw = findViewById<CardView>(R.id.cardView3)
        val app = findViewById<CardView>(R.id.cardView4)
        val cyber = findViewById<CardView>(R.id.cardView5)
        val data = findViewById<CardView>(R.id.cardView6)
        val contact = findViewById<Button>(R.id.btnhelp)

        // 3. Set Up Card Click Listeners with Your URLs
        ai.setOnClickListener { openUrl("https://www.ibm.com/think/topics/artificial-intelligence") }
        ml.setOnClickListener { openUrl("https://www.ibm.com/think/topics/machine-learning") }
        sw.setOnClickListener { openUrl("https://www.ibm.com/think/topics/software-development") }
        app.setOnClickListener { openUrl("https://www.ibm.com/think/topics/mobile-application-development") }
        cyber.setOnClickListener { openUrl("https://www.ibm.com/think/topics/cybersecurity") }
        data.setOnClickListener { openUrl("https://www.ibm.com/think/topics/big-data-analytics") }

        // 4. Set Up Contact Us Click Listener
        contact.setOnClickListener {
            showContactDialog()
        }
    }

    // Opens explicit URLs and forces the Android system app choice menu tray
    private fun openUrl(url: String) {
        val baseIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        val chooserIntent = Intent.createChooser(baseIntent, "Open website with:")
        startActivity(chooserIntent)
    }

    // Shows a pop-up option selection menu anchored right directly onto your button
    private fun showContactDialog() {
        val contactButton = findViewById<Button>(R.id.btnhelp)
        val popupMenu = PopupMenu(this, contactButton)

        popupMenu.menu.add(0, 0, 0, "✉️ Email Support")
        popupMenu.menu.add(0, 1, 1, "📞 Call Helpline")

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                0 -> {
                    sendEmail()
                    true
                }
                1 -> {
                    makeCall()
                    true
                }
                else -> false
            }
        }
        popupMenu.show()
    }

    // Fires system apps intent to handle automated email fields safely
    private fun sendEmail() {
        val baseIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf("support@example.com")) // Change to your support email address
            putExtra(Intent.EXTRA_SUBJECT, "App Support Request")
        }
        val chooserIntent = Intent.createChooser(baseIntent, "Send mail via:")
        if (baseIntent.resolveActivity(packageManager) != null) {
            startActivity(chooserIntent)
        }
    }

    // Automatically copies phone numbers directly into native keypad dial tools
    private fun makeCall() {
        val phoneNumber = "198" // Change to your support phone number
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
        startActivity(intent)
    }
}
