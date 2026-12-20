package com.example.data

private fun sCh(
  bookId: String,
  num: Int,
  title: String,
  summary: String,
  mins: Int,
  objectives: List<String>,
  sections: List<Pair<String, String>>,
  takeaways: List<String>,
  shortQ: Pair<String, String>,
  longQ: Pair<String, String>,
  mcq: Triple<String, List<String>, Int>,
  mcqExplain: String,
): Chapter {
  val cid = "${bookId}_$num"
  return Chapter(
    id = cid,
    bookId = bookId,
    number = num,
    title = title,
    summary = summary,
    readMinutes = mins,
    objectives = objectives,
    sections = sections.map { ChapterSection(it.first, it.second) },
    takeaways = takeaways,
    questions = listOf(
      QuestionAnswer("${cid}_q1", QuestionType.SHORT, shortQ.first, shortQ.second, "2 Marks"),
      QuestionAnswer("${cid}_q2", QuestionType.LONG, longQ.first, longQ.second, "5 Marks"),
      QuestionAnswer(
        id = "${cid}_q3",
        type = QuestionType.MCQ,
        question = mcq.first,
        answer = mcqExplain,
        marks = "1 Mark",
        options = mcq.second,
        correctOptionIndex = mcq.third,
      ),
    ),
  )
}

internal fun buildSecondaryBooks(): List<Book> {
  val existingRich = buildSeniorBooks()

  val additions = listOf(
    // ==================== CLASS 9 EXTRAS ====================
    Book(
      id = "c9_sst",
      classId = "class_9",
      subjectId = "social",
      title = "Contemporary India & World 9",
      subtitle = "French Revolution, India's size & democracy",
      boardLabel = "Class 9 · Social Science",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c9_sst", 1, "India: Size and Location",
          "Explore India's latitude, longitude, Tropic of Cancer, neighbouring nations, and strategic sea position.",
          4,
          listOf("Recall India's latitudinal and longitudinal extent", "Explain why 82°30'E is the Standard Meridian", "List India's land and island neighbours"),
          listOf(
            "Where India Stands" to "India lies entirely in the Northern Hemisphere between 8°4'N and 37°6'N latitude, and 68°7'E and 97°25'E longitude. The Tropic of Cancer (23°30'N) divides the country almost into two equal halves.",
            "Time Zone & Neighbours" to "There is roughly a two-hour time gap between Gujarat and Arunachal Pradesh. To keep clocks unified, time along 82°30'E passing through Mirzapur is adopted as Indian Standard Time (IST). India shares borders with Pakistan, Afghanistan, China, Nepal, Bhutan, Myanmar, and Bangladesh, with Sri Lanka and Maldives across the sea.",
          ),
          listOf("India is the 7th largest country in the world by area.", "Standard Meridian = 82°30'E (IST = UTC +5:30)."),
          "Why has 82°30'E been selected as the Standard Meridian of India?" to "Gujarat and Arunachal Pradesh have a two-hour local time lag. Selecting the central meridian 82°30'E avoids confusion across railways, offices, and broadcasts nationwide.",
          "Describe India's strategic location at the head of the Indian Ocean." to "India's central location connects East and West Asia. Its Deccan Peninsula juts deep into the Indian Ocean, creating close maritime trade links with Africa, Europe, Southeast Asia, and the Middle East—explaining why the ocean is named after India.",
          Triple("Which line divides India almost into two equal halves?", listOf("Equator", "Tropic of Capricorn", "Tropic of Cancer", "Arctic Circle"), 2),
          "The Tropic of Cancer (23°30'N) runs right across central India through 8 states.",
        ),
      ),
    ),
    Book(
      id = "c9_eng",
      classId = "class_9",
      subjectId = "english",
      title = "Beehive English 9",
      subtitle = "Prose analysis, classic poetry & writing",
      boardLabel = "Class 9 · English",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c9_eng", 1, "The Fun They Had",
          "Isaac Asimov's futuristic story comparing robotic home-schools to joyful real classrooms.",
          4,
          listOf("Compare digital and human classrooms", "Spot irony in futuristic fiction", "Practice reported speech"),
          listOf(
            "A Book Made of Paper" to "In the year 2157, Margie and Tommy discover a dusty real book whose printed words stay still on yellow crinkly pages instead of scrolling across a screen.",
            "Why Margie Missed Real Schools" to "Tired of her lonely mechanical teacher flashing homework slots, Margie imagined kids long ago laughing together, walking to one school building, helping one another, and learning from a warm human teacher.",
          ),
          listOf("Technology aids learning, yet human connection makes school memorable.", "Real books remain timeless companions."),
          "Why did Margie hate her mechanical schoolroom?" to "Margie's mechanical teacher gave endless geography tests in a lonely room right beside her bedroom with no classmates or human warmth.",
          "Contrast the schools of 2157 with modern schools as shown in 'The Fun They Had'." to "In 2157, each student studies alone at home from a programmed screen robot. In contrast, present-day schools unite friends from the neighbourhood in shared classrooms led by empathetic teachers who understand feelings.",
          Triple("Who wrote the story 'The Fun They Had'?", listOf("Mark Twain", "Isaac Asimov", "Rudyard Kipling", "Ruskin Bond"), 1),
          "Sci-fi master Isaac Asimov penned this witty reflection on future education.",
        ),
      ),
    ),
    Book(
      id = "c9_hin",
      classId = "class_9",
      subjectId = "hindi",
      title = "Kshitij Hindi 9",
      subtitle = "Premchand, Kabir ke dohe aur vyakaran",
      boardLabel = "Class 9 · Hindi",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c9_hin", 1, "Do Bailon Ki Katha",
          "Munshi Premchand ki kahani: Heera-Moti ki mitrata, swabhiman aur azadi ka sangharsh.",
          5,
          listOf("Understand Premchand's simple yet powerful style", "Analyze themes of loyalty and freedom", "Explain Hindi idioms in context"),
          listOf(
            "Sachi Mitrata" to "Jhuri ke do bail Heera aur Moti apas mein gehre dost the. Jab unhe paraye ghar bheja gaya, dono ne ek dusre ka saath nahi chhoda aur mushkilon mein milkar saamna kiya.",
            "Azadi Ka Sandesh" to "Kanji haus mein kaid hokar bhi unhone deewar tod kar sabhi jaanwaron ko azad karwaya. Yah kahani gulami ke khilaf aur swabhiman ke paksh mein khadi hoti hai.",
          ),
          listOf("Sachi mitrata har sankat mein taaqat ban jati hai.", "Premchand ko Upanyas Samrat kaha jata hai."),
          "Heera aur Moti ne Kanji haus ki deewar kyun todi?" to "Apni aur wahan band sabhi bechare pashuon ki azadi ke liye unhone saahas dikhakar deewar todi.",
          "Munshi Premchand ki kahani 'Do Bailon Ki Katha' ka mukhya sandesh spasht kijiye." to "Yah kahani sikhata hai ki gulami kitni bhi aaramdayak kyun na lage, azadi ke bina jeevan adhoora hai. Saath hi, Heera-Moti ki jodi gehri mitrata, sahyog aur anyay ke khilaf aawaz uthane ka prateek hai.",
          Triple("‘Do Bailon Ki Katha’ ke lekhak kaun hain?", listOf("Mahadevi Verma", "Munshi Premchand", "Kabirdas", "Ramdhari Singh Dinkar"), 1),
          "Mahan kathakar Munshi Premchand ne yah lokpriya kahani likhi hai.",
        ),
      ),
    ),
    Book(
      id = "c9_sans",
      classId = "class_9",
      subjectId = "sanskrit",
      title = "Shemushi Sanskrit 9",
      subtitle = "Bharati Vasantgeetih, sandhi aur anuvad",
      boardLabel = "Class 9 · Sanskrit",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c9_sans", 1, "Swarnakakah (The Golden Crow)",
          "Learn why greed brings regret while humble contentment brings true reward.",
          4,
          listOf("Summarize moral fables in Sanskrit", "Distinguish greed (lobha) from humility", "Practice ktvā and lyap suffixes"),
          listOf(
            "A Humble Choice" to "A kind poor girl watched her rice dry in the sun. When a golden crow flew in, she spoke politely and chose a modest copper box instead of a showy golden chest—and found sparkling diamonds inside.",
            "Greed's Penalty" to "A greedy neighbour copied her trip solely for wealth and demanded the biggest golden box, only to discover a frightening black serpent inside.",
          ),
          listOf("Greed always leads to loss (Lobhah papa-karanam).", "Polite speech and humility earn lasting respect."),
          "Why did the humble girl choose the smallest box?" to "She was contented and honest, feeling she deserved only a modest reward for the tiny handful of rice eaten.",
          "What contrast does the story draw between the two girls?" to "The first girl is polite, hardworking, and humble, so she receives blessings. The second girl is rude, jealous, and greedy, so her pride earns only disappointment and fear.",
          Triple("What is the central moral of 'Swarnakakah'?", listOf("Greed brings riches", "Humility wins over greed", "Avoid helping parents", "Always choose the largest box"), 1),
          "The fable warns against greed and rewards honesty and modesty.",
        ),
      ),
    ),
    Book(
      id = "c9_comp",
      classId = "class_9",
      subjectId = "computer",
      title = "Information Tech 9",
      subtitle = "Digital docs, spreadsheets & AI basics",
      boardLabel = "Class 9 · Computer / IT",
      coverArt = CoverArt.MATH,
      chapters = listOf(
        mChFallback(
          "c9_comp", 1, "Communication & Digital Documentation",
          "Build clear verbal/non-verbal communication and master professional formatting in word processors.",
          4,
          listOf("Compare verbal, non-verbal, and visual communication", "Apply headers, styles, and tables cleanly", "Use Mail Merge concepts"),
          listOf(
            "7 C's of Effective Communication" to "Clear, concise, concrete, correct, coherent, complete, and courteous messages ensure zero misunderstanding in classrooms and workplaces.",
            "Smart Document Styling" to "Consistent heading styles, automatic tables of contents, clean margins, and well-aligned tables turn ordinary notes into polished reports.",
          ),
          listOf("Body language counts as non-verbal communication.", "Templates save time when producing repeated letters or notices."),
          "List any four of the 7 C's of effective communication." to "Clear, Concise, Correct, and Courteous are four essential C's of good communication.",
          "How do styles and formatting improve a long digital report?" to "Applying consistent heading styles structures ideas visually, makes reading effortless, prevents manual font errors, and allows instant generation of an automatic table of contents.",
          Triple("Which type of communication uses gestures and eye contact?", listOf("Written", "Non-verbal", "Binary", "Formal memo"), 1),
          "Facial expressions, posture, and eye contact belong to non-verbal communication.",
        ),
      ),
    ),

    // ==================== CLASS 10 EXTRAS ====================
    Book(
      id = "c10_hin",
      classId = "class_10",
      subjectId = "hindi",
      title = "Kshitij Board Hindi 10",
      subtitle = "Surdas ke pad, Netaji ka chashma & grammar",
      boardLabel = "Class 10 · Board Edition",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c10_hin", 1, "Netaji Ka Chashma",
          "Swayam Prakash dwara likhit deshbhakti, samman aur Captain Chashmewale ki prerak kahani.",
          5,
          listOf("Understand subtle everyday patriotism", "Analyze characters Haldar Sahab and Captain", "Write scoring board exam answers"),
          listOf(
            "Bina Chashme Ki Murti" to "Qasbe ke chauraha par Netaji Subhash Chandra Bose ki sangmarmar ki murti lagi thi, magar moortikar chashma lagana bhool gaya tha. Ek langde, boodhe pheriwale ‘Captain’ ko yah bura lagta, isliye wah roz murti par asli chashma badal kar lagata tha.",
            "Sarkande Ka Chashma" to "Captain ke nidhan ke baad jab Haldar Sahab wahan se guzre, unhone dekha ki bacchon ne sarkande (reed) se bana chhota chashma murti par laga diya tha. Isse unki aankhein bhar aayin ki deshbhakti nayi peedhi mein zinda hai.",
          ),
          listOf("Deshbhakti seema par ladne ke saath-saath roz ke chhote samman mein bhi dikhti hai.", "Sarkande ka chashma bacchon ki sacchi shraddha ka prateek hai."),
          "Captain Chashmewale ke na rehne par murti par kaisa chashma laga tha?" to "Qasbe ke bacchon ke haathon sarkande (reed) se bana chhota sa chashma murti par lagaya gaya tha.",
          "'Netaji ka chashma' paath se humein deshbhakti ke baare mein kya seekh milti hai?" to "Deshbhakti sirf bade naaron tak seemit nahi hai. Har chhota nagrik apne aas-paas ki dharti, shaheedon ke samman, safai aur imaandari ke chhote kadam uthakar saccha deshbhakt ban sakta hai.",
          Triple("Haldar Sahab kaun the?", listOf("Company ke adhikari", "Moortikar", "Chashmewale", "Shikshak"), 0),
          "Haldar Sahab company ke kaam se har 15 din us qasbe se guzarte the.",
        ),
      ),
    ),
    Book(
      id = "c10_sans",
      classId = "class_10",
      subjectId = "sanskrit",
      title = "Shemushi Board Sanskrit 10",
      subtitle = "Shuchiparyavaranam, samas & board revision",
      boardLabel = "Class 10 · Board Edition",
      coverArt = CoverArt.HUMANITIES,
      chapters = listOf(
        sCh(
          "c10_sans", 1, "Shuchiparyavaranam (Clean Environment)",
          "Poet Haridatt Sharma's urgent plea against urban pollution and for lush green nature.",
          4,
          listOf("Translate key board-exam shlokas", "Identify Sandhi and Samas words", "Reflect on eco-friendly living"),
          listOf(
            "City Smoke vs. Forest Air" to "Hundreds of speeding vehicles pour black smoke into modern cities, turning breathing hard and poisoning food and water. The poet longs to step into serene forests where birds sing cleanly.",
            "Our Green Duty" to "True progress breathes clean air and preserves green grass, swaying trees, and sparkling rivers for coming generations.",
          ),
          listOf("Pollution harms both body and mind.", "Planting trees and reducing smoke restores balance."),
          "Why does the poet wish to travel away from busy cities?" to "He wishes to escape deafening traffic noise, toxic smoke, and polluted air to breathe peacefully amid green trees and birds.",
          "Explain the central message of 'Shuchiparyavaranam' for today's students." to "The poem warns that unchecked industrialization and smoke threaten life itself. Protecting nature—by planting trees, conserving water, and cutting pollution—is essential for a healthy future.",
          Triple("What does 'Shuchiparyavaranam' mean?", listOf("Loud city", "Clean environment", "Heavy traffic", "Golden temple"), 1),
          "Shuchi means pure/clean, and paryavaranam means environment.",
        ),
      ),
    ),
    Book(
      id = "c10_comp",
      classId = "class_10",
      subjectId = "computer",
      title = "Board IT & Database 10",
      subtitle = "SQL basics, DBMS, spreadsheets & web safety",
      boardLabel = "Class 10 · Board Edition",
      coverArt = CoverArt.MATH,
      chapters = listOf(
        sCh(
          "c10_comp", 1, "Database & SQL Essentials",
          "Master tables, primary keys, RDBMS concepts, and core SELECT/INSERT SQL queries.",
          5,
          listOf("Define Database, Table, Row, Column, and Primary Key", "Distinguish DBMS from RDBMS", "Write basic SELECT and WHERE queries"),
          listOf(
            "Organizing Massive Data" to "A Database stores structured information neatly inside tables made of rows (records/tuples) and columns (fields/attributes). A Primary Key uniquely identifies every single row—like a student's Roll Number.",
            "Speaking SQL" to "SQL (Structured Query Language) retrieves and updates data effortlessly. Example: SELECT name, marks FROM Students WHERE marks >= 90; displays all top-scoring students immediately.",
          ),
          listOf("Primary key can never be empty (NULL) or duplicated.", "RDBMS links related tables together using Foreign Keys."),
          "What is a Primary Key? Give one example from a school database." to "A Primary Key uniquely identifies each record in a table without duplicates or blanks. Example: Admission_No or Roll_No in a Students table.",
          "Explain DDL and DML commands in SQL with two examples of each." to "DDL (Data Definition Language) defines table structure, such as CREATE TABLE and ALTER TABLE. DML (Data Manipulation Language) handles the actual data inside tables, such as INSERT, UPDATE, and DELETE.",
          Triple("Which SQL command fetches records from a table?", listOf("FETCH", "SELECT", "SHOWDATA", "OPEN"), 1),
          "SELECT is the standard SQL command for querying records.",
        ),
      ),
    ),
  )

  return existingRich + additions
}

private fun mChFallback(
  bookId: String,
  num: Int,
  title: String,
  summary: String,
  mins: Int,
  objectives: List<String>,
  sections: List<Pair<String, String>>,
  takeaways: List<String>,
  shortQ: Pair<String, String>,
  longQ: Pair<String, String>,
  mcq: Triple<String, List<String>, Int>,
  mcqExplain: String,
): Chapter = sCh(bookId, num, title, summary, mins, objectives, sections, takeaways, shortQ, longQ, mcq, mcqExplain)
