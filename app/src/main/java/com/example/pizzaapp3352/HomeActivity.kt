package com.example.pizzaapp3352

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView

class HomeActivity : AppCompatActivity() {
    private fun replaceFragment(fragment: Fragment){
        val fragmentManager = supportFragmentManager
        val fragmentTrx = fragmentManager.beginTransaction()
        fragmentTrx.replace(R.id.fragmentContainerView, fragment)
        fragmentTrx.commit()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //instance
        val txtAccount: TextView = findViewById(R.id.textViewMenuAccount)
        val txtMenu = findViewById<TextView>(R.id.textViewMenu)
        val txtTransaction = findViewById<TextView>(R.id.textViewMenuTransaction)
        val txtReport = findViewById<TextView>(R.id.textViewMenuReport)
        val fragmentContainer = findViewById<FragmentContainerView>(R.id.fragmentContainerView)

        //event menu saat di klik
        txtAccount.setOnClickListener {
            replaceFragment(AccountFragment())
        }

        //event menu saat di klik
        txtMenu.setOnClickListener {
            replaceFragment(MenuFragment())
        }

        //event menu saat di klik
        txtTransaction.setOnClickListener {
            replaceFragment(TransactionFragment())
        }

        //event menu saat di klik
        txtReport.setOnClickListener {
            replaceFragment(ReportFragment())
        }

    }
}