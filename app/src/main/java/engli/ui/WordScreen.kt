package engli.ui

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import engli.widget.WordWidgetProvider
import androidx.glance.appwidget.updateAll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import engli.data.WidgetRepository

@Composable
fun WordScreen() {
    val context = LocalContext.current
    val repository = remember { WidgetRepository(context) }
    val scope = rememberCoroutineScope()

    var verb by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Sin acciones todavía") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Word Widget Beta", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = verb,
            onValueChange = { verb = it },
            label = { Text("Verbo") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = translation,
            onValueChange = { translation = it },
            label = { Text("Traducción") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            scope.launch {
                repository.addWord(verb, translation)
                verb = ""
                translation = ""
                status = "Palabra guardada"
            }
        }) {
            Text("Guardar")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            scope.launch {
                repository.moveToNextWord()
                val appWidgetManager = AppWidgetManager.getInstance(context)
                val componentName = ComponentName(context, WordWidgetProvider::class.java)
                val ids = appWidgetManager.getAppWidgetIds(componentName)

                ids.forEach { id ->
                    WordWidgetProvider.updateWidget(context, appWidgetManager, id)
                }

                status = "Widget actualizado"
            }
        }) {
            Text("Actualizar widget")
        }
    }
}
