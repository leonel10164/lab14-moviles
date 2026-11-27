package com.example.lab14moviles

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.unit.ColorProvider
import androidx.glance.action.actionStartActivity
import androidx.compose.ui.unit.dp

class StudyWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = StudyWidgetContent()
}

class StudyWidgetContent : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent { StudyContent() }
    }

    @Composable
    private fun StudyContent() {
        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(ColorProvider(Color(0xFFEAF1FF)))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalAlignment = Alignment.Start
        ) {
            Text("Mi espacio de estudio", modifier = GlanceModifier.padding(bottom = 4.dp))
            Text("Próxima tarea: revisar el proyecto", modifier = GlanceModifier.padding(bottom = 8.dp))
            Row(horizontalAlignment = Alignment.Start) {
                Button("Horario", onClick = actionStartActivity<ScheduleActivity>())
                Button("Tareas", onClick = actionStartActivity<TasksActivity>())
            }
        }
    }
}
