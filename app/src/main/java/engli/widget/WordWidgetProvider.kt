package engli.widget


import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.engli.R
import engli.data.WordStorage

class WordWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { appWidgetId ->
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        if (intent.action == ACTION_REFRESH_WORD) {
            val storage = WordStorage(context)
            storage.getNextWord()

            val appWidgetManager = AppWidgetManager.getInstance(context)
            val componentName = ComponentName(context, WordWidgetProvider::class.java)
            val appWidgetIds = appWidgetManager.getAppWidgetIds(componentName)

            appWidgetIds.forEach { appWidgetId ->
                updateWidget(context, appWidgetManager, appWidgetId)
            }
        }
    }

    companion object {
        const val ACTION_REFRESH_WORD = "engli.widget.ACTION_REFRESH_WORD"

        fun updateWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val storage = WordStorage(context)
            val word = storage.getCurrentWord()

            val views = RemoteViews(context.packageName, R.layout.widget_large)
            views.setTextViewText(R.id.widgetVerb, word.verb)
            views.setTextViewText(R.id.widgetTranslation, word.translation)

            val intent = Intent(context, WordWidgetProvider::class.java).apply {
                action = ACTION_REFRESH_WORD
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                appWidgetId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            views.setOnClickPendingIntent(R.id.widgetButton, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}