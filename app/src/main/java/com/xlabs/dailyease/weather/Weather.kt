package com.xlabs.dailyease.weather

import com.xlabs.dailyease.R
import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Bundle
import android.provider.Settings
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.xlabs.dailyease.databinding.ActivityWeatherBinding
import com.xlabs.dailyease.weather.api.ApiInterface
import com.xlabs.dailyease.weather.api.WeatherApp
import com.google.android.gms.location.*
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory
import java.text.SimpleDateFormat
import java.util.*

class Weather : AppCompatActivity() {

    private lateinit var binding: ActivityWeatherBinding
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val API_KEY = "f695cf9b00cb0de4ef3f0f7e0586c572"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWeatherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        checkLocationPermission()
        searchCity()
    }

    //  PERMISSION

    private fun checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {

            if (isLocationEnabled()) {
                getCurrentLocation()
            } else {
                showLocationEnableDialog()
            }

        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == 100 &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {

            if (isLocationEnabled()) {
                getCurrentLocation()
            } else {
                showLocationEnableDialog()
            }

        } else {
            Toast.makeText(this, "Permission denied, showing default city", Toast.LENGTH_SHORT).show()
            featchWeatherData("Nepal")
        }
    }

    //  LOCATION

    private fun isLocationEnabled(): Boolean {
        val locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
    }

    private fun showLocationEnableDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Enable Location")
        builder.setMessage("Location is required to get your current weather.")

        builder.setPositiveButton("Turn ON") { _, _ ->
            startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
            featchWeatherData("Nepal")
        }

        builder.setCancelable(false)
        builder.show()
    }

    private fun getCurrentLocation() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) return

        Toast.makeText(this, "Location...", Toast.LENGTH_SHORT).show()

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location ->

                if (location != null) {
                    fetchWeatherByLocation(location.latitude, location.longitude)
                } else {
                    requestNewLocation() //  FIX
                }
            }
            .addOnFailureListener {
                requestNewLocation()
            }
    }


    private fun requestNewLocation() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            1000
        ).setMaxUpdates(1).build()

        val locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val location = result.lastLocation

                if (location != null) {
                    fetchWeatherByLocation(location.latitude, location.longitude)
                } else {
                    Toast.makeText(this@Weather, "Unable to fetch location", Toast.LENGTH_SHORT).show()
                    featchWeatherData("Nepal")
                }

                fusedLocationClient.removeLocationUpdates(this)
            }
        }

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            mainLooper
        )
    }

    //  Auto refresh after returning from settings
    override fun onResume() {
        super.onResume()

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            if (isLocationEnabled()) {
                getCurrentLocation()
            }
        }
    }

    //  SEARCH

    private fun searchCity() {
        val searchView = binding.searchView
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    featchWeatherData(query)
                }
                return true
            }

            override fun onQueryTextChange(newText: String?) = true
        })
    }

    //  API

    private fun getApi(): ApiInterface {
        return Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiInterface::class.java)
    }

    private fun featchWeatherData(cityName: String) {
        getApi().getWeatherData(cityName, API_KEY, "metric")
            .enqueue(weatherCallback(cityName))
    }

    private fun fetchWeatherByLocation(lat: Double, lon: Double) {
        getApi().getWeatherByLatLon(lat, lon, API_KEY, "metric")
            .enqueue(weatherCallback(null))
    }

    private fun weatherCallback(cityInput: String?): Callback<WeatherApp> {
        return object : Callback<WeatherApp> {

            override fun onResponse(call: Call<WeatherApp>, response: Response<WeatherApp>) {

                val data = response.body() ?: return

                val condition = data.weather.firstOrNull()?.main ?: "Unknown"

                binding.temp.text = "${data.main.temp} °C"
                binding.weather.text = condition
                binding.maxTemp.text = "Max Temp: ${data.main.temp_max} °C"
                binding.minTemp.text = "Min Temp: ${data.main.temp_min} °C"
                binding.humidity.text = "${data.main.humidity} %"
                binding.wind.text = "${data.wind.speed} m/s"
                binding.sunrise.text = time(data.sys.sunrise.toLong())
                binding.sunset.text = time(data.sys.sunset.toLong())
                binding.sea.text = "${data.main.pressure} hPa"
                binding.condition.text = condition
                binding.day.text = dayName()
                binding.date.text = date()
                binding.cityName.text = cityInput ?: data.name

                changeImageAccordingToWeatherCondition(condition)
            }

            override fun onFailure(call: Call<WeatherApp>, t: Throwable) {
                Toast.makeText(this@Weather, "Failed to load data", Toast.LENGTH_SHORT).show()
            }
        }
    }

    //  UI

    private fun changeImageAccordingToWeatherCondition(conditions: String) {
        when (conditions) {

            "Clear", "Sunny" -> {
                binding.root.setBackgroundResource(R.drawable.suny_cg)
                binding.lottieAnimationView.setAnimation(R.raw.sun)
            }

            "Clouds", "Mist", "Fog" -> {
                binding.root.setBackgroundResource(R.drawable.cloudy_cg)
                binding.lottieAnimationView.setAnimation(R.raw.cloud)
            }

            "Rain", "Drizzle" -> {
                binding.root.setBackgroundResource(R.drawable.rainy_cg)
                binding.lottieAnimationView.setAnimation(R.raw.rain)
            }

            "Snow" -> {
                binding.root.setBackgroundResource(R.drawable.snow_cg)
                binding.lottieAnimationView.setAnimation(R.raw.snow)
            }

            else -> {
                binding.root.setBackgroundResource(R.drawable.suny_cg)
                binding.lottieAnimationView.setAnimation(R.raw.sun)
            }
        }

        binding.lottieAnimationView.playAnimation()
    }

    //  UTIL

    private fun dayName(): String {
        return SimpleDateFormat("EEEE", Locale.getDefault()).format(Date())
    }

    private fun time(timestamp: Long): String {
        return SimpleDateFormat("HH:mm", Locale.getDefault())
            .format(Date(timestamp * 1000))
    }

    private fun date(): String {
        return SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
            .format(Date())
    }
}