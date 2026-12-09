package com.example.projektaplikacjimobilnej_w4i5.model

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class Person(
    val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val birthDate: String,
    val phone: String,
    val email: String,
    val address: String,
)

class DatabaseModel(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "personal_data.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_PEOPLE = "people"
        private const val COL_ID = "id"
        private const val COL_FIRST_NAME = "first_name"
        private const val COL_LAST_NAME = "last_name"
        private const val COL_BIRTH_DATE = "birth_date"
        private const val COL_PHONE = "phone"
        private const val COL_EMAIL = "email"
        private const val COL_ADDRESS = "address"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_PEOPLE (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_FIRST_NAME TEXT NOT NULL,
                $COL_LAST_NAME TEXT NOT NULL,
                $COL_BIRTH_DATE TEXT NOT NULL,
                $COL_PHONE TEXT NOT NULL,
                $COL_EMAIL TEXT NOT NULL,
                $COL_ADDRESS TEXT NOT NULL
            ) """
            .trimIndent()
        db.execSQL(createTableQuery)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PEOPLE")
        onCreate(db)
    }

    fun addPerson(person: Person): Long {
        val values = ContentValues().apply {
            put(COL_FIRST_NAME, person.firstName)
            put(COL_LAST_NAME, person.lastName)
            put(COL_BIRTH_DATE, person.birthDate)
            put(COL_PHONE, person.phone)
            put(COL_EMAIL, person.email)
            put(COL_ADDRESS, person.address)
        }
        return writableDatabase.insert(TABLE_PEOPLE, null, values)
    }

    fun getAllPeople(): List<Person> {
        val list = mutableListOf<Person>()
        val cursor = readableDatabase.query(
            TABLE_PEOPLE,
            null,
            null,
            null,
            null,
            null,
            "$COL_ID DESC"
        )

        cursor.use {
            while (it.moveToNext()) {
                list.add(
                    Person(
                        id = it.getLong(it.getColumnIndexOrThrow(COL_ID)),
                        firstName = it.getString(it.getColumnIndexOrThrow(COL_FIRST_NAME)),
                        lastName = it.getString(it.getColumnIndexOrThrow(COL_LAST_NAME)),
                        birthDate = it.getString(it.getColumnIndexOrThrow(COL_BIRTH_DATE)),
                        phone = it.getString(it.getColumnIndexOrThrow(COL_PHONE)),
                        email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL)),
                        address = it.getString(it.getColumnIndexOrThrow(COL_ADDRESS))
                    )
                )
            }
        }
        return list
    }


    fun deletePerson(id: Long): Int {
        return writableDatabase.delete(
            TABLE_PEOPLE,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )
    }
}