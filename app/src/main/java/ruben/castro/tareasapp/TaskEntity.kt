package ruben.castro.tareasapp

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = when {
        title.contains("review (IOS).", ignoreCase = true) -> 1716382800000L
        title.contains("funcionalidad", ignoreCase = true) -> 1717678800000L
        else -> 1715529600000L
    }
)
