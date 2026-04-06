package com.example.serliznotes

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class NoteDaoTest {

    private lateinit var noteDao: NoteDao
    private lateinit var db: NoteDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, NoteDatabase::class.java
        ).build()
        noteDao = db.noteDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    @Throws(Exception::class)
    fun insertAndGetNote() = runBlocking {
        val note = Note(id = 1, title = "Test Title", content = "Test Content")
        noteDao.insertNote(note)
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(allNotes[0], note)
    }

    @Test
    @Throws(Exception::class)
    fun updateNote() = runBlocking {
        val note = Note(id = 1, title = "Title", content = "Content")
        noteDao.insertNote(note)
        
        val updatedNote = note.copy(title = "Updated Title")
        noteDao.updateNote(updatedNote)
        
        val result = noteDao.getNoteById(1)
        assertEquals("Updated Title", result?.title)
    }

    @Test
    @Throws(Exception::class)
    fun deleteNote() = runBlocking {
        val note = Note(id = 1, title = "Title", content = "Content")
        noteDao.insertNote(note)
        noteDao.deleteNote(note)
        
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(0, allNotes.size)
    }

    @Test
    @Throws(Exception::class)
    fun getNoteById() = runBlocking {
        val note = Note(id = 1, title = "Title", content = "Content")
        noteDao.insertNote(note)
        
        val foundNote = noteDao.getNoteById(1)
        assertEquals(note, foundNote)
        
        val notFoundNote = noteDao.getNoteById(2)
        assertNull(notFoundNote)
    }
}
