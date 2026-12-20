package com.example.data

internal fun buildJuniorBooks(): List<Book> = listOf(
  // ==================== CLASS 6 SCIENCE ====================
  Book(
    id = "c6_sci",
    classId = "class_6",
    subjectId = "science",
    title = "Curiosity in Science",
    subtitle = "Living world, food, materials & light",
    boardLabel = "Class 6 · Core Textbook",
    coverArt = CoverArt.SCIENCE,
    chapters = listOf(
      Chapter(
        id = "c6_sci_1",
        bookId = "c6_sci",
        number = 1,
        title = "Components of Food",
        summary = "Explore nutrients like carbohydrates, proteins, fats, vitamins, and minerals that keep our body healthy and active.",
        readMinutes = 5,
        objectives = listOf(
          "Identify the five major nutrients in everyday meals",
          "Understand why a balanced diet matters for growth",
          "Recognize common deficiency diseases and prevention",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Why Our Body Needs Food",
            body = "Every meal we eat is made up of ingredients sourced from plants or animals. Inside those ingredients lie special chemical substances called nutrients. Nutrients give us energy to play and study, help our body grow taller and stronger, repair tiny injuries inside our tissues, and shield us from falling sick.",
          ),
          ChapterSection(
            heading = "Energy-Giving Nutrients: Carbohydrates & Fats",
            body = "Carbohydrates are the main fuel for our daily activities. Foods such as rice, wheat chapati, potatoes, and sweet bananas are rich in starch and natural sugars. Fats—found in ghee, butter, nuts, and cooking oils—store even more energy per gram than carbohydrates and keep our body warm during cold weather.",
          ),
          ChapterSection(
            heading = "Body-Building Proteins & Protective Vitamins",
            body = "Proteins are often called the building blocks of our body. Growing children need pulses, paneer, milk, eggs, and soybeans to build healthy muscles. Meanwhile, vitamins and minerals are required in smaller amounts, yet they are vital. Vitamin A keeps our eyes bright, Vitamin C protects gums and boosts immunity, Vitamin D strengthens bones with sunlight, and minerals like iron keep our blood rich in oxygen.",
          ),
          ChapterSection(
            heading = "Balanced Diet & Dietary Fibre",
            body = "No single food contains every nutrient in the right amount. A balanced diet combines cereals, dal, fresh vegetables, seasonal fruits, and dairy in sensible portions. Just as important are water and roughage (dietary fibre). Fibre does not add calories, yet it helps our digestive system remove waste smoothly and prevents constipation.",
          ),
        ),
        takeaways = listOf(
          "Carbohydrates and fats supply energy; fats store roughly twice the energy of carbohydrates.",
          "Proteins build and repair body tissues, making them essential during childhood growth.",
          "A balanced diet includes all nutrients along with adequate roughage and clean drinking water.",
          "Lack of specific vitamins or minerals over a long period causes deficiency diseases.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c6_sci_1_q1",
            type = QuestionType.SHORT,
            question = "What are the five major nutrients found in our food?",
            answer = "The five major nutrients are carbohydrates, proteins, fats, vitamins, and minerals. In addition to these, our food also contains dietary fibre (roughage) and water, which are essential for smooth digestion.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_sci_1_q2",
            type = QuestionType.SHORT,
            question = "Why is roughage important even though it gives no energy?",
            answer = "Roughage adds bulk to our food and helps our body get rid of undigested waste smoothly. It keeps the digestive tract healthy and prevents constipation. Whole grains, fresh fruits, and leafy vegetables are rich sources of roughage.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_sci_1_q3",
            type = QuestionType.LONG,
            question = "Explain what a balanced diet is and why deficiency diseases happen.",
            answer = "A balanced diet contains all essential nutrients—carbohydrates, fats, proteins, vitamins, and minerals—in the right quantities needed by a person's age and activity level, along with enough water and roughage. When a person's diet lacks a particular nutrient for a long time, the body cannot function properly and develops a deficiency disease. For example, lack of Vitamin A causes poor vision or night blindness, lack of Vitamin C causes scurvy (bleeding gums), lack of Vitamin D leads to weak bones (rickets), and lack of iron causes anaemia.",
            marks = "5 Marks",
          ),
          QuestionAnswer(
            id = "c6_sci_1_q4",
            type = QuestionType.MCQ,
            question = "Which vitamin helps our body absorb calcium for strong bones and teeth?",
            answer = "Vitamin D helps the body use calcium efficiently to build and maintain strong bones and teeth. Our skin also produces Vitamin D when exposed to gentle morning sunlight.",
            options = listOf("Vitamin A", "Vitamin B1", "Vitamin C", "Vitamin D"),
            correctOptionIndex = 3,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c6_sci_1_q5",
            type = QuestionType.MCQ,
            question = "Which nutrient is known as the body-building food?",
            answer = "Proteins are called body-building foods because they build new cells, strengthen muscles, and repair damaged tissues.",
            options = listOf("Carbohydrates", "Proteins", "Water", "Roughage"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
      Chapter(
        id = "c6_sci_2",
        bookId = "c6_sci",
        number = 2,
        title = "Light, Shadows and Reflections",
        summary = "Discover transparent, translucent, and opaque objects, how shadows form, and how mirrors reflect light.",
        readMinutes = 4,
        objectives = listOf(
          "Classify objects as luminous or non-luminous",
          "Distinguish between transparent, translucent, and opaque materials",
          "Explain how shadows and pinhole images are formed",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Luminous Objects and Straight-Line Light",
            body = "The Sun, a glowing bulb, and a burning candle produce their own light and are called luminous objects. Most things around us—books, trees, and chairs—do not emit light; we see them only when light bounces off them into our eyes. A remarkable property of light is that it always travels in straight lines.",
          ),
          ChapterSection(
            heading = "Transparent, Translucent, and Opaque Materials",
            body = "Clear glass and clean water let almost all light pass through, so we can see clearly across them; they are transparent. Butter paper and frosted glass let only some light pass through, making objects look blurry; they are translucent. Wood, metal, and stone block light completely, so they are called opaque materials.",
          ),
          ChapterSection(
            heading = "How Shadows Are Formed",
            body = "When an opaque object stands in the path of light, it blocks the rays and creates a dark patch behind it on a screen such as a wall or ground. That dark patch is a shadow. Notice that a shadow is always dark regardless of the object's colour, and you always need three things: a light source, an opaque object, and a screen.",
          ),
        ),
        takeaways = listOf(
          "Light travels in straight lines, which explains both sharp shadows and pinhole cameras.",
          "Three essentials for a shadow are a light source, an opaque object, and a screen.",
          "Mirrors form clear images by reflecting light in a regular direction.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c6_sci_2_q1",
            type = QuestionType.SHORT,
            question = "What are the three things needed to form a shadow?",
            answer = "To form a shadow, we need a source of light, an opaque object to block the light, and a screen (like a wall or the ground) where the shadow can fall.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_sci_2_q2",
            type = QuestionType.LONG,
            question = "Compare transparent, translucent, and opaque objects with two examples each.",
            answer = "Transparent objects allow light to pass through completely so we can see clearly through them, such as clear glass and clean water. Translucent objects allow only a part of light to pass through, producing a blurred view, such as oiled butter paper and frosted glass. Opaque objects block light completely and cast shadows, such as a wooden door and a steel plate.",
            marks = "4 Marks",
          ),
          QuestionAnswer(
            id = "c6_sci_2_q3",
            type = QuestionType.MCQ,
            question = "A shadow formed by a bright red ball in sunlight will appear:",
            answer = "A shadow is simply the absence of light on a surface, so it always looks dark or black regardless of the object's original colour.",
            options = listOf("Red", "Dark grey or black", "Yellow", "White"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 6 MATH ====================
  Book(
    id = "c6_math",
    classId = "class_6",
    subjectId = "math",
    title = "Ganita Prakash",
    subtitle = "Numbers, fractions, shapes & measurement",
    boardLabel = "Class 6 · Core Textbook",
    coverArt = CoverArt.MATH,
    chapters = listOf(
      Chapter(
        id = "c6_math_1",
        bookId = "c6_math",
        number = 1,
        title = "Knowing Our Numbers",
        summary = "Master place value in the Indian and International systems, compare large numbers, and estimate sums quickly.",
        readMinutes = 4,
        objectives = listOf(
          "Read and write large numbers with commas accurately",
          "Distinguish between Indian and International place value charts",
          "Round off numbers to estimate sums and differences mentally",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Comparing Numbers Quickly",
            body = "When comparing two numbers, first count their total digits. A five-digit number is always greater than a four-digit number. If both numbers have the same number of digits, start comparing from the leftmost digit—the highest place value—and move right until you find the first pair of different digits.",
          ),
          ChapterSection(
            heading = "Indian vs. International Place Value",
            body = "In the Indian system, we place commas after three digits from the right, and then after every two digits: Ones, Tens, Hundreds, Thousands, Ten Thousands, Lakhs, Ten Lakhs, and Crores. For example, 5,24,60,310 is read as five crore twenty-four lakh sixty thousand three hundred ten. In the International system, commas appear every three digits from the right, grouping numbers into Thousands and Millions.",
          ),
          ChapterSection(
            heading = "Smart Estimation by Rounding",
            body = "Sometimes we only need an approximate answer, such as estimating the crowd at a stadium or checking a grocery bill. Rounding to the nearest ten, hundred, or thousand follows one golden rule: look at the digit to the right—if it is 5 or greater, round up; if it is 4 or smaller, keep the digit the same and turn trailing digits into zeros.",
          ),
        ),
        takeaways = listOf(
          "1 Lakh = 100 Thousands, and 1 Crore = 10 Million.",
          "Commas make large numbers faster to read without place-value mistakes.",
          "Rounding to the nearest ten, hundred, or thousand helps verify calculations rapidly.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c6_math_1_q1",
            type = QuestionType.SHORT,
            question = "How many lakhs make one crore in the Indian numbering system?",
            answer = "One hundred lakhs (100 lakhs) make one crore. Written with commas, 1 crore is 1,00,00,000.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_math_1_q2",
            type = QuestionType.MCQ,
            question = "What is 3,482 rounded off to the nearest hundred?",
            answer = "Look at the tens digit, which is 8. Since 8 is 5 or more, we round up the hundreds digit from 4 to 5, giving 3,500.",
            options = listOf("3,400", "3,480", "3,500", "4,000"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c6_math_1_q3",
            type = QuestionType.LONG,
            question = "Write 74568912 in both the Indian and International systems with proper commas and words.",
            answer = "In the Indian system: 7,45,68,912 — seven crore forty-five lakh sixty-eight thousand nine hundred twelve. In the International system: 74,568,912 — seventy-four million five hundred sixty-eight thousand nine hundred twelve.",
            marks = "4 Marks",
          ),
        ),
      ),
      Chapter(
        id = "c6_math_2",
        bookId = "c6_math",
        number = 2,
        title = "Fractions Made Visual",
        summary = "Understand numerators, denominators, equivalent fractions, and how to compare slices of a whole.",
        readMinutes = 4,
        objectives = listOf(
          "Represent parts of a whole using proper and improper fractions",
          "Find equivalent fractions by multiplying or dividing",
          "Add and subtract fractions with like denominators",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Parts of an Equal Whole",
            body = "A fraction represents one or more equal parts of a whole object or collection. The bottom number, called the denominator, tells how many equal pieces the whole is divided into. The top number, called the numerator, counts how many of those equal pieces we have selected.",
          ),
          ChapterSection(
            heading = "Equivalent Fractions",
            body = "Imagine cutting one roti into 2 equal halves and eating 1 half (1/2). Now cut another identical roti into 4 equal quarters and eat 2 quarters (2/4). You ate the exact same amount! Fractions that represent the same value are called equivalent fractions, formed by multiplying or dividing both numerator and denominator by the same non-zero number.",
          ),
        ),
        takeaways = listOf(
          "In a proper fraction, the numerator is smaller than the denominator.",
          "Multiplying top and bottom by the same number creates an equivalent fraction.",
          "When denominators are equal, simply add or subtract the numerators.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c6_math_2_q1",
            type = QuestionType.SHORT,
            question = "Find two fractions equivalent to 2/3.",
            answer = "Multiply numerator and denominator by 2 to get 4/6. Multiply both by 3 to get 6/9. Both 4/6 and 6/9 are equivalent to 2/3.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_math_2_q2",
            type = QuestionType.MCQ,
            question = "What is the sum of 3/8 + 2/8?",
            answer = "Since both fractions share the denominator 8, add the numerators: 3 + 2 = 5. The result is 5/8.",
            options = listOf("5/16", "5/8", "6/8", "1/8"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 6 SOCIAL SCIENCE ====================
  Book(
    id = "c6_sst",
    classId = "class_6",
    subjectId = "social",
    title = "Exploring Society",
    subtitle = "Early history, Earth in space & civics",
    boardLabel = "Class 6 · Core Textbook",
    coverArt = CoverArt.HUMANITIES,
    chapters = listOf(
      Chapter(
        id = "c6_sst_1",
        bookId = "c6_sst",
        number = 1,
        title = "The Earth in the Solar System",
        summary = "Journey through planets, moons, asteroids, and understand why Earth is our uniquely living blue planet.",
        readMinutes = 4,
        objectives = listOf(
          "Name the eight planets in order from the Sun",
          "Explain why Earth supports life",
          "Understand the difference between stars, planets, and satellites",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Our Home Star and the Eight Planets",
            body = "The Sun sits at the center of our solar system, binding eight planets in graceful elliptical orbits with its powerful gravity. Moving outward from the Sun, the planets are Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, and Neptune. The four inner planets are rocky, while the four outer planets are giant spheres of gas and ice.",
          ),
          ChapterSection(
            heading = "Why Earth Is Called the Blue Planet",
            body = "From space, Earth gleams bright blue because nearly two-thirds of its surface is covered by liquid water. It sits at just the right distance from the Sun—neither scorching hot nor permanently frozen—and carries a protective atmosphere rich in nitrogen and oxygen. Together, water, air, and balanced warmth make Earth the only known planet teeming with life.",
          ),
        ),
        takeaways = listOf(
          "Stars produce their own heat and light; planets reflect starlight.",
          "Earth takes about 365 days to orbit the Sun and 24 hours to rotate on its axis.",
          "The Moon is Earth's only natural satellite and completes one orbit in roughly 27 days.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c6_sst_1_q1",
            type = QuestionType.SHORT,
            question = "Why is Earth considered a unique planet in the solar system?",
            answer = "Earth is unique because it has favourable conditions that support life: liquid water covering about two-thirds of its surface, a breathable atmosphere with oxygen, and moderate temperatures.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c6_sst_1_q2",
            type = QuestionType.MCQ,
            question = "Which planet is known as the Earth's twin due to its similar size and shape?",
            answer = "Venus is often called Earth's twin because its size and mass are very close to Earth's, although its thick carbon dioxide atmosphere makes it extremely hot.",
            options = listOf("Mars", "Mercury", "Venus", "Neptune"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 7 SCIENCE ====================
  Book(
    id = "c7_sci",
    classId = "class_7",
    subjectId = "science",
    title = "Living Science",
    subtitle = "Nutrition, heat transfer, acids & motion",
    boardLabel = "Class 7 · Core Textbook",
    coverArt = CoverArt.SCIENCE,
    chapters = listOf(
      Chapter(
        id = "c7_sci_1",
        bookId = "c7_sci",
        number = 1,
        title = "Nutrition in Plants",
        summary = "Learn how green leaves act as solar kitchens using sunlight, carbon dioxide, and chlorophyll during photosynthesis.",
        readMinutes = 5,
        objectives = listOf(
          "Explain autotrophic and heterotrophic modes of nutrition",
          "Write the word equation for photosynthesis",
          "Recognize how stomata and roots work together",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Green Plants Make Their Own Food",
            body = "Animals and humans depend on plants or other animals for meals, so they are called heterotrophs. Green plants, however, are autotrophs—they synthesize their own food from simple raw materials found in nature: water from the soil, carbon dioxide from the air, and energy from sunlight.",
          ),
          ChapterSection(
            heading = "Photosynthesis: Inside the Leaf Kitchen",
            body = "Leaves contain a green pigment called chlorophyll that traps solar energy. Tiny pores on the underside of each leaf, called stomata, breathe in carbon dioxide from the air. Meanwhile, roots absorb water and minerals and send them upward through thin tubes. Using sunlight, chlorophyll converts water and carbon dioxide into glucose (food) and releases life-giving oxygen gas.",
          ),
          ChapterSection(
            heading = "Parasitic & Insectivorous Plants",
            body = "Not every plant relies purely on photosynthesis. Amarbel (Cuscuta) lacks chlorophyll and wraps around host trees to draw ready-made food as a parasite. Pitcher plants grow in nitrogen-poor soil, so they trap unsuspecting insects inside leaf pitchers to absorb missing nutrients.",
          ),
        ),
        takeaways = listOf(
          "Photosynthesis equation: Carbon dioxide + Water —(Sunlight/Chlorophyll)→ Carbohydrate + Oxygen.",
          "Stomata regulate gas exchange and are guarded by pairs of guard cells.",
          "Without photosynthesis, neither food nor oxygen would remain for life on Earth.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c7_sci_1_q1",
            type = QuestionType.SHORT,
            question = "What is the role of chlorophyll in a leaf?",
            answer = "Chlorophyll is the green pigment found in plant leaves. It captures energy from sunlight, which drives the process of photosynthesis to synthesize food from carbon dioxide and water.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c7_sci_1_q2",
            type = QuestionType.LONG,
            question = "Describe the process of photosynthesis and state its importance to all living organisms.",
            answer = "During photosynthesis, green plants absorb water and minerals through their roots and take in carbon dioxide through tiny leaf pores called stomata. Chlorophyll traps energy from sunlight and transforms these raw materials into carbohydrates (glucose) while releasing oxygen gas. Photosynthesis is vital because it is the primary source of food on Earth and maintains the oxygen balance needed by humans and animals to breathe.",
            marks = "5 Marks",
          ),
          QuestionAnswer(
            id = "c7_sci_1_q3",
            type = QuestionType.MCQ,
            question = "Through which tiny pores do leaves take in carbon dioxide from the air?",
            answer = "Stomata are microscopic pores surrounded by guard cells, located mostly on the underside of leaves, allowing carbon dioxide to enter and oxygen to exit.",
            options = listOf("Veins", "Stomata", "Roots", "Petals"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
      Chapter(
        id = "c7_sci_2",
        bookId = "c7_sci",
        number = 2,
        title = "Heat and Temperature",
        summary = "Understand conduction, convection, radiation, and how clinical thermometers measure fever accurately.",
        readMinutes = 4,
        objectives = listOf(
          "Differentiate between conductors and insulators of heat",
          "Explain conduction, convection, and radiation with daily examples",
          "Understand sea breeze and land breeze patterns",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Three Ways Heat Travels",
            body = "Heat always flows from a hotter object to a cooler one until both reach the same temperature. In solids like metal spoons, heat moves particle by particle via conduction. In liquids and gases, warmer molecules rise while cooler ones sink, creating convection currents. Radiation needs no medium at all—that is how warmth from the Sun reaches Earth across empty space.",
          ),
          ChapterSection(
            heading = "Conductors, Insulators & Breezes",
            body = "Materials like copper and aluminium carry heat swiftly and are used for cooking pans. Wood, plastic, and trapped air slow heat down, making them good insulators for handles and winter woollens. Near coastlines, land heats faster than seawater during the day, pulling cool sea breeze inland; at night, the breeze reverses into a land breeze.",
          ),
        ),
        takeaways = listOf(
          "Conduction occurs in solids, convection in fluids, and radiation even in a vacuum.",
          "Dark colours absorb more radiant heat; light colours reflect more heat.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c7_sci_2_q1",
            type = QuestionType.MCQ,
            question = "By which mode of heat transfer does sunlight warm the Earth?",
            answer = "Sunlight crosses the vacuum of outer space without any material medium through radiation.",
            options = listOf("Conduction", "Convection", "Radiation", "Reflection"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c7_sci_2_q2",
            type = QuestionType.SHORT,
            question = "Why do we prefer wearing light-coloured cotton clothes in summer?",
            answer = "Light colours reflect most of the radiant heat falling on them and absorb very little, helping our body stay cool during hot summer days.",
            marks = "2 Marks",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 7 MATH ====================
  Book(
    id = "c7_math",
    classId = "class_7",
    subjectId = "math",
    title = "Foundations of Algebra",
    subtitle = "Integers, triangles & simple equations",
    boardLabel = "Class 7 · Core Textbook",
    coverArt = CoverArt.MATH,
    chapters = listOf(
      Chapter(
        id = "c7_math_1",
        bookId = "c7_math",
        number = 1,
        title = "Simple Equations",
        summary = "Turn everyday word puzzles into balanced algebraic equations and solve for unknown variables step by step.",
        readMinutes = 4,
        objectives = listOf(
          "Translate word statements into algebraic equations",
          "Balance both sides of an equation to isolate the variable",
          "Verify solutions by substituting back into the original equation",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Equations Act Like a Weighing Balance",
            body = "An equation says that two expressions have the exact same value, joined by an equals sign (=). Think of it as a classic weighing balance: whatever you add, subtract, multiply, or divide on the left pan, you must do the exact same thing on the right pan to keep the scale perfectly level.",
          ),
          ChapterSection(
            heading = "Transposing Terms Cleanly",
            body = "Instead of writing extra steps, we can transpose a term across the equals sign by reversing its operation. A plus becomes a minus, a minus becomes a plus, multiplication becomes division, and division becomes multiplication. For example, to solve 3x + 5 = 20, transpose 5 to get 3x = 15, then divide both sides by 3 to find x = 5.",
          ),
        ),
        takeaways = listOf(
          "Always apply the same arithmetic operation to both sides to preserve equality.",
          "Check your answer by substituting the value back into LHS and RHS.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c7_math_1_q1",
            type = QuestionType.SHORT,
            question = "Solve the equation: 4x - 7 = 17.",
            answer = "Transpose -7 to the right side: 4x = 17 + 7 = 24. Divide both sides by 4: x = 6. Check: 4(6) - 7 = 24 - 7 = 17.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c7_math_1_q2",
            type = QuestionType.MCQ,
            question = "Which value of m satisfies the equation 2m + 3 = 11?",
            answer = "Subtract 3 from both sides: 2m = 8. Dividing by 2 gives m = 4.",
            options = listOf("3", "4", "5", "7"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 8 SCIENCE ====================
  Book(
    id = "c8_sci",
    classId = "class_8",
    subjectId = "science",
    title = "Modern Science Explorer",
    subtitle = "Force, pressure, sound & electricity",
    boardLabel = "Class 8 · Core Textbook",
    coverArt = CoverArt.SCIENCE,
    chapters = listOf(
      Chapter(
        id = "c8_sci_1",
        bookId = "c8_sci",
        number = 1,
        title = "Force and Pressure",
        summary = "See how pushes, pulls, friction, gravity, and surface area shape everything from sharp knives to deep-sea diving.",
        readMinutes = 5,
        objectives = listOf(
          "Distinguish contact forces from non-contact forces",
          "Calculate pressure using Force divided by Area",
          "Explain everyday applications of atmospheric pressure",
        ),
        sections = listOf(
          ChapterSection(
            heading = "What a Force Can Do",
            body = "A push or pull acting on an object is called a force. A single well-timed force can set a stationary football rolling, halt a moving bicycle, bend a turning cricket shot, or even squeeze a soft sponge into a new shape. Forces like muscular effort and friction require touching (contact forces), whereas gravity, magnetism, and electrostatic pull act across empty distance (non-contact forces).",
          ),
          ChapterSection(
            heading = "Pressure = Force ÷ Area",
            body = "Why does a sharp knife slice tomatoes easily while a blunt knife struggles? Both receive the same push from your hand, yet the sharp blade focuses that force onto a razor-thin area. Pressure measures force applied per unit area. Smaller area produces greater pressure; wider area—like broad straps on a school bag—spreads the force and feels lighter on your shoulders.",
          ),
          ChapterSection(
            heading = "Pressure of Liquids and Our Atmosphere",
            body = "Liquids exert pressure not only on the floor of a container, but also sideways on its walls, growing stronger the deeper you dive. Similarly, the tall blanket of air above us exerts enormous atmospheric pressure on every surface. We do not feel crushed because the pressure inside our bodies perfectly balances the outside air.",
          ),
        ),
        takeaways = listOf(
          "Pressure equals Force divided by Area; its SI unit is Pascal (N/m²).",
          "Broad school-bag straps reduce shoulder pressure by increasing contact area.",
          "Liquid pressure increases steadily with depth.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c8_sci_1_q1",
            type = QuestionType.SHORT,
            question = "Why do heavy trucks have broad tyres and sometimes double wheels?",
            answer = "Broad tyres increase the surface area resting on the road. Since pressure equals force divided by area, a larger area spreads the truck's massive weight and reduces pressure on the road, preventing it from sinking.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c8_sci_1_q2",
            type = QuestionType.LONG,
            question = "Differentiate between contact and non-contact forces with two examples each.",
            answer = "Contact forces act only when two objects physically touch each other. Examples include muscular force (lifting a book) and frictional force (a rolling ball gradually slowing on grass). Non-contact forces act across a distance without touching. Examples include gravitational force (an apple falling to Earth) and magnetic force (a magnet attracting iron pins).",
            marks = "5 Marks",
          ),
          QuestionAnswer(
            id = "c8_sci_1_q3",
            type = QuestionType.MCQ,
            question = "If the area over which a constant force acts is doubled, the pressure becomes:",
            answer = "Pressure is inversely proportional to area. Doubling the area cuts the pressure in half.",
            options = listOf("Double", "Half", "Four times", "Unchanged"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 8 ENGLISH ====================
  Book(
    id = "c8_eng",
    classId = "class_8",
    subjectId = "english",
    title = "Honeydew Reader",
    subtitle = "Prose comprehension, poems & grammar",
    boardLabel = "Class 8 · Literature Reader",
    coverArt = CoverArt.HUMANITIES,
    chapters = listOf(
      Chapter(
        id = "c8_eng_1",
        bookId = "c8_eng",
        number = 1,
        title = "The Art of Active Listening",
        summary = "Strengthen reading comprehension, learn vocabulary in context, and practice clear spoken communication.",
        readMinutes = 4,
        objectives = listOf(
          "Identify main ideas and supporting details in a passage",
          "Build vocabulary through contextual clues",
          "Practice clear sentence pacing and pronunciation aloud",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Hearing vs. Active Listening",
            body = "Every day we hear hundreds of sounds—traffic horns, ceiling fans, distant conversations. Hearing happens automatically, but active listening is a deliberate skill. When you listen actively, your mind focuses on the speaker's meaning, tone, and intention rather than simply waiting for your turn to speak.",
          ),
          ChapterSection(
            heading = "Reading Aloud Builds Fluency",
            body = "Listening to well-paced speech while following printed text trains both your ear and your eye together. You naturally pick up where to pause at commas, how questions lift slightly at the end, and how stressed syllables clarify meaning. Try shadowing a short paragraph by reading along immediately after the Voice Assistant.",
          ),
        ),
        takeaways = listOf(
          "Active listening strengthens comprehension, memory, and empathy.",
          "Following printed text while listening improves spelling and natural rhythm.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c8_eng_1_q1",
            type = QuestionType.SHORT,
            question = "How is active listening different from simply hearing?",
            answer = "Hearing is an automatic physical process of noticing sounds, while active listening is a focused mental effort to understand the speaker's message, tone, and key ideas.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c8_eng_1_q2",
            type = QuestionType.MCQ,
            question = "Which punctuation mark signals a brief natural pause when reading aloud?",
            answer = "A comma indicates a short pause within a sentence so the listener can process separate phrases clearly.",
            options = listOf("Exclamation mark", "Comma", "Quotation mark", "Apostrophe"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),
)
