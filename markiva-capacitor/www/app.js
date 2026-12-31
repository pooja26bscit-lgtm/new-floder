const STORAGE_KEY = "markiva_learner_progress_v1";
const XP_PER_LESSON = 50;
const XP_PER_CORRECT = 25;

const CLASS_META = {
  PRIMARY: { label: "Primary (Classes 1–5)", note: "Storytelling, festivals, and hands-on cultural traditions." },
  MIDDLE: { label: "Middle School (Classes 6–8)", note: "Civilizations, crafts, culinary roots, and oral histories." },
  HIGH: { label: "High School (Classes 9–12)", note: "Architecture, mathematics, scripts, and historical analysis." },
  COLLEGE: { label: "College & Adult Learner", note: "In-depth cultural preservation, historiography, and global heritage." }
};

const REGIONS = ["All Regions", "Asia", "Europe", "Africa", "Americas", "Middle East", "Oceania"];
const SCHOOL_SUBJECTS = [
  "All School Subjects",
  "History & Civics",
  "Geography & Environment",
  "Math & Geometry",
  "Science & Materials",
  "Art & Literature"
];
const CATEGORIES = [
  "All Categories",
  "Architecture & Monuments",
  "Performing Arts & Music",
  "Culinary Traditions",
  "Festivals & Rituals",
  "Scripts & Oral Traditions",
  "Crafts & Textiles"
];

const LESSONS = [
  {
    id: "indus-stepwells",
    title: "Stepwells of Western India",
    subtitle: "Rani ki Vav and the Sacred Geometry of Water",
    region: "Asia",
    category: "Architecture & Monuments",
    recommendedClass: "HIGH",
    schoolSubject: "Geography & Environment",
    schoolTopic: "Water Conservation & Groundwater Table",
    textbookChapter: "Geography Ch. 3: Water Resources & Rainwater Harvesting",
    textbookExplanation: "In your Geography textbook, the water table is the underground level where soil and rock hold water. Stepwells like Rani ki Vav make this visible: as groundwater drops in dry months, people walk down deeper stone steps to reach it.",
    examTakeaways: ["Groundwater recharge depends on monsoon infiltration.", "Stepwells combine water storage with passive cooling."],
    flashcards: [
      { front: "Water Table", back: "Underground level where soil and rock are saturated with water—stepwells descend to reach it year-round." },
      { front: "Passive Cooling", back: "Using thick stone walls and deep shade below ground to lower air temperature without electricity." }
    ],
    era: "11th Century CE",
    origin: "Patan, Gujarat, India",
    minutes: 8,
    summary: "Explore how medieval Indian architects turned subterranean water reservoirs into inverted temples of stone, shade, and sculpture.",
    sections: [
      {
        heading: "Engineering for Monsoon Scarcity",
        body: "In arid regions of Gujarat and Rajasthan, monsoon rains arrive in brief, intense bursts. Stepwells—known locally as vav or baori—were engineered to capture and preserve groundwater year-round. Descending flights of stone steps allowed communities to reach the water table regardless of seasonal fluctuations."
      },
      {
        heading: "Rani ki Vav: An Inverted Temple",
        body: "Commissioned in the 11th century by Queen Udayamati in Patan, Rani ki Vav descends seven levels of sculpted pavilions. Rather than rising skyward like a traditional temple, its corridors plunge downward, honoring the sanctity of water with over 500 principal sculptures."
      },
      {
        heading: "Civic Gathering Spaces",
        body: "Beyond hydration, stepwells functioned as cool subterranean sanctuaries for travelers, traders, and local women during scorching summers."
      }
    ],
    keyFacts: [
      "Inscribed as a UNESCO World Heritage Site in 2014.",
      "Built in the Maru-Gurjara architectural style using sandstone.",
      "Features seven terraced levels reaching roughly 27 meters below ground."
    ]
  },
  {
    id: "japanese-kintsugi",
    title: "Kintsugi: The Art of Golden Joinery",
    subtitle: "Mending Broken Ceramics with Lacquer and Gold",
    region: "Asia",
    category: "Crafts & Textiles",
    recommendedClass: "MIDDLE",
    schoolSubject: "Science & Materials",
    schoolTopic: "Natural Polymers & Material Curing",
    textbookChapter: "Science Ch. 4: Natural Polymers, Resins & Material Properties",
    textbookExplanation: "Your Science textbook explains how monomers link into strong polymers. Kintsugi demonstrates natural polymerization: urushi tree sap reacts with moisture in warm air to cross-link into a tough, food-safe resin.",
    examTakeaways: ["Polymerization turns liquid sap into a durable solid network.", "Natural adhesives can be food-safe once cured."],
    flashcards: [
      { front: "Urushi Polymer", back: "Natural tree sap that hardens via moisture-activated polymerization into a waterproof, food-safe resin." },
      { front: "Wabi-Sabi", back: "Aesthetic principle appreciating natural aging, asymmetry, and repair." }
    ],
    era: "15th Century – Present",
    origin: "Kyoto & Honshu, Japan",
    minutes: 6,
    summary: "Discover the Japanese craft of repairing broken pottery with urushi lacquer dusted in gold, celebrating imperfection and resilience.",
    sections: [
      {
        heading: "Origins in Tea Ceremony Culture",
        body: "Kintsugi ('golden joinery') emerged alongside chanoyu, the Japanese tea ceremony, during the Muromachi period. When prized tea bowls cracked, artisans elevated the repair into a visible aesthetic statement."
      },
      {
        heading: "The Craft of Urushi Lacquer",
        body: "Traditional kintsugi relies on urushi—sap harvested from the Toxicodendron vernicifluum tree—which cures in warm, humid conditions into a durable, food-safe bond dusted with powdered gold."
      },
      {
        heading: "Philosophy of Wabi-Sabi",
        body: "Kintsugi embodies wabi-sabi, finding beauty in transience and imperfection, and mottainai, regret over waste."
      }
    ],
    keyFacts: [
      "Uses natural urushi tree sap rather than synthetic glue in traditional practice.",
      "Closely linked to the aesthetics of wabi-sabi and chanoyu.",
      "Three classic styles: crack (hibi), piece-method (makienaoshi), and joint-call (yobitsugi)."
    ]
  },
  {
    id: "west-african-griots",
    title: "Griots: Living Libraries of West Africa",
    subtitle: "Oral History, Genealogy, and the Kora",
    region: "Africa",
    category: "Scripts & Oral Traditions",
    recommendedClass: "COLLEGE",
    schoolSubject: "History & Civics",
    schoolTopic: "Oral Historiography & Medieval Mali Empire",
    textbookChapter: "History Ch. 5: Kingdoms, Empires & Oral Historical Sources",
    textbookExplanation: "History textbooks classify sources as archaeological, written, or oral. West African griots show why oral sources matter: trained historians memorized royal lineages, laws (Kouroukan Fouga), and treaties across centuries.",
    examTakeaways: ["Primary sources include oral epics alongside written chronicles.", "The Mali Empire flourished from the 13th century."],
    flashcards: [
      { front: "Jali / Griot", back: "West African oral historian, genealogist, poet, and diplomatic mediator." },
      { front: "Kora Acoustics", back: "21-string calabash harp-lute whose gourd acts as a natural sound resonator." }
    ],
    era: "13th Century – Present",
    origin: "Mali, Senegal, Guinea & The Gambia",
    minutes: 7,
    summary: "Learn how Mandé griots (jali) preserve centuries of history, diplomacy, and epic poetry through voice and the 21-string kora.",
    sections: [
      {
        heading: "Guardians of Memory",
        body: "Across the former Mali Empire, griots—known as jali in Mandinka—serve as historians, genealogists, mediators, and praise singers, memorizing epics such as the Epic of Sundiata."
      },
      {
        heading: "The Voice of the Kora",
        body: "Many griots accompany recitations on the kora, a 21-string bridge-harp crafted from a calabash gourd covered with cowhide and a hardwood neck."
      }
    ],
    keyFacts: [
      "The Mandé Charter (Kouroukan Fouga) is preserved through griot oral transmission.",
      "A traditional kora has 21 strings—11 played by the left hand and 10 by the right.",
      "Griots historically acted as royal advisors and conflict mediators."
    ]
  },
  {
    id: "andes-quipu",
    title: "Quipu: Knotted Records of the Andes",
    subtitle: "Tactile Information Systems of the Inca Empire",
    region: "Americas",
    category: "Scripts & Oral Traditions",
    recommendedClass: "COLLEGE",
    schoolSubject: "Math & Geometry",
    schoolTopic: "Base-10 Positional Number Systems",
    textbookChapter: "Mathematics Ch. 1: Place Value & Positional Number Systems",
    textbookExplanation: "In Mathematics, place value means a digit's position determines whether it counts ones, tens, or hundreds. Inca quipus show place value physically: knots higher up the cord count 100s and 10s, while bottom knots count 1s.",
    examTakeaways: ["Base-10 systems group quantities in powers of 10.", "Positional notation works even without written numerals."],
    flashcards: [
      { front: "Base-10 Place Value", back: "Higher knots on a cord represent 100s and 10s, while the lowest knot represents 1s." },
      { front: "Quipucamayoc", back: "Trained Inca record-keeper who encoded census and tribute data in knotted cords." }
    ],
    era: "c. 1400 – 1532 CE",
    origin: "Cusco & Andean South America",
    minutes: 7,
    summary: "Uncover how the Inca administered a vast mountain empire without alphabetic writing using knotted cotton and camelid-fiber cords.",
    sections: [
      {
        heading: "Anatomy of a Quipu",
        body: "A quipu consists of a horizontal primary cord from which dozens or thousands of dyed pendant cords hang. Specialists called quipucamayocs encoded data through cord color, spin direction, and knot type."
      },
      {
        heading: "Base-10 Accounting",
        body: "Numerical quipus used a decimal positional system: figure-eight knots marked single units, long knots indicated 2–9, and overhand knots represented tens, hundreds, and thousands."
      }
    ],
    keyFacts: [
      "Quipucamayocs ('keepers of the knots') managed imperial censuses and storehouses.",
      "Made from spun cotton or alpaca and llama wool.",
      "Used a base-10 positional system with distinct knot types."
    ]
  },
  {
    id: "alhambra-geometry",
    title: "Tessellations of the Alhambra",
    subtitle: "Mathematics, Light, and Poetry in Nasrid Granada",
    region: "Europe",
    category: "Architecture & Monuments",
    recommendedClass: "HIGH",
    schoolSubject: "Math & Geometry",
    schoolTopic: "Geometric Tessellations & Plane Symmetry",
    textbookChapter: "Mathematics Ch. 10: Symmetry, Rotations & Tessellations",
    textbookExplanation: "Geometry textbooks define tessellations as repeating shapes that cover a plane with zero gaps or overlaps. The Alhambra's tilework illustrates all 17 mathematical wallpaper symmetry groups.",
    examTakeaways: ["Angles meeting at a tessellation vertex sum to 360°.", "Symmetry includes translation, rotation, and reflection."],
    flashcards: [
      { front: "Tessellation", back: "Covering a flat surface with repeating geometric tiles without gaps or overlaps." },
      { front: "17 Symmetry Groups", back: "All mathematically possible 2D repeating patterns—rotations, reflections, and glide reflections." }
    ],
    era: "13th – 14th Century CE",
    origin: "Granada, Spain",
    minutes: 8,
    summary: "Examine how Nasrid artisans united geometric symmetry, Arabic calligraphy, and water courtyards inside the Alhambra palace complex.",
    sections: [
      {
        heading: "Infinite Symmetry in Tilework",
        body: "The Alhambra's glazed ceramic zellij mosaics and carved stucco panels showcase intricate geometric tessellations, displaying all 17 mathematical wallpaper symmetry groups."
      },
      {
        heading: "Calligraphy & Water Courtyards",
        body: "Walls are inscribed with poetry by court poets such as Ibn Zamrak, while narrow channels and fountains in the Court of the Lions naturally cool the air."
      }
    ],
    keyFacts: [
      "Built primarily under the Nasrid dynasty in the Emirate of Granada.",
      "Famed for muqarnas (honeycomb) vaulting and carved stucco.",
      "Inspired M. C. Escher's 20th-century studies of plane symmetry."
    ]
  },
  {
    id: "levant-mezze",
    title: "Hospitality & Spice in Levantine Cuisine",
    subtitle: "Bread, Olive Oil, and Shared Tables Across the Eastern Mediterranean",
    region: "Middle East",
    category: "Culinary Traditions",
    recommendedClass: "PRIMARY",
    schoolSubject: "Science & Materials",
    schoolTopic: "Food Preservation & Mediterranean Plants",
    textbookChapter: "Science Ch. 2: Microorganisms, Fermentation & Food Preservation",
    textbookExplanation: "Science textbooks explain how helpful bacteria preserve food by producing lactic acid. Turning milk into labneh and curing olives prevents spoilage by stopping harmful microbes.",
    examTakeaways: ["Beneficial fermentation extends shelf life and nutrition.", "Drying and salting remove moisture needed by spoilage bacteria."],
    flashcards: [
      { front: "Fermentation", back: "Beneficial bacteria turn yogurt into tangy labneh and preserve vegetables naturally." },
      { front: "Za'atar Blend", back: "Wild thyme + toasted sesame seeds + tangy sumac berries." }
    ],
    era: "Ancient – Present",
    origin: "Lebanon, Syria, Jordan & Palestine",
    minutes: 6,
    summary: "Taste the cultural history of the Levant through communal mezze, wild herbs like za'atar, and centuries-old preservation techniques.",
    sections: [
      {
        heading: "The Philosophy of Mezze",
        body: "Mezze is a social ritual of unhurried conversation. Small plates of hummus, baba ganoush, tabbouleh, and pickled turnips invite everyone at the table to share equally."
      },
      {
        heading: "Za'atar and Olive Oil",
        body: "Wild thyme blended with toasted sesame seeds and tangy sumac forms za'atar, paired with warm flatbread and cold-pressed olive oil from ancient terraced groves."
      }
    ],
    keyFacts: [
      "Sumac provides bright citrus-like acidity without lemon juice.",
      "Ancient olive trees in the Levant can live for over a thousand years.",
      "Hospitality (karam) is a central cultural value expressed through shared food."
    ]
  },
  {
    id: "maori-whakairo",
    title: "Māori Whakairo & Kapa Haka",
    subtitle: "Carved Whakapapa and Living Performance in Aotearoa",
    region: "Oceania",
    category: "Performing Arts & Music",
    recommendedClass: "MIDDLE",
    schoolSubject: "Art & Literature",
    schoolTopic: "Symbolism, Carving & Oral Storytelling",
    textbookChapter: "Social Studies Ch. 6: Cultural Identity, Symbolism & Community",
    textbookExplanation: "Social Studies textbooks explore how communities express identity through symbols. A Māori wharenui uses architectural symbolism—ridgepole as spine, rafters as ribs—to teach genealogy.",
    examTakeaways: ["Architecture can encode family history and community values.", "Performing arts preserve language and collective memory."],
    flashcards: [
      { front: "Whakapapa", back: "Genealogical framework connecting people, ancestors, and the natural environment." },
      { front: "Wharenui", back: "Carved Māori meeting house symbolically structured like an ancestor's body." }
    ],
    era: "Pre-European – Present",
    origin: "Aotearoa (New Zealand)",
    minutes: 7,
    summary: "Explore how Māori wood carving (whakairo) and performing arts (kapa haka) pass down genealogy, tribal identity, and reverence for the land.",
    sections: [
      {
        heading: "Wharenui as Ancestral Body",
        body: "A traditional Māori meeting house (wharenui) represents an ancestor's body: the ridgepole is the spine, the rafters are ribs, and carved panels record whakapapa (genealogy)."
      },
      {
        heading: "Kapa Haka in Community Life",
        body: "Kapa haka brings together choral singing (waiata), poi, and haka—ceremonial posture dances used to welcome guests or honor those who have passed."
      }
    ],
    keyFacts: [
      "Whakapapa traces interconnected lineage between people, ancestors, and nature.",
      "Kapa haka combines vocal harmony, rhythmic movement, and storytelling.",
      "Te Matatini is the premier national kapa haka festival in Aotearoa."
    ]
  },
  {
    id: "dia-de-muertos",
    title: "Día de los Muertos: Memory in Color",
    subtitle: "Ofrendas, Marigolds, and Mesoamerican Remembrance",
    region: "Americas",
    category: "Festivals & Rituals",
    recommendedClass: "PRIMARY",
    schoolSubject: "Art & Literature",
    schoolTopic: "Cultural Symbolism & Folk Art",
    textbookChapter: "Language & Art Ch. 4: Cultural Festivals & Visual Symbolism",
    textbookExplanation: "Art and Language textbooks highlight how festivals use color and objects as symbols. On Día de los Muertos, marigolds, candles, and ofrendas represent light, memory, and cultural syncretism.",
    examTakeaways: ["Syncretism blends Indigenous traditions with later influences.", "Visual symbols communicate shared meaning across generations."],
    flashcards: [
      { front: "Ofrenda", back: "Multi-tiered remembrance altar featuring photos, candles, water, and favorite foods." },
      { front: "Cempasúchil", back: "Bright orange Mexican marigold whose scent and color symbolize guiding light." }
    ],
    era: "Pre-Hispanic Roots – Present",
    origin: "Mexico & Mesoamerica",
    minutes: 6,
    summary: "Understand how Indigenous Mesoamerican traditions and Catholic All Saints' observances blended into a joyful celebration of remembrance.",
    sections: [
      {
        heading: "Building the Ofrenda",
        body: "Families construct multi-tiered home altars (ofrendas) adorned with photographs, candles, pan de muerto, and the favorite foods of departed loved ones."
      },
      {
        heading: "Cempasúchil and Symbolism",
        body: "Bright orange Mexican marigolds (cempasúchil) are arranged in petals and paths—their vibrant color and fragrance are believed to guide spirits back to their families."
      }
    ],
    keyFacts: [
      "Recognized by UNESCO as Intangible Cultural Heritage of Humanity in 2008.",
      "Ofrendas traditionally include elements of earth, wind, fire, and water.",
      "Cempasúchil comes from the Nahuatl word cempohualxochitl ('twenty flowers')."
    ]
  }
];

const QUIZ_QUESTIONS = [
  {
    id: "q-stepwells-1",
    lessonId: "indus-stepwells",
    prompt: "Why were stepwells like Rani ki Vav built with descending terraced levels?",
    options: [
      "To follow seasonal changes in the groundwater table while providing shade",
      "To serve as defensive underground fortresses against cavalry",
      "To store grain above the monsoon flood line",
      "To function as astronomical observatories"
    ],
    correctIndex: 0,
    explanation: "Descending flights of steps allowed communities to reach water year-round as the water table rose and fell."
  },
  {
    id: "q-stepwells-2",
    lessonId: "indus-stepwells",
    prompt: "In which Indian state is the 11th-century Rani ki Vav stepwell located?",
    options: ["Kerala", "Gujarat", "Assam", "Odisha"],
    correctIndex: 1,
    explanation: "Rani ki Vav is located in Patan, Gujarat, and was inscribed as a UNESCO World Heritage Site in 2014."
  },
  {
    id: "q-kintsugi-1",
    lessonId: "japanese-kintsugi",
    prompt: "What natural material forms the traditional adhesive in Japanese kintsugi?",
    options: ["Pine resin mixed with beeswax", "Urushi sap from the Japanese lacquer tree", "Rice starch paste", "Lime mortar"],
    correctIndex: 1,
    explanation: "Traditional kintsugi uses urushi tree sap, which cures into a durable, food-safe lacquer before being dusted with gold."
  },
  {
    id: "q-kintsugi-2",
    lessonId: "japanese-kintsugi",
    prompt: "Which Japanese aesthetic philosophy is most closely associated with kintsugi?",
    options: ["Wabi-sabi", "Ikebana", "Origami", "Kabuki"],
    correctIndex: 0,
    explanation: "Wabi-sabi embraces imperfection, transience, and visible history."
  },
  {
    id: "q-griots-1",
    lessonId: "west-african-griots",
    prompt: "What is the traditional 21-string bridge-harp played by many West African griots?",
    options: ["Sitar", "Kora", "Oud", "Balalaika"],
    correctIndex: 1,
    explanation: "The kora is a 21-string harp-lute made from a calabash gourd and hardwood neck."
  },
  {
    id: "q-griots-2",
    lessonId: "west-african-griots",
    prompt: "Which historical epic is famously preserved by Mandé griots?",
    options: ["The Epic of Gilgamesh", "The Epic of Sundiata", "The Kalevala", "The Tale of Genji"],
    correctIndex: 1,
    explanation: "The Epic of Sundiata recounts the life of Sundiata Keita, founder of the 13th-century Mali Empire."
  },
  {
    id: "q-quipu-1",
    lessonId: "andes-quipu",
    prompt: "What numerical base did Inca quipus use to record censuses and tributes?",
    options: ["Base 2 (binary)", "Base 10 (decimal)", "Base 12 (duodecimal)", "Base 60 (sexagesimal)"],
    correctIndex: 1,
    explanation: "Quipucamayocs encoded numbers in a base-10 positional system using distinct knot types."
  },
  {
    id: "q-quipu-2",
    lessonId: "andes-quipu",
    prompt: "Who were the trained specialists responsible for creating and reading quipus?",
    options: ["Quipucamayocs", "Samurai", "Druids", "Skalds"],
    correctIndex: 0,
    explanation: "Quipucamayocs ('keepers of the knots') maintained imperial records across the Inca road network."
  },
  {
    id: "q-alhambra-1",
    lessonId: "alhambra-geometry",
    prompt: "Which mathematical property is famously illustrated by the tilework of the Alhambra?",
    options: ["Non-Euclidean hyperbolic domes", "All 17 planar wallpaper symmetry groups", "Fibonacci spiral staircases", "Prime-number column spacing"],
    correctIndex: 1,
    explanation: "The Alhambra's geometric mosaics exhibit all 17 two-dimensional wallpaper symmetry groups."
  },
  {
    id: "q-alhambra-2",
    lessonId: "alhambra-geometry",
    prompt: "Which dynasty built the core palaces of the Alhambra in Granada?",
    options: ["Nasrid dynasty", "Mughal dynasty", "Ming dynasty", "Plantagenet dynasty"],
    correctIndex: 0,
    explanation: "The Nasrid dynasty constructed the Alhambra's iconic palaces during the 13th and 14th centuries."
  },
  {
    id: "q-levant-1",
    lessonId: "levant-mezze",
    prompt: "Which three core ingredients traditionally make up Levantine za'atar?",
    options: ["Cinnamon, cloves, and nutmeg", "Wild thyme, toasted sesame seeds, and sumac", "Turmeric, cumin, and fenugreek", "Saffron, cardamom, and rosewater"],
    correctIndex: 1,
    explanation: "Za'atar blends wild thyme with nutty toasted sesame seeds and tangy crimson sumac."
  },
  {
    id: "q-levant-2",
    lessonId: "levant-mezze",
    prompt: "What does the tradition of mezze primarily emphasize in Levantine dining?",
    options: ["Strict silent individual courses", "Communal sharing and unhurried hospitality", "Cooking exclusively over volcanic stone", "Serving desserts before savory dishes"],
    correctIndex: 1,
    explanation: "Mezze centers on shared small plates that encourage conversation and community."
  },
  {
    id: "q-maori-1",
    lessonId: "maori-whakairo",
    prompt: "In Māori culture, what does a traditional meeting house (wharenui) symbolically represent?",
    options: ["A sailing canoe's mast", "The body of an ancestor", "A volcanic crater", "A constellation of stars"],
    correctIndex: 1,
    explanation: "The wharenui embodies an ancestor—with ridgepole as spine, rafters as ribs, and carvings recording whakapapa."
  },
  {
    id: "q-maori-2",
    lessonId: "maori-whakairo",
    prompt: "What is the premier national kapa haka festival held in Aotearoa (New Zealand)?",
    options: ["Te Matatini", "Inti Raymi", "Gion Matsuri", "Naadam"],
    correctIndex: 0,
    explanation: "Te Matatini celebrates excellence in Māori performing arts across Aotearoa."
  },
  {
    id: "q-muertos-1",
    lessonId: "dia-de-muertos",
    prompt: "Which flower is traditionally used to guide spirits home to Día de los Muertos ofrendas?",
    options: ["Lotus", "Cempasúchil (Mexican marigold)", "Cherry blossom", "Bluebell"],
    correctIndex: 1,
    explanation: "Cempasúchil petals are laid in bright orange paths to guide loved ones' spirits home."
  },
  {
    id: "q-muertos-2",
    lessonId: "dia-de-muertos",
    prompt: "In what year was Día de los Muertos inscribed by UNESCO as Intangible Cultural Heritage?",
    options: ["1985", "1996", "2008", "2020"],
    correctIndex: 2,
    explanation: "UNESCO inscribed the Indigenous festivity dedicated to the dead in 2008."
  }
];

let state = loadState();
let activeTab = "home";
let activeLessonId = null;
let quizState = null;

function loadState() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      return {
        learnerName: parsed.learnerName || "Heritage Learner",
        learnerEmail: parsed.learnerEmail || "",
        learningClass: CLASS_META[parsed.learningClass] ? parsed.learningClass : "MIDDLE",
        loggedIn: Boolean(parsed.loggedIn),
        completed: Array.isArray(parsed.completed) ? parsed.completed : [],
        bookmarked: Array.isArray(parsed.bookmarked) ? parsed.bookmarked : [],
        quizScores: parsed.quizScores || {},
        totalXp: Number(parsed.totalXp) || 0
      };
    }
  } catch (_) {}
  return { learnerName: "Heritage Learner", learnerEmail: "", learningClass: "MIDDLE", loggedIn: false, completed: [], bookmarked: [], quizScores: {}, totalXp: 0 };
}

function saveState() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
  document.getElementById("headerXpPill").textContent = `${state.totalXp} XP`;
}

function getRankTitle(xp) {
  if (xp >= 600) return "Master Heritage Curator";
  if (xp >= 350) return "Cultural Archivist";
  if (xp >= 150) return "Heritage Explorer";
  return "Apprentice Traveler";
}

function init() {
  const regionSelect = document.getElementById("regionSelect");
  REGIONS.forEach((r) => {
    const opt = document.createElement("option");
    opt.value = r;
    opt.textContent = r;
    regionSelect.appendChild(opt);
  });

  const categorySelect = document.getElementById("categorySelect");
  CATEGORIES.forEach((c) => {
    const opt = document.createElement("option");
    opt.value = c;
    opt.textContent = c;
    categorySelect.appendChild(opt);
  });

  const subjectSelect = document.getElementById("subjectSelect");
  SCHOOL_SUBJECTS.forEach((s) => {
    const opt = document.createElement("option");
    opt.value = s;
    opt.textContent = s;
    subjectSelect.appendChild(opt);
  });

  document.getElementById("searchInput").addEventListener("input", render);
  regionSelect.addEventListener("change", render);
  categorySelect.addEventListener("change", render);
  subjectSelect.addEventListener("change", render);
  document.getElementById("myClassOnlyToggle").addEventListener("change", render);

  document.querySelectorAll(".nav-btn").forEach((btn) => {
    btn.addEventListener("click", () => {
      activeTab = btn.dataset.tab;
      activeLessonId = null;
      if (activeTab === "quiz") {
        startQuiz(null);
      } else {
        render();
      }
    });
  });

  document.getElementById("loginForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const name = document.getElementById("loginName").value.trim();
    const email = document.getElementById("loginEmail").value.trim();
    const password = document.getElementById("loginPassword").value;
    const learningClass = document.getElementById("loginClass").value;
    const errorEl = document.getElementById("loginError");

    if (name.length < 2) {
      errorEl.textContent = "Please enter your full name (at least 2 characters).";
      return;
    }
    if (!/^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/.test(email)) {
      errorEl.textContent = "Please enter a valid Email ID (e.g. name@example.com).";
      return;
    }
    if (password.length < 6) {
      errorEl.textContent = "Password must be at least 6 characters.";
      return;
    }
    if (!CLASS_META[learningClass]) {
      errorEl.textContent = "Please select which class you are learning in.";
      return;
    }

    errorEl.textContent = "";
    state.learnerName = name;
    state.learnerEmail = email;
    state.learningClass = learningClass;
    state.loggedIn = true;
    document.getElementById("loginPassword").value = "";
    saveState();
    syncAuthGate();
    render();
  });

  saveState();
  syncAuthGate();
  updateOfflineBadge();
  registerOfflineWorker();
  render();
}

function updateOfflineBadge() {
  const pill = document.getElementById("offlinePill");
  if (!pill) return;
  pill.textContent = navigator.onLine ? "Offline Ready" : "Offline Mode";
}

function registerOfflineWorker() {
  window.addEventListener("online", updateOfflineBadge);
  window.addEventListener("offline", updateOfflineBadge);
  if ("serviceWorker" in navigator) {
    navigator.serviceWorker.register("./sw.js").catch(() => {});
  }
}

function syncAuthGate() {
  const loginScreen = document.getElementById("loginScreen");
  const appShell = document.getElementById("appShell");
  if (state.loggedIn) {
    loginScreen.classList.add("hidden");
    appShell.classList.remove("hidden");
  } else {
    loginScreen.classList.remove("hidden");
    appShell.classList.add("hidden");
    document.getElementById("loginName").value = state.learnerName === "Heritage Learner" ? "" : state.learnerName;
    document.getElementById("loginEmail").value = state.learnerEmail || "";
    document.getElementById("loginClass").value = state.learningClass || "";
  }
}

function setActiveNav(tab) {
  document.querySelectorAll(".nav-btn").forEach((b) => {
    b.classList.toggle("active", b.dataset.tab === tab);
  });
}

function render() {
  setActiveNav(activeTab);
  const filterControls = document.getElementById("filterControls");
  const showFilters = activeTab === "search" && !activeLessonId;
  filterControls.classList.toggle("hidden", !showFilters);

  const main = document.getElementById("mainContent");
  main.innerHTML = "";

  if (activeLessonId) {
    renderLessonReader(main, activeLessonId);
    return;
  }

  if (activeTab === "home") {
    renderHomePage(main);
  } else if (activeTab === "search") {
    renderLessonList(main, false);
  } else if (activeTab === "bookmarks") {
    renderLessonList(main, true);
  } else if (activeTab === "textbook") {
    renderTextbookHelper(main);
  } else if (activeTab === "quiz") {
    renderQuiz(main);
  } else if (activeTab === "account") {
    renderProgress(main);
  }
}

function renderHomePage(container) {
  const activeClassInfo = CLASS_META[state.learningClass] || CLASS_META.MIDDLE;
  const hero = document.createElement("div");
  hero.className = "lesson-card";
  hero.innerHTML = `
    <h2 class="section-heading" style="margin-bottom:4px;">Welcome, ${state.learnerName}!</h2>
    <p class="lesson-meta">${activeClassInfo.label} • ${activeClassInfo.note}</p>
    <div class="btn-row" style="margin-top:10px;">
      <button class="btn btn-primary" id="homeSearchBtn">Search Topics</button>
      <button class="btn btn-secondary" id="homeTextbookBtn">Textbook Helper</button>
      <button class="btn btn-secondary" id="homeBookmarksBtn">Bookmarks (${state.bookmarked.length})</button>
      <button class="btn btn-secondary" id="homeAccountBtn">User Account</button>
    </div>
  `;
  hero.querySelector("#homeSearchBtn").addEventListener("click", () => { activeTab = "search"; render(); });
  hero.querySelector("#homeTextbookBtn").addEventListener("click", () => { activeTab = "textbook"; render(); });
  hero.querySelector("#homeBookmarksBtn").addEventListener("click", () => { activeTab = "bookmarks"; render(); });
  hero.querySelector("#homeAccountBtn").addEventListener("click", () => { activeTab = "account"; render(); });
  container.appendChild(hero);

  const stats = document.createElement("div");
  stats.className = "stats-grid";
  stats.innerHTML = `
    <div class="stat-box"><div class="stat-val">${state.completed.length}/${LESSONS.length}</div><div class="stat-lbl">Completed</div></div>
    <div class="stat-box"><div class="stat-val">${state.bookmarked.length}</div><div class="stat-lbl">Bookmarks</div></div>
    <div class="stat-box"><div class="stat-val">${state.totalXp}</div><div class="stat-lbl">Total XP</div></div>
  `;
  container.appendChild(stats);

  const recHeading = document.createElement("h3");
  recHeading.className = "section-heading";
  recHeading.textContent = `Recommended for ${activeClassInfo.label}`;
  container.appendChild(recHeading);

  const recLessons = LESSONS.filter((l) => l.recommendedClass === state.learningClass);
  recLessons.forEach((lesson) => {
    const card = document.createElement("article");
    card.className = "lesson-card";
    card.innerHTML = `
      <div class="card-thumb">${getTopicPictureSvg(lesson, 0)}</div>
      <div class="badge-row">
        <span class="badge badge-subject">${lesson.schoolSubject}</span>
        <span class="badge badge-region">${lesson.textbookChapter}</span>
      </div>
      <h4 class="lesson-title">${lesson.title}</h4>
      <p class="lesson-summary">${lesson.summary}</p>
      <button class="btn btn-primary open-home-btn">Open Lesson</button>
    `;
    card.querySelector(".open-home-btn").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    container.appendChild(card);
  });
}

let textbookQuery = "";

function renderTextbookHelper(container) {
  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = "Textbook Topic Helper";
  container.appendChild(heading);

  const searchCard = document.createElement("div");
  searchCard.className = "lesson-card";
  searchCard.innerHTML = `
    <p style="font-size:0.86rem; font-weight:700; color:var(--indigo); margin-bottom:8px;">
      Search any textbook chapter or topic to understand it with real-world culture &amp; heritage:
    </p>
    <input type="search" id="tbInput" class="search-input" placeholder="e.g. water table, place value, symmetry, polymer, fermentation..." value="${textbookQuery}" />
    <div class="chip-row">
      ${["Water Table", "Place Value", "Symmetry", "Polymers", "Fermentation", "Oral History"]
        .map((t) => `<button type="button" class="chip-btn" data-topic="${t}">${t}</button>`)
        .join("")}
    </div>
  `;
  container.appendChild(searchCard);

  const resultsEl = document.createElement("div");
  container.appendChild(resultsEl);

  const renderResults = () => {
    resultsEl.innerHTML = "";
    const q = textbookQuery.trim().toLowerCase();
    const matches = LESSONS.filter(
      (l) =>
        !q ||
        l.textbookChapter.toLowerCase().includes(q) ||
        l.textbookExplanation.toLowerCase().includes(q) ||
        l.schoolTopic.toLowerCase().includes(q) ||
        l.schoolSubject.toLowerCase().includes(q) ||
        l.title.toLowerCase().includes(q)
    );

    if (matches.length === 0) {
      const empty = document.createElement("div");
      empty.className = "lesson-card";
      empty.textContent = "No textbook topics matched. Try 'symmetry', 'place value', 'water table', or 'polymer'.";
      resultsEl.appendChild(empty);
      return;
    }

    matches.forEach((lesson) => {
      const card = document.createElement("article");
      card.className = "lesson-card";
      card.innerHTML = `
        <div class="card-thumb">${getTopicPictureSvg(lesson, 0)}</div>
      <div class="badge-row">
          <span class="badge badge-subject">${lesson.schoolSubject}</span>
          <span class="badge badge-region">${lesson.textbookChapter}</span>
        </div>
        <p class="lesson-summary">${lesson.textbookExplanation}</p>
        ${lesson.examTakeaways.map((t) => `<p class="exam-tip">✓ Exam Tip: ${t}</p>`).join("")}
        <div class="btn-row" style="margin-top:10px;">
          <button class="btn btn-primary open-tb-btn">Open Visual Lesson &amp; Flashcards</button>
        </div>
      `;
      card.querySelector(".open-tb-btn").addEventListener("click", () => {
        activeLessonId = lesson.id;
        render();
      });
      resultsEl.appendChild(card);
    });
  };

  searchCard.querySelector("#tbInput").addEventListener("input", (e) => {
    textbookQuery = e.target.value;
    renderResults();
  });
  searchCard.querySelectorAll(".chip-btn").forEach((btn) => {
    btn.addEventListener("click", () => {
      textbookQuery = btn.dataset.topic;
      searchCard.querySelector("#tbInput").value = textbookQuery;
      renderResults();
    });
  });

  renderResults();
}

function renderLessonList(container, bookmarksOnly) {
  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = bookmarksOnly ? "Saved Bookmarks" : "Search Culture & Heritage";
  container.appendChild(heading);

  const activeClassInfo = CLASS_META[state.learningClass] || CLASS_META.MIDDLE;
  const banner = document.createElement("div");
  banner.className = "class-banner";
  banner.textContent = `Tailored for ${activeClassInfo.label} — ${activeClassInfo.note}`;
  container.appendChild(banner);

  const q = document.getElementById("searchInput").value.trim().toLowerCase();
  const region = document.getElementById("regionSelect").value;
  const category = document.getElementById("categorySelect").value;
  const subject = document.getElementById("subjectSelect").value;
  const myClassOnly = document.getElementById("myClassOnlyToggle").checked;

  const filtered = LESSONS.filter((l) => {
    if (region !== "All Regions" && l.region !== region) return false;
    if (category !== "All Categories" && l.category !== category) return false;
    if (subject !== "All School Subjects" && l.schoolSubject !== subject) return false;
    if (bookmarksOnly && !state.bookmarked.includes(l.id)) return false;
    if (myClassOnly && l.recommendedClass !== state.learningClass) return false;
    if (!q) return true;
    return (
      l.title.toLowerCase().includes(q) ||
      l.subtitle.toLowerCase().includes(q) ||
      l.origin.toLowerCase().includes(q) ||
      l.schoolTopic.toLowerCase().includes(q) ||
      l.summary.toLowerCase().includes(q)
    );
  }).sort((a, b) => Number(b.recommendedClass === state.learningClass) - Number(a.recommendedClass === state.learningClass));

  if (filtered.length === 0) {
    const empty = document.createElement("div");
    empty.className = "lesson-card";
    empty.textContent = bookmarksOnly
      ? "No saved bookmarks yet. Tap Save on any lesson to bookmark it."
      : "No lessons match your search. Try another keyword or filter.";
    container.appendChild(empty);
    return;
  }

  filtered.forEach((lesson) => {
    const done = state.completed.includes(lesson.id);
    const saved = state.bookmarked.includes(lesson.id);

    const card = document.createElement("article");
    card.className = "lesson-card";
    card.innerHTML = `
      <div class="card-thumb">${getTopicPictureSvg(lesson, 0)}</div>
      <div class="badge-row">
        <span class="badge badge-region">${lesson.region}</span>
        <span class="badge badge-subject">${lesson.schoolSubject}</span>
        <span class="badge badge-category">${lesson.category}</span>
        <span class="badge badge-time">${lesson.minutes} min read</span>
        ${lesson.recommendedClass === state.learningClass ? '<span class="badge badge-rec">Recommended for Your Class</span>' : ""}
        ${done ? '<span class="badge badge-done">Completed</span>' : ""}
      </div>
      <h3 class="lesson-title">${lesson.title}</h3>
      <p class="lesson-meta">${lesson.origin} • ${lesson.era}</p>
      <p class="lesson-summary">${lesson.summary}</p>
      <div class="btn-row">
        <button class="btn btn-primary open-btn">Open Lesson</button>
        <button class="btn btn-secondary save-btn">${saved ? "Saved" : "Save"}</button>
      </div>
    `;
    card.querySelector(".open-btn").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    card.querySelector(".save-btn").addEventListener("click", () => {
      toggleBookmark(lesson.id);
      render();
    });
    container.appendChild(card);
  });
}

function getTopicPictureSvg(lesson, index) {
  if (index === 0) {
    const artByLesson = {
      "indus-stepwells": `
        <rect x="18" y="18" width="50" height="14" fill="#fff" stroke="#000"/><rect x="18" y="34" width="85" height="14" fill="#fff" stroke="#000"/><rect x="18" y="50" width="120" height="14" fill="#fff" stroke="#000"/>
        <rect x="150" y="42" width="110" height="36" fill="#000"/><text x="205" y="64" text-anchor="middle" font-size="10" fill="#fff" font-weight="700">Groundwater</text>`,
      "japanese-kintsugi": `
        <path d="M50,25 A55,50 0 0,0 160,25 Z" fill="#1a1a1a" stroke="#000"/>
        <polyline points="100,25 112,48 102,72" fill="none" stroke="#fff" stroke-width="3"/>
        <text x="215" y="52" text-anchor="middle" font-size="10" fill="#000" font-weight="700">Urushi + Gold Seam</text>`,
      "west-african-griots": `
        <circle cx="70" cy="48" r="28" fill="#e6e6e6" stroke="#000" stroke-width="2"/>
        <rect x="96" y="44" width="110" height="8" fill="#000"/>
        <line x1="70" y1="30" x2="206" y2="45" stroke="#000"/><line x1="70" y1="40" x2="206" y2="47" stroke="#000"/><line x1="70" y1="50" x2="206" y2="49" stroke="#000"/>
        <text x="245" y="52" text-anchor="middle" font-size="10" fill="#000" font-weight="700">21-String Kora</text>`,
      "andes-quipu": `
        <line x1="25" y1="22" x2="255" y2="22" stroke="#000" stroke-width="3"/>
        <line x1="70" y1="22" x2="70" y2="78" stroke="#000" stroke-width="1.5"/><circle cx="70" cy="36" r="5" fill="#000"/><text x="86" y="40" font-size="9" fill="#000">100s</text>
        <line x1="140" y1="22" x2="140" y2="78" stroke="#000" stroke-width="1.5"/><circle cx="140" cy="50" r="5" fill="#000"/><text x="156" y="54" font-size="9" fill="#000">10s</text>
        <line x1="210" y1="22" x2="210" y2="78" stroke="#000" stroke-width="1.5"/><circle cx="210" cy="66" r="5" fill="#000"/><text x="226" y="70" font-size="9" fill="#000">1s</text>`,
      "alhambra-geometry": `
        <rect x="40" y="16" width="24" height="24" fill="#000"/><rect x="64" y="16" width="24" height="24" fill="#fff" stroke="#000"/><rect x="88" y="16" width="24" height="24" fill="#000"/>
        <rect x="40" y="40" width="24" height="24" fill="#fff" stroke="#000"/><rect x="64" y="40" width="24" height="24" fill="#000"/><rect x="88" y="40" width="24" height="24" fill="#fff" stroke="#000"/>
        <text x="200" y="46" text-anchor="middle" font-size="10" fill="#000" font-weight="700">17 Symmetry Groups</text>`,
      "levant-mezze": `
        <circle cx="75" cy="48" r="28" fill="#fff" stroke="#000" stroke-width="2"/><circle cx="75" cy="48" r="14" fill="#e6e6e6" stroke="#000"/>
        <circle cx="145" cy="48" r="22" fill="#fff" stroke="#000" stroke-width="2"/>
        <text x="228" y="52" text-anchor="middle" font-size="10" fill="#000" font-weight="700">Shared Mezze</text>`,
      "maori-whakairo": `
        <polygon points="45,70 95,18 145,70" fill="#fff" stroke="#000" stroke-width="2"/>
        <rect x="58" y="70" width="74" height="16" fill="#000"/>
        <text x="215" y="52" text-anchor="middle" font-size="10" fill="#000" font-weight="700">Wharenui House</text>`,
      "dia-de-muertos": `
        <rect x="75" y="18" width="50" height="16" fill="#000"/><rect x="58" y="38" width="84" height="18" fill="#444"/><rect x="40" y="60" width="120" height="20" fill="#000"/>
        <text x="222" y="52" text-anchor="middle" font-size="10" fill="#000" font-weight="700">3-Tier Ofrenda</text>`
    };
    return `<svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="${lesson.title} illustration">${artByLesson[lesson.id] || ""}</svg>`;
  }
  if (index === 1) {
    return `
      <svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="How it works">
        <rect x="8" y="24" width="76" height="42" rx="6" fill="#f4f4f4" stroke="#000"/>
        <text x="46" y="49" text-anchor="middle" font-size="10" font-weight="700" fill="#000">1. Observe</text>
        <line x1="84" y1="45" x2="100" y2="45" stroke="#000" stroke-width="2"/>
        <rect x="100" y="24" width="76" height="42" rx="6" fill="#e6e6e6" stroke="#000"/>
        <text x="138" y="49" text-anchor="middle" font-size="10" font-weight="700" fill="#000">2. Apply</text>
        <line x1="176" y1="45" x2="192" y2="45" stroke="#000" stroke-width="2"/>
        <rect x="192" y="24" width="80" height="42" rx="6" fill="#000" stroke="#000"/>
        <text x="232" y="49" text-anchor="middle" font-size="10" font-weight="700" fill="#fff">3. Master</text>
      </svg>`;
  }
  return `
    <svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="${lesson.schoolTopic}">
      <rect x="8" y="10" width="264" height="32" rx="6" fill="#000"/>
      <text x="140" y="30" text-anchor="middle" font-size="10" font-weight="700" fill="#fff">${lesson.schoolSubject}</text>
      <rect x="8" y="50" width="264" height="32" rx="6" fill="#f4f4f4" stroke="#000"/>
      <text x="140" y="70" text-anchor="middle" font-size="10" font-weight="700" fill="#000">${lesson.schoolTopic}</text>
    </svg>`;
}

function buildDiagramSvg(lesson) {
  return `
    <div class="diagram-box">
      <div class="diagram-title">Visual Picture Gallery: ${lesson.schoolTopic}</div>
      <div class="picture-gallery">
        <div class="picture-card">
          ${getTopicPictureSvg(lesson, 0)}
          <div class="picture-caption">Fig 1: Heritage Structure (${lesson.origin})</div>
        </div>
        <div class="picture-card">
          ${getTopicPictureSvg(lesson, 1)}
          <div class="picture-caption">Fig 2: How It Works</div>
        </div>
        <div class="picture-card">
          ${getTopicPictureSvg(lesson, 2)}
          <div class="picture-caption">Fig 3: Textbook Concept (${lesson.schoolSubject})</div>
        </div>
      </div>
    </div>
  `;
}

function renderLessonReader(container, lessonId) {
  const lesson = LESSONS.find((l) => l.id === lessonId);
  if (!lesson) return;

  const done = state.completed.includes(lesson.id);
  const saved = state.bookmarked.includes(lesson.id);
  let cardIdx = 0;
  let flipped = false;

  const card = document.createElement("article");
  card.className = "reader-card";
  card.innerHTML = `
    <div class="btn-row" style="margin-bottom: 12px;">
      <button class="btn btn-secondary" id="backBtn">← Back</button>
      <button class="btn btn-secondary" id="listenBtn">🔊 Listen</button>
      <button class="btn btn-secondary" id="bookmarkBtn">${saved ? "Bookmarked" : "Bookmark"}</button>
      <button class="btn btn-primary" id="completeBtn" ${done ? "disabled" : ""}>
        ${done ? "Completed (+50 XP)" : "Mark Complete (+50 XP)"}
      </button>
      <button class="btn btn-secondary" id="lessonQuizBtn">Take Quiz</button>
    </div>
    <h2 class="section-heading" style="margin-bottom: 4px;">${lesson.title}</h2>
    <p class="reader-subtitle">${lesson.subtitle}</p>
    <p class="lesson-meta">${lesson.schoolSubject} • ${lesson.region} • ${lesson.origin} (${lesson.era})</p>
    <div class="textbook-box">
      <div class="textbook-chapter">Textbook Companion: ${lesson.textbookChapter}</div>
      <p style="font-size:0.9rem;">${lesson.textbookExplanation}</p>
      ${lesson.examTakeaways.map((t) => `<p class="exam-tip">✓ Exam Tip: ${t}</p>`).join("")}
    </div>
    ${buildDiagramSvg(lesson)}
    <div class="flashcard-box">
      <div class="diagram-title" style="margin-bottom:4px;">Interactive School Flashcards (<span id="fcCount">1/${lesson.flashcards.length}</span>)</div>
      <div class="flashcard-face" id="fcFace">${lesson.flashcards[0].front}</div>
      <div class="btn-row">
        <button class="btn btn-primary" id="fcFlipBtn">Flip Card</button>
        <button class="btn btn-secondary" id="fcNextBtn">Next Card →</button>
      </div>
    </div>
    ${lesson.sections
      .map(
        (s) => `
      <div class="reader-section">
        <h3>${s.heading}</h3>
        <p>${s.body}</p>
      </div>
    `
      )
      .join("")}
    <div class="facts-box">
      <h4>Key Heritage Facts</h4>
      <ul>${lesson.keyFacts.map((f) => `<li>${f}</li>`).join("")}</ul>
    </div>
  `;

  card.querySelector("#backBtn").addEventListener("click", () => {
    if (window.speechSynthesis) window.speechSynthesis.cancel();
    activeLessonId = null;
    render();
  });
  card.querySelector("#listenBtn").addEventListener("click", () => {
    if (!window.speechSynthesis) return;
    window.speechSynthesis.cancel();
    const text = `${lesson.title}. ${lesson.summary}. ` + lesson.sections.map((s) => `${s.heading}. ${s.body}`).join(" ");
    window.speechSynthesis.speak(new SpeechSynthesisUtterance(text));
  });
  const refreshFc = () => {
    const c = lesson.flashcards[cardIdx];
    card.querySelector("#fcFace").textContent = flipped ? c.back : c.front;
    card.querySelector("#fcCount").textContent = `${cardIdx + 1}/${lesson.flashcards.length}`;
  };
  card.querySelector("#fcFlipBtn").addEventListener("click", () => {
    flipped = !flipped;
    refreshFc();
  });
  card.querySelector("#fcNextBtn").addEventListener("click", () => {
    cardIdx = (cardIdx + 1) % lesson.flashcards.length;
    flipped = false;
    refreshFc();
  });

  card.querySelector("#backBtn").addEventListener("click", () => {
    activeLessonId = null;
    render();
  });
  card.querySelector("#bookmarkBtn").addEventListener("click", () => {
    toggleBookmark(lesson.id);
    render();
  });
  card.querySelector("#completeBtn").addEventListener("click", () => {
    if (!state.completed.includes(lesson.id)) {
      state.completed.push(lesson.id);
      state.totalXp += XP_PER_LESSON;
      saveState();
      render();
    }
  });
  card.querySelector("#lessonQuizBtn").addEventListener("click", () => {
    activeLessonId = null;
    activeTab = "quiz";
    startQuiz(lesson.id);
  });

  container.appendChild(card);
}

function toggleBookmark(lessonId) {
  const idx = state.bookmarked.indexOf(lessonId);
  if (idx >= 0) state.bookmarked.splice(idx, 1);
  else state.bookmarked.push(lessonId);
  saveState();
}

function startQuiz(lessonId) {
  const questions = lessonId ? QUIZ_QUESTIONS.filter((q) => q.lessonId === lessonId) : QUIZ_QUESTIONS;
  quizState = { lessonId, questions, index: 0, correct: 0, checked: false, selected: null };
  render();
}

function renderQuiz(container) {
  if (!quizState) startQuiz(null);
  const { questions, index } = quizState;

  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = quizState.lessonId ? "Lesson Knowledge Check" : "Global Heritage Quiz Arena";
  container.appendChild(heading);

  if (index >= questions.length) {
    const pct = Math.round((quizState.correct * 100) / questions.length);
    const earnedXp = quizState.correct * XP_PER_CORRECT;
    if (quizState.lessonId) {
      const prev = state.quizScores[quizState.lessonId] || 0;
      if (pct > prev) state.quizScores[quizState.lessonId] = pct;
    }
    state.totalXp += earnedXp;
    saveState();

    const summary = document.createElement("div");
    summary.className = "quiz-card";
    summary.innerHTML = `
      <h3 class="lesson-title">Quiz Complete!</h3>
      <p style="margin: 10px 0; font-size: 1rem; font-weight: 700;">
        Score: ${quizState.correct} / ${questions.length} (${pct}%) • Earned +${earnedXp} XP
      </p>
      <div class="btn-row">
        <button class="btn btn-primary" id="retryBtn">Retake Quiz</button>
        <button class="btn btn-secondary" id="allQuizBtn">Full 16-Question Quiz</button>
      </div>
    `;
    summary.querySelector("#retryBtn").addEventListener("click", () => startQuiz(quizState.lessonId));
    summary.querySelector("#allQuizBtn").addEventListener("click", () => startQuiz(null));
    container.appendChild(summary);
    return;
  }

  const q = questions[index];
  const card = document.createElement("div");
  card.className = "quiz-card";
  card.innerHTML = `
    <div class="badge-row">
      <span class="badge badge-region">Question ${index + 1} of ${questions.length}</span>
    </div>
    <h3 class="lesson-title" style="margin-bottom: 12px;">${q.prompt}</h3>
    <div id="optionsList">
      ${q.options
        .map(
          (opt, i) => `
        <label class="option-label">
          <input type="radio" name="quizOpt" value="${i}" ${quizState.checked ? "disabled" : ""} ${quizState.selected === i ? "checked" : ""} />
          <span>${opt}</span>
        </label>
      `
        )
        .join("")}
    </div>
    <div class="btn-row" style="margin-top: 10px;">
      <button class="btn btn-primary" id="checkBtn" ${quizState.checked ? "disabled" : ""}>Check Answer</button>
      ${quizState.checked ? `<button class="btn btn-secondary" id="nextBtn">${index === questions.length - 1 ? "Finish Quiz" : "Next Question →"}</button>` : ""}
    </div>
    <div id="feedbackArea"></div>
  `;

  if (quizState.checked) {
    const ok = quizState.selected === q.correctIndex;
    const fb = card.querySelector("#feedbackArea");
    fb.innerHTML = `
      <div class="feedback-banner ${ok ? "feedback-ok" : "feedback-err"}">
        <strong>${ok ? "Correct! +25 XP" : "Not quite — Answer: " + q.options[q.correctIndex]}</strong><br />
        ${q.explanation}
      </div>
    `;
  }

  card.querySelectorAll('input[name="quizOpt"]').forEach((el) => {
    el.addEventListener("change", (e) => {
      quizState.selected = Number(e.target.value);
    });
  });

  card.querySelector("#checkBtn").addEventListener("click", () => {
    if (quizState.selected === null) return;
    quizState.checked = true;
    if (quizState.selected === q.correctIndex) quizState.correct += 1;
    render();
  });

  const nextBtn = card.querySelector("#nextBtn");
  if (nextBtn) {
    nextBtn.addEventListener("click", () => {
      quizState.index += 1;
      quizState.checked = false;
      quizState.selected = null;
      render();
    });
  }

  container.appendChild(card);
}

function renderProgress(container) {
  const pct = Math.round((state.completed.length * 100) / LESSONS.length);
  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = "User Account & Progress";
  container.appendChild(heading);

  const stats = document.createElement("div");
  stats.className = "stats-grid";
  stats.innerHTML = `
    <div class="stat-box"><div class="stat-val">${state.completed.length}/${LESSONS.length}</div><div class="stat-lbl">Completed</div></div>
    <div class="stat-box"><div class="stat-val">${state.totalXp}</div><div class="stat-lbl">Total XP</div></div>
    <div class="stat-box"><div class="stat-val">${state.bookmarked.length}</div><div class="stat-lbl">Saved</div></div>
  `;
  container.appendChild(stats);

  const profile = document.createElement("div");
  profile.className = "progress-card";
  profile.innerHTML = `
    <p class="lesson-meta">Email: <strong>${state.learnerEmail || "Not set"}</strong> • Class: <strong>${(CLASS_META[state.learningClass] || CLASS_META.MIDDLE).label}</strong> • Rank: <strong>${getRankTitle(state.totalXp)}</strong></p>
    <div style="display:flex; gap:8px; margin-bottom:12px;">
      <input type="text" id="nameInput" class="search-input" value="${state.learnerName}" aria-label="Learner name" />
      <button class="btn btn-primary" id="saveNameBtn">Save</button>
    </div>
    <p style="font-size:0.9rem; font-weight:700;">Curriculum Mastery: ${pct}%</p>
    <div class="progress-track"><div class="progress-fill" style="width:${pct}%"></div></div>
    <div class="facts-box" style="margin-top:14px;">
      <h4>100% Offline &amp; Student-Friendly</h4>
      <p style="font-size:0.86rem;">All 8 lessons, textbook explanations, visual diagrams, flashcards, and quizzes are stored inside this app—no internet required. Your XP and bookmarks stay saved on your phone.</p>
    </div>
    <button class="btn btn-secondary" id="logoutBtn" style="margin-top: 14px;">Sign Out</button>
  `;
  profile.querySelector("#saveNameBtn").addEventListener("click", () => {
    const val = profile.querySelector("#nameInput").value.trim();
    if (val) {
      state.learnerName = val;
      saveState();
      render();
    }
  });
  profile.querySelector("#logoutBtn").addEventListener("click", () => {
    state.loggedIn = false;
    saveState();
    syncAuthGate();
  });
  container.appendChild(profile);
}

init();
