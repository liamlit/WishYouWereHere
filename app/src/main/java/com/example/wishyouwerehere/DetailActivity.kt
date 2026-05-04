package com.example.wishyouwerehere

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.MainActivity.Companion.EXTRA_LOCATION
import com.example.wishyouwerehere.databinding.ActivityDetailBinding

/**
 * DetailActivity displays full information about a single Location.
 * It receives a Location Parcelable from MainActivity via an Intent extra.
 * The Switch widget reflects the isFavourite value set on activity creation.
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Show a back arrow in the toolbar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Retrieve the Parcelable Location from the Intent
        // Uses the API-33 typed method on newer devices, falls back for API 24+
        val location: Location? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_LOCATION, Location::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_LOCATION)
        }

        // let{} — only populate views if the location was received successfully (null-safe)
        location?.let { populateViews(it) }
    }

    /**
     * Populates all Detail Activity views from the received Location object.
     * Uses with{} scope function to avoid repeating 'binding.' on every line.
     */
    private fun populateViews(location: Location) {
        with(binding) {
            imageDetail.setImageResource(location.imageResId)
            textDetailName.text    = location.name
            textDetailCity.text    = location.city
            textDetailVisited.text = location.lastVisited
            ratingBarDetail.rating = location.rating

            // Switch — set BEFORE the user can interact so it reflects the correct value
            switchFavourite.isChecked = location.isFavourite
        }

        // Update the toolbar title to show the location name
        supportActionBar?.title = location.name
    }

    // Handles the Up/Back button in the toolbar
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
