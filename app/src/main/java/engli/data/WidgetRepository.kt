package engli.data

import android.content.Context

class WidgetRepository(context: Context) {

    private val wordStorage = WordStorage(context)
    private val widgetStateStorage = WidgetStateStorage(context)

    suspend fun addWord(verb: String, translation: String) {
        if (verb.isBlank() || translation.isBlank()) return
        wordStorage.saveWord(Word(verb.trim(), translation.trim()))
    }

    fun getCurrentWord(): Word {
        return widgetStateStorage.getCurrentWord()
    }

    suspend fun moveToNextWord(): Word {
        val words = wordStorage.getWords()

        if (words.isEmpty()) {
            val fallback = Word("No words", "Agrega una palabra")
            widgetStateStorage.saveCurrentWord(fallback)
            widgetStateStorage.saveCurrentIndex(-1)
            return fallback
        }

        val currentIndex = widgetStateStorage.getCurrentIndex()
        val nextIndex = if (currentIndex + 1 >= words.size) 0 else currentIndex + 1

        val nextWord = words[nextIndex]
        widgetStateStorage.saveCurrentWord(nextWord)
        widgetStateStorage.saveCurrentIndex(nextIndex)

        return nextWord
    }

    suspend fun initializeWidgetWord(): Word {
        val words = wordStorage.getWords()

        if (words.isEmpty()) {
            val fallback = Word("No words", "Agrega una palabra")
            widgetStateStorage.saveCurrentWord(fallback)
            widgetStateStorage.saveCurrentIndex(-1)
            return fallback
        }

        val first = words.first()
        widgetStateStorage.saveCurrentWord(first)
        widgetStateStorage.saveCurrentIndex(0)
        return first
    }
}