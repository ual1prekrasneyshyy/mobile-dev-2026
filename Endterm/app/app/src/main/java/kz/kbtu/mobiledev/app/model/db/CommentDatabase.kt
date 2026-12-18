package kz.kbtu.mobiledev.app.model.db

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import kz.kbtu.mobiledev.app.model.dao.CommentDao
import kz.kbtu.mobiledev.app.model.entity.Comment

@Database(entities = [Comment::class], version = 2)
abstract class CommentDatabase : RoomDatabase() {
    abstract fun commentDao(): CommentDao

    companion object {
        @Volatile
        private var Instance: CommentDatabase? = null

        fun getDatabase(context: Context): CommentDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, CommentDatabase::class.java, "comment_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}