package ruben.castro.tareasapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [TaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract fun taskDao(): TaskDao

    companion object {

        @Volatile
        private var INSTANCE: AppDataBase? = null

        private val TAREAS_INICIALES = listOf(
            TaskEntity(
                title = "Pantalla de Sign-In (Android).",
                isCompleted = true
            ),
            TaskEntity(
                title = "Pantalla Log-In (Android).",
                isCompleted = true
            ),
            TaskEntity(
                title = "Pantalla de olvidar contraseña (Android).",
                isCompleted = true
            ),
            TaskEntity(
                title = "Pantalla de autenticación con correo (Android).",
                isCompleted = true
            ),
            TaskEntity(
                title = "Pantalla de review (IOS).",
                isCompleted = true
            ),
            TaskEntity(
                title = "Agregar funcionalidad a pantalla de review (IOS)",
                isCompleted = false
            ),
        )

        fun getInstance(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "tasks_db"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val dao = getInstance(context).taskDao()
                                TAREAS_INICIALES.forEach { tarea ->
                                    dao.insert(tarea)
                                }
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
