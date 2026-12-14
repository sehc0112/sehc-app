package com.sehc.launcher

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val listView = ListView(this).apply {
            setBackgroundColor(Color.BLACK)
            divider = null
        }

        val apps = packageManager.getInstalledApplications(PackageManager.MATCH_ALL)
            .filter { packageManager.getLaunchIntentForPackage(it.packageName) != null }
            .map { packageManager.getApplicationLabel(it).toString() to it.packageName }
            .sortedBy { it.first.lowercase() }

        val names = apps.map { it.first }
        listView.adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, names) {
            override fun getView(position: Int, convertView: ViewGroup?, parent: ViewGroup): TextView {
                val view = super.getView(position, convertView, parent) as TextView
                view.setBackgroundColor(Color.BLACK)
                view.setTextColor(Color.WHITE)
                view.textSize = 20f
                view.setPadding(48, 32, 48, 32)
                return view
            }
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val packageName = apps[position].second
            val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
            if (launchIntent != null) {
                startActivity(launchIntent)
            }
        }

        setContentView(listView)
    }

    override fun onBackPressed() {
        // Evita salir del launcher con el botón atrás
    }
}
