package com.example.sqliteapp

import android.content.ContentValues
import android.os.Bundle
import android.provider.BaseColumns
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dbHelper = UserDbHelper(this)
        val db = dbHelper.writableDatabase

        // Insertar
        val values = ContentValues().apply {
            put(UserContract.UserEntry.COLUMN_NAME_NAME, "Juan")
            put(UserContract.UserEntry.COLUMN_NAME_EMAIL, "juan@example.com")
        }
        val newRowId = db.insert(UserContract.UserEntry.TABLE_NAME, null, values)
        Log.d("SQLiteDemo", "Fila insertada con ID: $newRowId")

        // Seleccionar
        val cursor = db.query(
            UserContract.UserEntry.TABLE_NAME,
            arrayOf(BaseColumns._ID,
                UserContract.UserEntry.COLUMN_NAME_NAME,
                UserContract.UserEntry.COLUMN_NAME_EMAIL),
            null, null, null, null, null
        )
        with(cursor) {
            while (moveToNext()) {
                val userId = getLong(getColumnIndexOrThrow(BaseColumns._ID))
                val name = getString(getColumnIndexOrThrow(UserContract.UserEntry.COLUMN_NAME_NAME))
                val email = getString(getColumnIndexOrThrow(UserContract.UserEntry.COLUMN_NAME_EMAIL))
                Log.d("SQLiteDemo", "Usuario: $userId - $name - $email")
            }
        }
        cursor.close()

        // Actualizar
        val updateValues = ContentValues().apply {
            put(UserContract.UserEntry.COLUMN_NAME_NAME, "Juan Actualizado")
        }
        val count = db.update(
            UserContract.UserEntry.TABLE_NAME,
            updateValues,
            "${UserContract.UserEntry.COLUMN_NAME_EMAIL} = ?",
            arrayOf("juan@example.com")
        )
        Log.d("SQLiteDemo", "Filas actualizadas: $count")

        // Borrar
        val deletedRows = db.delete(
            UserContract.UserEntry.TABLE_NAME,
            "${UserContract.UserEntry.COLUMN_NAME_NAME} = ?",
            arrayOf("Juan Actualizado")
        )
        Log.d("SQLiteDemo", "Filas eliminadas: $deletedRows")
    }
}
