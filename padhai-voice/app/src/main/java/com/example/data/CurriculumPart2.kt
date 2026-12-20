package com.example.data

internal fun buildSeniorBooks(): List<Book> = listOf(
  // ==================== CLASS 9 SCIENCE ====================
  Book(
    id = "c9_sci",
    classId = "class_9",
    subjectId = "science",
    title = "Foundations of Science",
    subtitle = "Matter, motion, atoms & the living cell",
    boardLabel = "Class 9 · Core Textbook",
    coverArt = CoverArt.SCIENCE,
    chapters = listOf(
      Chapter(
        id = "c9_sci_1",
        bookId = "c9_sci",
        number = 1,
        title = "Matter in Our Surroundings",
        summary = "Understand the particle nature of matter, states of matter, diffusion, latent heat, and why evaporation cools.",
        readMinutes = 5,
        objectives = listOf(
          "Explain the three key properties of particles of matter",
          "Compare solids, liquids, and gases on shape, volume, and compressibility",
          "Describe evaporation and the four factors affecting its speed",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Particles Never Stop Moving",
            body = "Everything occupying space and having mass is matter—from a drop of rain to the air inside a balloon. Matter is composed of extraordinarily tiny particles that have spaces between them, stay in continuous motion, and attract each other. As temperature rises, particles gain kinetic energy and zip around noticeably faster.",
          ),
          ChapterSection(
            heading = "Solids, Liquids, and Gases",
            body = "Solids hold a fixed shape and volume because their particles cling together tightly. Liquids have a fixed volume yet flow effortlessly to take the shape of their container, with moderate forces between particles. Gases possess neither fixed shape nor fixed volume; their particles rush freely in all directions, making gases remarkably compressible.",
          ),
          ChapterSection(
            heading = "Evaporation & Why It Cools",
            body = "Unlike boiling, evaporation takes place quietly at any temperature below the boiling point—exclusively from the surface. Fast-moving surface particles absorb heat energy from their surroundings to escape as vapour, leaving the remaining surface noticeably cooler. That is why earthen pots (matkas) keep drinking water refreshing and why cotton clothes feel breezy on humid afternoons.",
          ),
        ),
        takeaways = listOf(
          "Higher temperature speeds up diffusion because particle kinetic energy rises.",
          "Evaporation rises with larger surface area, higher temperature, faster wind, and lower humidity.",
          "Latent heat changes the state of matter without changing its temperature.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c9_sci_1_q1",
            type = QuestionType.SHORT,
            question = "Why does water kept inside an earthen matka become cool in summer?",
            answer = "An earthen matka has countless tiny pores through which small amounts of water seep out. As this water evaporates into the warm summer air, it absorbs latent heat from the water left inside the pot, cooling it naturally.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c9_sci_1_q2",
            type = QuestionType.LONG,
            question = "Explain the four factors that influence the rate of evaporation.",
            answer = "First, increasing the surface area lets more particles escape at once, so wet clothes dry faster when spread out. Second, higher temperature gives particles extra kinetic energy to turn into vapour. Third, faster wind sweeps vapour away, keeping the air dry around the surface. Fourth, lower humidity allows the air to hold additional vapour, accelerating evaporation.",
            marks = "5 Marks",
          ),
          QuestionAnswer(
            id = "c9_sci_1_q3",
            type = QuestionType.MCQ,
            question = "Which state of matter is the most compressible?",
            answer = "Gases have huge empty spaces between rapidly moving particles, allowing them to be compressed easily into small cylinders like LPG or CNG.",
            options = listOf("Solid", "Liquid", "Gas", "All are equal"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
        ),
      ),
      Chapter(
        id = "c9_sci_2",
        bookId = "c9_sci",
        number = 2,
        title = "The Fundamental Unit of Life",
        summary = "Take a guided tour inside plant and animal cells—membrane, nucleus, mitochondria, and chloroplasts.",
        readMinutes = 5,
        objectives = listOf(
          "State why cells are the structural and functional unit of life",
          "Describe osmosis across a selectively permeable membrane",
          "Distinguish plant cells from animal cells",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Discovery & the Cell Membrane",
            body = "In 1665, Robert Hooke gazed through a simple microscope at thin slices of cork and noticed tiny honeycombed boxes he named cells. Every living organism is made of one or more cells. The outer plasma membrane works as a smart gatekeeper, letting useful gases and water pass while keeping harmful substances out.",
          ),
          ChapterSection(
            heading = "Powerhouse & Control Centre",
            body = "The nucleus directs every major cellular activity and stores DNA carrying hereditary instructions. Floating in the jelly-like cytoplasm are specialized organelles. Mitochondria are famously known as the powerhouse of the cell because they release energy in the form of ATP. Plant cells additionally possess rigid cell walls for strength and green chloroplasts for photosynthesis.",
          ),
        ),
        takeaways = listOf(
          "Mitochondria generate ATP—the energy currency of every living cell.",
          "Osmosis is the movement of water through a semi-permeable membrane from high to low water concentration.",
          "Plant cells have a cell wall and large central vacuole absent in animal cells.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c9_sci_2_q1",
            type = QuestionType.MCQ,
            question = "Which organelle is called the powerhouse of the cell?",
            answer = "Mitochondria produce energy-rich ATP molecules needed for cellular work and are therefore called the powerhouse of the cell.",
            options = listOf("Nucleus", "Mitochondria", "Ribosome", "Cell wall"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c9_sci_2_q2",
            type = QuestionType.SHORT,
            question = "Why is the plasma membrane described as selectively permeable?",
            answer = "The plasma membrane permits certain essential molecules like oxygen, carbon dioxide, and water to enter or exit the cell while blocking others, which makes it selectively permeable.",
            marks = "2 Marks",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 9 MATH ====================
  Book(
    id = "c9_math",
    classId = "class_9",
    subjectId = "math",
    title = "Essential Mathematics IX",
    subtitle = "Number systems, polynomials & geometry",
    boardLabel = "Class 9 · Core Textbook",
    coverArt = CoverArt.MATH,
    chapters = listOf(
      Chapter(
        id = "c9_math_1",
        bookId = "c9_math",
        number = 1,
        title = "Polynomials in One Variable",
        summary = "Classify linear, quadratic, and cubic polynomials, calculate degrees, and apply the Remainder Theorem.",
        readMinutes = 4,
        objectives = listOf(
          "Identify coefficients and the degree of any polynomial",
          "Find zeroes of a linear polynomial effortlessly",
          "Use algebraic identities to factorize expressions quickly",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Terms, Coefficients & Degree",
            body = "A polynomial in one variable x combines powers of x with non-negative whole-number exponents and constant coefficients. The highest power of the variable is called its degree. Degree 1 polynomials like 2x + 5 are linear; degree 2 like x² - 4x + 4 are quadratic; and degree 3 like x³ + 1 are cubic.",
          ),
          ChapterSection(
            heading = "Zeroes of a Polynomial",
            body = "A real number c is called a zero of a polynomial p(x) if substituting x = c gives p(c) = 0. Visually, zeroes mark the exact points where the graph of the polynomial crosses the horizontal x-axis. Remember: a non-zero constant polynomial has degree zero and no zeroes at all.",
          ),
        ),
        takeaways = listOf(
          "Exponents in a polynomial must always be whole numbers (0, 1, 2, 3, …).",
          "A linear polynomial ax + b has exactly one zero: x = -b / a.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c9_math_1_q1",
            type = QuestionType.SHORT,
            question = "Find the zero of the polynomial p(x) = 3x - 9.",
            answer = "Set p(x) = 0: 3x - 9 = 0, so 3x = 9, which gives x = 3. Thus, 3 is the zero of the polynomial.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c9_math_1_q2",
            type = QuestionType.MCQ,
            question = "What is the degree of the polynomial 5x³ + 4x² + 7x - 2?",
            answer = "The degree is the highest exponent of the variable x, which is 3.",
            options = listOf("2", "3", "5", "7"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 10 SCIENCE ====================
  Book(
    id = "c10_sci",
    classId = "class_10",
    subjectId = "science",
    title = "Board Mastery Science",
    subtitle = "Chemical reactions, optics, electricity & life",
    boardLabel = "Class 10 · Board Edition",
    coverArt = CoverArt.SCIENCE,
    chapters = listOf(
      Chapter(
        id = "c10_sci_1",
        bookId = "c10_sci",
        number = 1,
        title = "Chemical Reactions and Equations",
        summary = "Balance chemical equations cleanly and distinguish combination, decomposition, displacement, and redox reactions.",
        readMinutes = 6,
        objectives = listOf(
          "Recognize observable signs of a chemical reaction",
          "Balance chemical equations obeying the Law of Conservation of Mass",
          "Identify oxidation and reduction in everyday redox reactions",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Signs a Chemical Reaction Occurred",
            body = "Whenever substances rearrange their atoms to form new products, a chemical reaction takes place. You can often spot one through four clues: a change in state, a vivid shift in colour, evolution of a gas bubble, or a noticeable rise or drop in temperature—like burning magnesium ribbon dazzling with a bright white flame.",
          ),
          ChapterSection(
            heading = "Balancing Equations & Conservation of Mass",
            body = "According to the Law of Conservation of Mass, atoms are neither created nor destroyed during a chemical change. Therefore, the total number of atoms of each element must remain identical on the reactant side and the product side. We balance equations by adjusting whole-number coefficients in front of formulas—never by altering subscripts inside them.",
          ),
          ChapterSection(
            heading = "Major Reaction Families",
            body = "In a combination reaction, two or more reactants unite into one product, such as quicklime reacting with water to produce slaked lime with heat. Decomposition works in reverse: one compound breaks into simpler parts using heat, light, or electricity. In a displacement reaction, a more reactive metal like iron pushes copper out of copper sulphate solution.",
          ),
          ChapterSection(
            heading = "Oxidation, Reduction, Corrosion & Rancidity",
            body = "Gaining oxygen or losing hydrogen is oxidation; losing oxygen or gaining hydrogen is reduction. When both occur together, we call it a redox reaction. Everyday examples of slow oxidation include iron rusting into reddish-brown flakes (corrosion) and oily snacks turning stale over time (rancidity), prevented by airtight jars or flushing chips bags with nitrogen gas.",
          ),
        ),
        takeaways = listOf(
          "Always adjust coefficients in front of chemical formulas—never change subscripts.",
          "Exothermic reactions release heat; endothermic reactions absorb heat.",
          "Flushing food packets with unreactive nitrogen slows down rancidity.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c10_sci_1_q1",
            type = QuestionType.SHORT,
            question = "Why should a magnesium ribbon be cleaned before burning in air?",
            answer = "Magnesium ribbon reacts slowly with oxygen in the air to form a dull protective layer of basic magnesium oxide on its surface. Cleaning it with sandpaper removes this layer so the metal burns briskly and cleanly.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c10_sci_1_q2",
            type = QuestionType.SHORT,
            question = "Why are packets of potato chips flushed with nitrogen gas?",
            answer = "Oils and fats in chips oxidize when exposed to air, turning them rancid with an unpleasant smell and taste. Flushing packets with unreactive nitrogen displaces oxygen and keeps the snacks crisp and fresh.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c10_sci_1_q3",
            type = QuestionType.LONG,
            question = "Explain combination and decomposition reactions with one balanced equation for each.",
            answer = "In a combination reaction, two or more substances combine to form a single product. Example: calcium oxide (quicklime) reacts vigorously with water to produce calcium hydroxide (slaked lime): CaO + H₂O → Ca(OH)₂ + Heat. In a decomposition reaction, a single reactant breaks down into two or more simpler substances. Example: heating calcium carbonate yields calcium oxide and carbon dioxide: CaCO₃ —(Heat)→ CaO + CO₂. Therefore, decomposition is often called the opposite of combination.",
            marks = "5 Marks",
          ),
          QuestionAnswer(
            id = "c10_sci_1_q4",
            type = QuestionType.MCQ,
            question = "When iron nails are dipped in blue copper sulphate solution, the solution turns:",
            answer = "Iron is more reactive than copper and displaces it from copper sulphate, forming light green iron(II) sulphate solution while brownish copper coats the nail.",
            options = listOf("Bright red", "Pale green", "Dark violet", "Colourless"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c10_sci_1_q5",
            type = QuestionType.MCQ,
            question = "Which gas is evolved when dilute hydrochloric acid reacts with zinc granules?",
            answer = "Active metals react with dilute acids to produce salt and hydrogen gas, which burns with a characteristic pop sound.",
            options = listOf("Oxygen", "Carbon dioxide", "Hydrogen", "Nitrogen"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
        ),
      ),
      Chapter(
        id = "c10_sci_2",
        bookId = "c10_sci",
        number = 2,
        title = "Electricity & Ohm's Law",
        summary = "Grasp electric current, potential difference, resistance, series vs parallel circuits, and Joule's heating.",
        readMinutes = 5,
        objectives = listOf(
          "Define electric current and potential difference with SI units",
          "Apply Ohm's Law (V = IR) to solve simple circuit problems",
          "Compare series and parallel resistor connections in homes",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Current and Potential Difference",
            body = "Electric current is the rate of flow of electric charge through a conductor, measured in amperes (A) using an ammeter placed in series. Potential difference—measured in volts (V) using a voltmeter in parallel—is the work done to carry a unit charge between two points, provided by cells or batteries.",
          ),
          ChapterSection(
            heading = "Ohm's Law & Circuit Connections",
            body = "At constant temperature, the current flowing through a metallic conductor is directly proportional to the potential difference across its ends: V = I × R. Here R stands for resistance in ohms (Ω). Home appliances are wired in parallel so each device receives full voltage independently and switching off one fan does not turn off the room lights.",
          ),
        ),
        takeaways = listOf(
          "V = I × R (Voltage = Current × Resistance).",
          "In parallel circuits, voltage stays equal across every branch and total resistance drops.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c10_sci_2_q1",
            type = QuestionType.SHORT,
            question = "State Ohm's Law and name its three physical quantities with SI units.",
            answer = "Ohm's Law states that at constant temperature, the current through a metallic conductor is directly proportional to the potential difference across its ends (V = I × R). Voltage (V) is in volts, Current (I) is in amperes, and Resistance (R) is in ohms.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c10_sci_2_q2",
            type = QuestionType.MCQ,
            question = "If a 12 V battery drives a 2 A current through a resistor, what is its resistance?",
            answer = "Using R = V / I, we get R = 12 / 2 = 6 ohms.",
            options = listOf("4 Ω", "6 Ω", "10 Ω", "24 Ω"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 10 SOCIAL SCIENCE ====================
  Book(
    id = "c10_sst",
    classId = "class_10",
    subjectId = "social",
    title = "India & the Modern World",
    subtitle = "Nationalism, resources & democratic politics",
    boardLabel = "Class 10 · Board Edition",
    coverArt = CoverArt.HUMANITIES,
    chapters = listOf(
      Chapter(
        id = "c10_sst_1",
        bookId = "c10_sst",
        number = 1,
        title = "Resources and Development",
        summary = "Learn how resources are classified, why sustainable development matters, and how India conserves fertile soils.",
        readMinutes = 4,
        objectives = listOf(
          "Classify resources as renewable, non-renewable, biotic, and abiotic",
          "Define sustainable development in plain language",
          "Identify major Indian soil types and conservation practices",
        ),
        sections = listOf(
          ChapterSection(
            heading = "What Makes Something a Resource?",
            body = "Everything available in our environment that satisfies human needs is a resource—provided it is technologically accessible, economically feasible, and culturally acceptable. Humans themselves sit at the heart of resource creation because our knowledge and skill transform raw materials into useful tools, energy, and shelter.",
          ),
          ChapterSection(
            heading = "Sustainable Development & Soil Conservation",
            body = "Reckless overuse of fossil fuels, forests, and groundwater threatens future generations. Sustainable development means progressing today without harming the environment or exhausting supplies tomorrow. In agriculture, practices like contour ploughing, terrace farming on hills, shelter belts of trees, and crop rotation keep India's rich alluvial and black soils fertile against erosion.",
          ),
        ),
        takeaways = listOf(
          "Renewable resources (sunlight, wind, water) replenish naturally over time.",
          "Terrace farming and shelter belts dramatically reduce soil erosion.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c10_sst_1_q1",
            type = QuestionType.SHORT,
            question = "What is meant by sustainable economic development?",
            answer = "Sustainable economic development means development that takes place without damaging the environment and without compromising the ability of future generations to meet their own needs.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c10_sst_1_q2",
            type = QuestionType.MCQ,
            question = "Which soil type is famous for growing cotton in the Deccan Plateau?",
            answer = "Black soil (regur soil) retains moisture remarkably well and is ideal for cotton cultivation in Maharashtra, Gujarat, and Madhya Pradesh.",
            options = listOf("Alluvial soil", "Black soil", "Arid soil", "Laterite soil"),
            correctOptionIndex = 1,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 10 ENGLISH ====================
  Book(
    id = "c10_eng",
    classId = "class_10",
    subjectId = "english",
    title = "First Flight Anthology",
    subtitle = "Stories, poetry, essays & exam answers",
    boardLabel = "Class 10 · Literature Edition",
    coverArt = CoverArt.HUMANITIES,
    chapters = listOf(
      Chapter(
        id = "c10_eng_1",
        bookId = "c10_eng",
        number = 1,
        title = "Courage & Unshakable Hope",
        summary = "Analyze themes of perseverance, tone, imagery, and how to write high-scoring analytical answers.",
        readMinutes = 4,
        objectives = listOf(
          "Trace character motivation through turning points",
          "Recognize irony and metaphor in narrative prose",
          "Structure concise 3-part board exam answers",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Faith in the Face of Loss",
            body = "Great literature repeatedly explores how ordinary people react when sudden storms overturn their plans. When a farmer sees hail flatten a ripening harvest, despair is understandable—yet turning grief into quiet determination reveals deep human resilience. Writers often pair simple language with vivid weather imagery so readers feel the emotional shift firsthand.",
          ),
          ChapterSection(
            heading = "Crafting Clear Exam Answers",
            body = "A strong literature answer follows three clean beats: start with a direct topic sentence answering the question, back it up with one concrete detail or turning point from the chapter, and close with a short line connecting back to the theme or character trait. Reading your draft aloud immediately exposes awkward phrasing.",
          ),
        ),
        takeaways = listOf(
          "Anchor every analytical answer with one specific event from the chapter.",
          "Irony occurs when the outcome surprises expectations in a meaningful way.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c10_eng_1_q1",
            type = QuestionType.SHORT,
            question = "What are the three parts of a well-structured literature answer?",
            answer = "A strong literature answer opens with a direct topic sentence, supports it with a specific incident or detail from the text, and concludes with a brief insight linking back to the chapter's theme.",
            marks = "2 Marks",
          ),
          QuestionAnswer(
            id = "c10_eng_1_q2",
            type = QuestionType.MCQ,
            question = "Which literary device occurs when the actual result is the opposite of what is expected?",
            answer = "Irony highlights a sharp, meaningful contrast between expectation and reality.",
            options = listOf("Simile", "Alliteration", "Irony", "Rhyme"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
        ),
      ),
    ),
  ),

  // ==================== CLASS 10 MATH ====================
  Book(
    id = "c10_math",
    classId = "class_10",
    subjectId = "math",
    title = "Board Mastery Mathematics",
    subtitle = "Trigonometry, quadratics & statistics",
    boardLabel = "Class 10 · Board Edition",
    coverArt = CoverArt.MATH,
    chapters = listOf(
      Chapter(
        id = "c10_math_1",
        bookId = "c10_math",
        number = 1,
        title = "Introduction to Trigonometry",
        summary = "Explore sine, cosine, and tangent ratios in right triangles and memorize standard angle values effortlessly.",
        readMinutes = 4,
        objectives = listOf(
          "Identify hypotenuse, opposite, and adjacent sides relative to an angle",
          "Recall exact trigonometric ratios for 0°, 30°, 45°, 60°, and 90°",
          "Verify the Pythagorean identity sin²θ + cos²θ = 1",
        ),
        sections = listOf(
          ChapterSection(
            heading = "Ratios Inside a Right Triangle",
            body = "Trigonometry connects the angles of a right-angled triangle to the ratios of its sides. Relative to an acute angle θ, the side opposite the right angle is always the hypotenuse. Sine θ equals Opposite over Hypotenuse; Cosine θ equals Adjacent over Hypotenuse; and Tangent θ equals Opposite over Adjacent.",
          ),
          ChapterSection(
            heading = "The Core Identity",
            body = "For any acute angle θ, squaring sine and cosine and adding them always gives exactly 1: sin²θ + cos²θ = 1. That remarkable consistency comes directly from the Pythagoras theorem and powers everything from measuring tall mountains to navigating ships and satellites.",
          ),
        ),
        takeaways = listOf(
          "sin θ = Opposite / Hypotenuse, cos θ = Adjacent / Hypotenuse, tan θ = Opposite / Adjacent.",
          "At 45°, sin 45° = cos 45° = 1/√2 and tan 45° = 1.",
          "sin²θ + cos²θ = 1 holds true for every angle θ.",
        ),
        questions = listOf(
          QuestionAnswer(
            id = "c10_math_1_q1",
            type = QuestionType.MCQ,
            question = "What is the exact value of tan 45° + sin 90°?",
            answer = "Since tan 45° = 1 and sin 90° = 1, their sum is 1 + 1 = 2.",
            options = listOf("0", "1", "2", "√2"),
            correctOptionIndex = 2,
            marks = "1 Mark",
          ),
          QuestionAnswer(
            id = "c10_math_1_q2",
            type = QuestionType.SHORT,
            question = "If sin A = 3/5 in a right triangle, find cos A.",
            answer = "Using sin²A + cos²A = 1: (3/5)² + cos²A = 1, so cos²A = 1 - 9/25 = 16/25. Taking the positive square root gives cos A = 4/5.",
            marks = "2 Marks",
          ),
        ),
      ),
    ),
  ),
)
