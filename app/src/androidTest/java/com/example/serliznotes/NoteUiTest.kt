package com.example.serliznotes

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class NoteUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun addNote_and_verifyInList() {
        val testTitle = "UI Test Note"
        val testContent = "This is a note created during UI test"

        // 1. Нажимаем на кнопку добавления
        composeTestRule.onNodeWithContentDescription("Add Note").performClick()

        // 2. Вводим заголовок и текст
        // Используем поиск по тексту плейсхолдера, так как testTag не заданы
        composeTestRule.onNodeWithText("Заголовок").performTextInput(testTitle)
        composeTestRule.onNodeWithText("Текст заметки").performTextInput(testContent)

        // 3. Сохраняем
        composeTestRule.onNodeWithText("Сохранить").performClick()

        // 4. Проверяем, что заметка появилась в списке
        composeTestRule.onNodeWithText(testTitle).assertIsDisplayed()
        composeTestRule.onNodeWithText(testContent).assertIsDisplayed()
    }

    @Test
    fun deleteNote_test() {
        val titleToDelete = "Note to Delete"
        
        // Сначала создадим заметку для удаления
        composeTestRule.onNodeWithContentDescription("Add Note").performClick()
        composeTestRule.onNodeWithText("Заголовок").performTextInput(titleToDelete)
        composeTestRule.onNodeWithText("Сохранить").performClick()
        
        // Убеждаемся, что она есть
        composeTestRule.onNodeWithText(titleToDelete).assertIsDisplayed()

        // Нажимаем на иконку удаления (Delete) именно у этой заметки
        // В реальном приложении лучше использовать testTag для точности
        composeTestRule.onNode(
            hasContentDescription("Delete") and 
            hasAnyAncestor(hasText(titleToDelete))
        ).performClick()

        // Проверяем, что заметка исчезла
        composeTestRule.onNodeWithText(titleToDelete).assertDoesNotExist()
    }
}
