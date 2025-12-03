package com.bmkg.retrofit

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bmkg.retrofit.model.Location
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.lang.Exception
import java.util.ArrayList

class MainActivity : AppCompatActivity() {
    var rvLokasi: RecyclerView? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        rvLokasi = findViewById(R.id.rvLokasi)
        rvLokasi.setLayoutManager(LinearLayoutManager(this))
        val list: List<Location> = loadLocations()
        val adapter = LocationAdapter(list) { loc ->
            val intent = Intent(this@MainActivity, WeatherActivity::class.java)
            intent.putExtra("kode_wilayah", loc.getCode())
            startActivity(intent)
        }
        rvLokasi.setAdapter(adapter)
    }

    private fun loadLocations(): List<Location> {
        var list: List<Location> = ArrayList<Location>()
        try {
            val `is` = assets.open("lokasi.json")
            val size = `is`.available()
            val buffer = ByteArray(size)
            `is`.read(buffer)
            `is`.close()
            val json = String(buffer, "UTF-8")
            val gson = Gson()
            val listType = object : TypeToken<List<Location?>?>() {}.type
            list = gson.fromJson<List<Location>>(json, listType)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }
}