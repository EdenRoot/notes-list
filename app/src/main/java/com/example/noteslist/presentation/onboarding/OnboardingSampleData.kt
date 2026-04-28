package com.example.noteslist.presentation.onboarding

import androidx.compose.runtime.Immutable
import com.example.noteslist.R

@Immutable
data class TagItem(
    val text: Int,
    val isImportant: Boolean = false
)

object OnboardingSampleData {
    val row1 = listOf(
        TagItem(text = R.string.onboarding_meeting_reminder, isImportant = true),
        TagItem(text = R.string.onboarding_fridays_meeting),
        TagItem(text = R.string.onboarding_ticket_booking),
        TagItem(text = R.string.onboarding_workout, isImportant = true),
        TagItem(text = R.string.onboarding_dentist),
    )
    val row2 = listOf(
        TagItem(text = R.string.onboarding_grocery_list),
        TagItem(text = R.string.onboarding_gift_ideas),
        TagItem(text = R.string.onboarding_pharmacy),
        TagItem(text = R.string.onboarding_cleaning),
        TagItem(text = R.string.onboarding_car_service),
    )
    val row3 = listOf(
        TagItem(text = R.string.onboarding_password_hint),
        TagItem(text = R.string.onboarding_lecture_notes),
        TagItem(text = R.string.onboarding_project_deadline, isImportant = true),
        TagItem(text = R.string.onboarding_email_draft),
        TagItem(text = R.string.onboarding_course_link, isImportant = true),
    )
    val row4 = listOf(
        TagItem(text = R.string.onboarding_book_to_read),
        TagItem(text = R.string.onboarding_movie_list),
        TagItem(text = R.string.onboarding_startup_idea),
        TagItem(text = R.string.onboarding_dream_note),
        TagItem(text = R.string.onboarding_quote),
    )
    val row5 = listOf(
        TagItem(text = R.string.onboarding_water_flowers),
        TagItem(text = R.string.onboarding_recharge_card, isImportant = true),
        TagItem(text = R.string.onboarding_laundry),
        TagItem(text = R.string.onboarding_meter_readings),
        TagItem(text = R.string.onboarding_delivery_code, isImportant = true),
    )
}