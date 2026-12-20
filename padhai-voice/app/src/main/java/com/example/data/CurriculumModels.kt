package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

enum class CoverArt(@DrawableRes val resId: Int) {
  SCIENCE(R.drawable.img_cover_science_1797675292889),
  MATH(R.drawable.img_cover_math_1797675292891),
  HUMANITIES(R.drawable.img_cover_humanities_1797675293722),
}

enum class QuestionType(val displayLabel: String) {
  SHORT("Short Answer"),
  LONG("Long Answer"),
  MCQ("Multiple Choice"),
}

data class SchoolClass(
  val id: String,
  val label: String,
  val shortTag: String,
)

data class Subject(
  val id: String,
  val name: String,
  val hindiHint: String,
)

data class ChapterSection(
  val heading: String,
  val body: String,
)

data class QuestionAnswer(
  val id: String,
  val type: QuestionType,
  val question: String,
  val answer: String,
  val marks: String = "2 Marks",
  val options: List<String> = emptyList(),
  val correctOptionIndex: Int = -1,
)

data class Chapter(
  val id: String,
  val bookId: String,
  val number: Int,
  val title: String,
  val summary: String,
  val readMinutes: Int,
  val objectives: List<String>,
  val sections: List<ChapterSection>,
  val takeaways: List<String>,
  val questions: List<QuestionAnswer>,
  val isFullContentLoaded: Boolean = true,
  val isGeneratedFromAi: Boolean = false,
)

data class Book(
  val id: String,
  val classId: String,
  val subjectId: String,
  val title: String,
  val subtitle: String,
  val boardLabel: String,
  val coverArt: CoverArt,
  val chapters: List<Chapter>,
) {
  val totalQuestions: Int
    get() = chapters.sumOf { it.questions.size }

  val readyChapterCount: Int
    get() = chapters.count { it.isFullContentLoaded }
}
