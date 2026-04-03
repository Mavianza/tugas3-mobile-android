package com.example.tugas3

import android.os.Parcel
import android.os.Parcelable

data class UserData(
    val nama: String,
    val nim: String,
    val prodi: String,
    val jenisKelamin: String,
    val hobi: List<String>
) : Parcelable {

    constructor(parcel: Parcel) : this(
        nama = parcel.readString() ?: "",
        nim = parcel.readString() ?: "",
        prodi = parcel.readString() ?: "",
        jenisKelamin = parcel.readString() ?: "",
        hobi = parcel.createStringArrayList() ?: emptyList()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nama)
        parcel.writeString(nim)
        parcel.writeString(prodi)
        parcel.writeString(jenisKelamin)
        parcel.writeStringList(hobi)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<UserData> {
        override fun createFromParcel(parcel: Parcel): UserData = UserData(parcel)
        override fun newArray(size: Int): Array<UserData?> = arrayOfNulls(size)
    }
}