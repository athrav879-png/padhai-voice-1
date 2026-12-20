package com.example.data

class CurriculumRepository {

  val classes: List<SchoolClass> = listOf(
    SchoolClass(id = "class_1", label = "Class 1", shortTag = "I"),
    SchoolClass(id = "class_2", label = "Class 2", shortTag = "II"),
    SchoolClass(id = "class_3", label = "Class 3", shortTag = "III"),
    SchoolClass(id = "class_4", label = "Class 4", shortTag = "IV"),
    SchoolClass(id = "class_5", label = "Class 5", shortTag = "V"),
    SchoolClass(id = "class_6", label = "Class 6", shortTag = "VI"),
    SchoolClass(id = "class_7", label = "Class 7", shortTag = "VII"),
    SchoolClass(id = "class_8", label = "Class 8", shortTag = "VIII"),
    SchoolClass(id = "class_9", label = "Class 9", shortTag = "IX"),
    SchoolClass(id = "class_10", label = "Class 10", shortTag = "X"),
    SchoolClass(id = "class_11", label = "Class 11", shortTag = "XI"),
    SchoolClass(id = "class_12", label = "Class 12", shortTag = "XII"),
  )

  val subjects: List<Subject> = listOf(
    Subject(id = "english", name = "English", hindiHint = "Angrezi"),
    Subject(id = "hindi", name = "Hindi", hindiHint = "Vyakaran & Sahitya"),
    Subject(id = "math", name = "Mathematics", hindiHint = "Ganit"),
    Subject(id = "evs", name = "EVS", hindiHint = "Paryavaran Adhyayan"),
    Subject(id = "science", name = "Science", hindiHint = "Vigyan"),
    Subject(id = "social", name = "Social Science", hindiHint = "Samajik Vigyan"),
    Subject(id = "sanskrit", name = "Sanskrit", hindiHint = "Sanskritam"),
    Subject(id = "computer", name = "Computer Science", hindiHint = "IT & Coding"),
    Subject(id = "physics", name = "Physics", hindiHint = "Bhautik Vigyan"),
    Subject(id = "chemistry", name = "Chemistry", hindiHint = "Rasayan Vigyan"),
    Subject(id = "biology", name = "Biology", hindiHint = "Jeev Vigyan"),
    Subject(id = "accountancy", name = "Accountancy", hindiHint = "Lekhashastra"),
    Subject(id = "business", name = "Business Studies", hindiHint = "Vyavsay Adhyayan"),
    Subject(id = "economics", name = "Economics", hindiHint = "Arthashastra"),
    Subject(id = "history", name = "History", hindiHint = "Itihaas"),
    Subject(id = "geography", name = "Geography", hindiHint = "Bhugol"),
    Subject(id = "polsci", name = "Political Science", hindiHint = "Rajniti Vigyan"),
  )

  private val extraChaptersByBook: Map<String, List<Chapter>> =
    primaryExtraChapters() +
      middleExtraChapters() +
      secondaryExtraChapters() +
      seniorExtraChapters()

  private val syllabusCatalogByBook: Map<String, List<Pair<String, String>>> =
    primarySyllabusCatalog() +
      middleSyllabusCatalog() +
      secondarySyllabusCatalog() +
      class11SyllabusCatalog() +
      class12SyllabusCatalog()

  val allBooks: List<Book> = (
    buildPrimaryBooks() +
      buildMiddleBooks() +
      buildSecondaryBooks() +
      buildClass11Books() +
      buildClass12Books()
    ).map { book ->
    val extras = extraChaptersByBook[book.id].orEmpty()
    val existingIds = book.chapters.map { it.id }.toSet()
    val offlineChapters = (book.chapters + extras.filter { it.id !in existingIds })
      .map { it.copy(isFullContentLoaded = true, isGeneratedFromAi = false) }
    val normalizedExistingTitles = offlineChapters.map { normalizeTitle(it.title) }.toSet()
    val syllabusEntries = syllabusCatalogByBook[book.id].orEmpty()
    val syllabusStubs = syllabusEntries
      .filter { (title, _) ->
        val norm = normalizeTitle(title)
        normalizedExistingTitles.none { existing ->
          existing == norm || existing.contains(norm) || norm.contains(existing)
        }
      }
      .mapIndexed { idx, (title, summary) ->
        val stubNumber = offlineChapters.size + idx + 1
        Chapter(
          id = "${book.id}_syl_$stubNumber",
          bookId = book.id,
          number = stubNumber,
          title = title,
          summary = summary,
          readMinutes = 6 + (stubNumber % 4),
          objectives = emptyList(),
          sections = emptyList(),
          takeaways = emptyList(),
          questions = emptyList(),
          isFullContentLoaded = false,
          isGeneratedFromAi = false,
        )
      }
    val completeChapters = (offlineChapters + syllabusStubs)
      .mapIndexed { idx, chapter -> chapter.copy(number = idx + 1) }
    book.copy(chapters = completeChapters)
  }

  private fun normalizeTitle(raw: String): String =
    raw.lowercase()
      .replace(Regex("[^a-z0-9\u0900-\u097f]+"), " ")
      .trim()

  fun subjectsForClass(classId: String): List<Subject> {
    val availableIds = allBooks.filter { it.classId == classId }.map { it.subjectId }.toSet()
    return subjects.filter { it.id in availableIds }
  }

  fun booksFor(classId: String, subjectId: String?): List<Book> {
    return allBooks.filter { book ->
      book.classId == classId && (subjectId == null || subjectId == ALL_SUBJECTS_ID || book.subjectId == subjectId)
    }
  }

  fun findBook(bookId: String): Book? = allBooks.firstOrNull { it.id == bookId }

  fun findChapter(chapterId: String): Pair<Book, Chapter>? {
    for (book in allBooks) {
      val chapter = book.chapters.firstOrNull { it.id == chapterId }
      if (chapter != null) return book to chapter
    }
    return null
  }

  fun classLabel(classId: String): String =
    classes.firstOrNull { it.id == classId }?.label ?: classId

  fun subjectName(subjectId: String): String =
    subjects.firstOrNull { it.id == subjectId }?.name ?: subjectId

  companion object {
    const val ALL_SUBJECTS_ID = "all_subjects"
  }
}
