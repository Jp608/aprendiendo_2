

package engli.data

import android.content.Context

class WidgetStateStorage(context: Context) {

    private val prefs = context.getSharedPreferences("widget_state", Context.MODE_PRIVATE)

    fun saveCurrentWord(word: Word) {
        prefs.edit()
            .putString("current_verb", word.verb)
            .putString("current_translation", word.translation)
            .apply()
    }

    fun getCurrentWord(): Word {
        val verb = prefs.getString("current_verb", "No words") ?: "No words"
        val translation = prefs.getString("current_translation", "Agrega una palabra") ?: "Agrega una palabra"
        return Word(verb, translation)
    }

    fun saveCurrentIndex(index: Int) {
        prefs.edit().putInt("current_index", index).apply()
    }

    fun getCurrentIndex(): Int {
        return prefs.getInt("current_index", -1)
    }
}