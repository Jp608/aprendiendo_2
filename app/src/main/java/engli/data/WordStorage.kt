package engli.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class WordStorage(context: Context) {

    private val prefs = context.getSharedPreferences("word_prefs", Context.MODE_PRIVATE)

    fun saveWord(word: Word) {
        val words = getWords().toMutableList()
        words.add(word)

        val jsonArray = JSONArray()
        words.forEach {
            val obj = JSONObject()
            obj.put("verb", it.verb)
            obj.put("translation", it.translation)
            jsonArray.put(obj)
        }

        prefs.edit().putString("words_json", jsonArray.toString()).apply()
    }

    fun getWords(): List<Word> {
        val json = prefs.getString("words_json", "[]") ?: "[]"
        val array = JSONArray(json)
        val result = mutableListOf<Word>()

        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            result.add(
                Word(
                    verb = obj.getString("verb"),
                    translation = obj.getString("translation")
                )
            )
        }

        return result
    }

    fun getCurrentIndex(): Int {
        return prefs.getInt("current_index", -1)
    }

    fun saveCurrentIndex(index: Int) {
        prefs.edit().putInt("current_index", index).apply()
    }

    fun getNextWord(): Word {
        val words = getWords()
        if (words.isEmpty()) return Word("No words", "Agrega una palabra")

        val currentIndex = getCurrentIndex()
        val nextIndex = if (currentIndex + 1 >= words.size) 0 else currentIndex + 1

        saveCurrentIndex(nextIndex)
        return words[nextIndex]
    }

    fun getCurrentWord(): Word {
        val words = getWords()
        if (words.isEmpty()) return Word("No words", "Agrega una palabra")

        val currentIndex = getCurrentIndex()
        return if (currentIndex in words.indices) {
            words[currentIndex]
        } else {
            saveCurrentIndex(0)
            words[0]
        }
    }
}