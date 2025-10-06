package com.aj.api_integration


import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.aj.api_integration.model.CalendarificResponse
import com.aj.api_integration.net.CalendarificApi
import com.aj.api_integration.net.Network
import com.aj.api_integration.ui.HolidaysAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var api: CalendarificApi
    private lateinit var adapter: HolidaysAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        api = Network.retrofit.create(CalendarificApi::class.java)
        adapter = HolidaysAdapter()

        val rv = findViewById<RecyclerView>(R.id.rvHolidays)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        val btn = findViewById<Button>(R.id.btnLoad)
        btn.setOnClickListener {
            loadZA2025()
        }
    }

    private fun loadZA2025() {
        // Minimal params: country & year.
        api.getHolidays(country = "ZA", year = 2025)
            .enqueue(object : Callback<CalendarificResponse> {
                override fun onResponse(
                    call: Call<CalendarificResponse>,
                    response: Response<CalendarificResponse>
                ) {
                    if (response.isSuccessful) {
                        val list = response.body()?.response?.holidays ?: emptyList()
                        adapter.setData(list)
                        if (list.isEmpty()) {
                            Toast.makeText(this@MainActivity, "No holidays found.", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@MainActivity, "HTTP ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<CalendarificResponse>, t: Throwable) {
                    Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}