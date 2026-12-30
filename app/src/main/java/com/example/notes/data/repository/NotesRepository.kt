package com.example.notes.data.repository

import android.content.Context
import com.example.notes.data.model.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

private const val KEY_NOTES = "notes"

class NotesRepository(context: Context) {
    private val preferences =
        context.applicationContext.getSharedPreferences("notes_store", Context.MODE_PRIVATE)

    suspend fun load(): List<Note> = withContext(Dispatchers.IO) {
        val array = JSONArray(preferences.getString(KEY_NOTES, "[]"))
        List(array.length()) { index ->
            val item = array.getJSONObject(index)
            Note(id = item.getLong("id"), text = item.getString("text"))
        }
    }

    // apply() writes to disk asynchronously and keeps calls in order.
    fun save(notes: List<Note>) {
        val array = JSONArray()
        notes.forEach { array.put(JSONObject().put("id", it.id).put("text", it.text)) }
        preferences.edit().putString(KEY_NOTES, array.toString()).apply()
    }
}
