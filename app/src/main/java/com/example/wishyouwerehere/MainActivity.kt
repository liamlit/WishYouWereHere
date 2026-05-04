package com.example.wishyouwerehere

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.databinding.ActivityMainBinding

/**
 * MainActivity shows a 2x2 grid of location cards.
 * Tapping any card launches DetailActivity, passing the Location as a Parcelable via Intent.
 */
class MainActivity : AppCompatActivity() {

    // View Binding — gives type-safe access to all views in activity_main.xml
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Build the in-memory list of locations (no disk storage)
        val locations = buildLocations()

        // Bind each location to its card using a helper function to avoid repeated code
        bindCard(
            location    = locations[0],
            imageView   = binding.image1,
            textName    = binding.textName1,
            ratingBar   = binding.rating1
        )
        bindCard(
            location    = locations[1],
            imageView   = binding.image2,
            textName    = binding.textName2,
            ratingBar   = binding.rating2
        )
        bindCard(
            location    = locations[2],
            imageView   = binding.image3,
            textName    = binding.textName3,
            ratingBar   = binding.rating3
        )
        bindCard(
            location    = locations[3],
            imageView   = binding.image4,
            textName    = binding.textName4,
            ratingBar   = binding.rating4
        )
    }

    /**
     * Populates a single card's views and sets a click listener to open DetailActivity.
     * Extracted into a function to avoid repeating the same logic four times.
     */
    private fun bindCard(
        location: Location,
        imageView: ImageView,
        textName: TextView,
        ratingBar: RatingBar
    ) {
        // Populate card views
        imageView.setImageResource(location.imageResId)
        textName.text   = location.name
        ratingBar.rating = location.rating

        // Tapping the image launches DetailActivity with this location's data
        imageView.setOnClickListener {
            openDetail(location)
        }
    }

    /**
     * Creates an explicit Intent targeting DetailActivity and attaches
     * the Location object as a Parcelable extra, then starts the activity.
     */
    private fun openDetail(location: Location) {
        // apply{} scope function — configures the Intent before using it
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(EXTRA_LOCATION, location)
        }
        startActivity(intent)
    }

    /**
     * Builds the four Location objects held in memory.
     * Images must be added to res/drawable/ with matching names.
     */
    private fun buildLocations(): List<Location> = listOf(
        Location(
            name        = getString(R.string.location_uluru),
            city        = getString(R.string.city_uluru),
            lastVisited = getString(R.string.visited_uluru),
            rating      = 5.0f,
            isFavourite = true,
            imageResId  = R.drawable.uluru
        ),
        Location(
            name        = getString(R.string.location_gbr),
            city        = getString(R.string.city_gbr),
            lastVisited = getString(R.string.visited_gbr),
            rating      = 5.0f,
            isFavourite = true,
            imageResId  = R.drawable.great_barrier_reef
        ),
        Location(
            name        = getString(R.string.location_opera),
            city        = getString(R.string.city_opera),
            lastVisited = getString(R.string.visited_opera),
            rating      = 4.0f,
            isFavourite = false,
            imageResId  = R.drawable.sydney_opera_house
        ),
        Location(
            name        = getString(R.string.location_apostles),
            city        = getString(R.string.city_apostles),
            lastVisited = getString(R.string.visited_apostles),
            rating      = 4.0f,
            isFavourite = true,
            imageResId  = R.drawable.twelve_apostles
        )
    )

    companion object {
        // Key used to attach/retrieve the Location Parcelable from the Intent
        const val EXTRA_LOCATION = "extra_location"
    }
}
