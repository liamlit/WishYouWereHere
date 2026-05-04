package com.example.wishyouwerehere

import android.os.Parcel
import android.os.Parcelable

/**
 * Data model representing a travel location.
 * Implements Parcelable so it can be passed between Activities in an Intent.
 * Data is kept in memory only — never written to disk.
 *
 * @param name         Display name of the location (e.g. "Uluru")
 * @param city         City / state / country context
 * @param lastVisited  Plain-text date of last visit
 * @param rating       Star rating from 0.0 to 5.0
 * @param isFavourite  Whether the user has marked this as a favourite
 * @param imageResId   Drawable resource ID for the location photo
 */
data class Location(
    val name: String,
    val city: String,
    val lastVisited: String,
    val rating: Float,
    val isFavourite: Boolean,
    val imageResId: Int
) : Parcelable {

    // Reads the fields back from a Parcel in the same order they were written
    constructor(parcel: Parcel) : this(
        name        = parcel.readString() ?: "",
        city        = parcel.readString() ?: "",
        lastVisited = parcel.readString() ?: "",
        rating      = parcel.readFloat(),
        isFavourite = parcel.readByte() != 0.toByte(),
        imageResId  = parcel.readInt()
    )

    // Writes each field to the Parcel in a fixed order
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(name)
        parcel.writeString(city)
        parcel.writeString(lastVisited)
        parcel.writeFloat(rating)
        parcel.writeByte(if (isFavourite) 1 else 0)
        parcel.writeInt(imageResId)
    }

    override fun describeContents(): Int = 0

    // Required CREATOR factory used by Android to recreate the object from a Parcel
    companion object CREATOR : Parcelable.Creator<Location> {
        override fun createFromParcel(parcel: Parcel): Location = Location(parcel)
        override fun newArray(size: Int): Array<Location?> = arrayOfNulls(size)
    }
}