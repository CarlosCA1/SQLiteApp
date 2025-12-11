package com.example.sqliteapp

import android.provider.BaseColumns

// Define el esquema de la tabla
object UserContract {
    object UserEntry : BaseColumns {
        const val TABLE_NAME = "users"
        const val COLUMN_NAME_NAME = "name"
        const val COLUMN_NAME_EMAIL = "email"
    }
}
