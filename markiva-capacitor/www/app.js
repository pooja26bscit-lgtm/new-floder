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
    id: "silk-road-bookmark",
    title: "The Ancient Silk Road Bookmark",
    subtitle: "Ornate Patterns, Traditional Dyes, and Centuries of Travel and Trade",
    region: "Asia",
    category: "Crafts & Textiles",
    recommendedClass: "MIDDLE",
    schoolSubject: "History & Civics",
    schoolTopic: "Ancient Trade Routes & Cultural Exchange",
    textbookChapter: "History Ch. 4: The Silk Road & Ancient Trade Networks",
    textbookExplanation: "In your History textbook, the Silk Road was a network of land and sea routes linking East Asia, India, Persia, and the Mediterranean. Traders carried silk, spices, paper, and ideas—and left shared art patterns across continents.",
    examTakeaways: ["Silk Road connected Asia, the Middle East, and Europe.", "Trade spread both goods and cultural traditions."],
    flashcards: [
      { front: "Silk Road", back: "Ancient trade network linking China, Central Asia, India, Persia, and Europe." },
      { front: "Natural Dyes", back: "Colors made from plants, roots, and minerals used in traditional woven textiles." }
    ],
    era: "2nd Century BCE – 15th Century CE",
    origin: "Xi'an to Samarkand & Mediterranean",
    minutes: 5,
    summary: "Explore ornate patterns, traditional dyes, and centuries of travel and trade along the Silk Road.",
    sections: [
      {
        heading: "A Road of Ideas and Art",
        body: "The Silk Road was not one single road. It was a web of caravan trails and oasis cities where merchants, scholars, and artists met and shared textiles, stories, and designs."
      },
      {
        heading: "Traditional Dyes and Patterns",
        body: "Weavers used natural plant and mineral dyes—like indigo, madder root, and walnut—to create lasting geometric and floral motifs on silk and paper bookmarks."
      }
    ],
    keyFacts: [
      "Connected East Asia with the Mediterranean for over 1,500 years.",
      "Carried silk, paper-making, spices, and artistic motifs.",
      "Saved offline for quick 5-minute reading."
    ]
  },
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
    textbookExplanation: "In your Geography textbook, the water table is the level underground where soil holds water. Stepwells like Rani ki Vav show this clearly: when water drops in summer, people walk down more steps to reach it.",
    examTakeaways: ["Groundwater fills up during rainy months.", "Stepwells store water and keep the air cool."],
    flashcards: [
      { front: "Water Table", back: "Underground level where soil and rock are saturated with water—stepwells descend to reach it year-round." },
      { front: "Passive Cooling", back: "Using thick stone walls and deep shade below ground to lower air temperature without electricity." }
    ],
    era: "11th Century CE",
    origin: "Patan, Gujarat, India",
    minutes: 8,
    summary: "Learn how builders in old India made deep stone water wells that stayed cool and held water all year.",
    sections: [
      {
        heading: "Saving Rainwater in Dry Places",
        body: "In dry parts of Gujarat and Rajasthan, heavy rain falls only for a few months. People built deep stone wells with steps, called vav or baori, to save rainwater underground so everyone had water all year."
      },
      {
        heading: "Rani ki Vav: A Temple Going Down",
        body: "Queen Udayamati built Rani ki Vav in the 11th century. Instead of going up like a tall building, it goes seven floors down into the earth with beautiful stone carvings."
      },
      {
        heading: "A Cool Meeting Place",
        body: "Stepwells were not only for drinking water. Thick stone walls and deep shade kept the air cool, so travelers and local people rested there during hot summers."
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
    textbookExplanation: "Your Science textbook talks about how small parts join to make strong materials called polymers. In Kintsugi, natural tree sap joins with moisture in the air to turn into a hard, waterproof glue.",
    examTakeaways: ["Tree sap hardens into a strong, waterproof glue.", "Fixing broken things avoids waste."],
    flashcards: [
      { front: "Urushi Polymer", back: "Natural tree sap that hardens via moisture-activated polymerization into a waterproof, food-safe resin." },
      { front: "Wabi-Sabi", back: "Aesthetic principle appreciating natural aging, asymmetry, and repair." }
    ],
    era: "15th Century – Present",
    origin: "Kyoto & Honshu, Japan",
    minutes: 6,
    summary: "See how Japanese artists fix broken bowls with tree sap and gold, showing that imperfection can be beautiful.",
    sections: [
      {
        heading: "How It Started",
        body: "Kintsugi means 'golden joinery'. Long ago in Japan, when a favorite tea bowl broke, artists did not throw it away. They fixed it carefully and made the crack shine with gold."
      },
      {
        heading: "Using Natural Tree Sap",
        body: "Artists use urushi, a natural sap from a tree. In warm, damp air, the sap dries into a strong, food-safe glue, and gold powder is dusted on top."
      },
      {
        heading: "A Lesson About Life",
        body: "Kintsugi teaches us not to hide mistakes or broken things. Fixing what we have with care makes it special."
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
    textbookExplanation: "History textbooks explain that we learn about the past from old objects, books, and spoken stories. West African griots show how spoken stories kept laws and kingdom history alive for hundreds of years.",
    examTakeaways: ["Spoken stories are important history sources.", "The Mali Empire grew strong in the 13th century."],
    flashcards: [
      { front: "Jali / Griot", back: "West African oral historian, genealogist, poet, and diplomatic mediator." },
      { front: "Kora Acoustics", back: "21-string calabash harp-lute whose gourd acts as a natural sound resonator." }
    ],
    era: "13th Century – Present",
    origin: "Mali, Senegal, Guinea & The Gambia",
    minutes: 7,
    summary: "Meet the storytellers of West Africa who remember centuries of history through songs and a 21-string harp.",
    sections: [
      {
        heading: "Keepers of History",
        body: "In West Africa, griots (also called jali) are trained storytellers and historians. Before books were common, they remembered family trees, laws, and famous stories like King Sundiata."
      },
      {
        heading: "Music with the Kora",
        body: "Griots often play a 21-string instrument called a kora. Made from a large dried gourd and wood, its gentle music helps listeners remember the stories."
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
    textbookExplanation: "In Math, place value means where a number sits tells us if it is ones, tens, or hundreds. Inca quipus show this with knots: high knots mean 100s, middle knots mean 10s, and low knots mean 1s.",
    examTakeaways: ["Base-10 groups numbers by 1, 10, 100, and 1000.", "Knots can show place value without written numbers."],
    flashcards: [
      { front: "Base-10 Place Value", back: "Higher knots on a cord represent 100s and 10s, while the lowest knot represents 1s." },
      { front: "Quipucamayoc", back: "Trained Inca record-keeper who encoded census and tribute data in knotted cords." }
    ],
    era: "c. 1400 – 1532 CE",
    origin: "Cusco & Andean South America",
    minutes: 7,
    summary: "See how the Inca people counted and saved records using knotted strings instead of writing on paper.",
    sections: [
      {
        heading: "What Is a Quipu?",
        body: "A quipu is made of one main string with many colored strings hanging down. Trained helpers tied knots in different places to record numbers and facts."
      },
      {
        heading: "Counting in Tens",
        body: "Quipus used groups of ten—just like our math today! Knots near the top stood for hundreds, middle knots for tens, and bottom knots for ones."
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
    textbookExplanation: "Geometry textbooks teach that tessellations are shapes that repeat with no gaps. The Alhambra palace shows all 17 mathematical wallpaper symmetry groups using turns and mirror flips.",
    examTakeaways: ["Shapes in a tessellation fit with zero gaps.", "Symmetry uses turns, slides, and mirror flips."],
    flashcards: [
      { front: "Tessellation", back: "Covering a flat surface with repeating geometric tiles without gaps or overlaps." },
      { front: "17 Symmetry Groups", back: "All mathematically possible 2D repeating patterns—rotations, reflections, and glide reflections." }
    ],
    era: "13th – 14th Century CE",
    origin: "Granada, Spain",
    minutes: 8,
    summary: "Discover how builders in Spain used repeating math shapes, poetry, and water fountains in the Alhambra palace.",
    sections: [
      {
        heading: "Repeating Shapes Without Gaps",
        body: "The walls of the Alhambra are covered in colorful tiles that fit together like a puzzle with no empty spaces. These repeating shapes follow real math rules!"
      },
      {
        heading: "Poems & Cool Water",
        body: "Walls have short poems carved into the stone, while fountains and water channels cool the air and make peaceful sounds."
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
    textbookExplanation: "Science textbooks explain that good bacteria can help keep food fresh. Turning milk into thick labneh and salting olives stops bad germs from spoiling the food.",
    examTakeaways: ["Good bacteria help preserve yogurt and pickles.", "Drying and salting keep food fresh longer."],
    flashcards: [
      { front: "Fermentation", back: "Beneficial bacteria turn yogurt into tangy labneh and preserve vegetables naturally." },
      { front: "Za'atar Blend", back: "Wild thyme + toasted sesame seeds + tangy sumac berries." }
    ],
    era: "Ancient – Present",
    origin: "Lebanon, Syria, Jordan & Palestine",
    minutes: 6,
    summary: "Learn how families in the Middle East share small dishes, herbs, and fresh bread to welcome guests.",
    sections: [
      {
        heading: "Sharing at the Table",
        body: "Mezze means putting many small plates of food in the middle of the table—like hummus, fresh salad, and warm bread—so everyone shares and talks together."
      },
      {
        heading: "Za'atar and Olive Oil",
        body: "Za'atar is a tasty mix of wild thyme, toasted sesame seeds, and tangy sumac. People dip warm bread in olive oil and za'atar."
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
    textbookExplanation: "Social Studies textbooks show how people use art and buildings to tell their story. A Māori meeting house uses carved wood to show family roots and bring neighbors together.",
    examTakeaways: ["Buildings and carvings can record family history.", "Songs and dances keep language alive."],
    flashcards: [
      { front: "Whakapapa", back: "Genealogical framework connecting people, ancestors, and the natural environment." },
      { front: "Wharenui", back: "Carved Māori meeting house symbolically structured like an ancestor's body." }
    ],
    era: "Pre-European – Present",
    origin: "Aotearoa (New Zealand)",
    minutes: 7,
    summary: "Learn how Māori wood carving and group songs pass down family stories and respect for nature.",
    sections: [
      {
        heading: "A House Shaped Like an Ancestor",
        body: "A Māori meeting house (wharenui) stands for a family ancestor. The top beam is the spine, the roof beams are ribs, and the carvings tell family stories."
      },
      {
        heading: "Songs and Dances Together",
        body: "Kapa haka brings people together to sing, dance, and welcome guests with energy and pride."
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
    textbookExplanation: "Art and Language textbooks explain how colors and objects can stand for big ideas. In Día de los Muertos, marigolds and candles stand for love, light, and family memory.",
    examTakeaways: ["Cultures blend old and new traditions together.", "Colors and flowers can carry special meaning."],
    flashcards: [
      { front: "Ofrenda", back: "Multi-tiered remembrance altar featuring photos, candles, water, and favorite foods." },
      { front: "Cempasúchil", back: "Bright orange Mexican marigold whose scent and color symbolize guiding light." }
    ],
    era: "Pre-Hispanic Roots – Present",
    origin: "Mexico & Mesoamerica",
    minutes: 6,
    summary: "Learn how families in Mexico remember loved ones with bright orange flowers, candles, and favorite foods.",
    sections: [
      {
        heading: "Making a Memory Table",
        body: "Families set up a colorful table at home called an ofrenda. They put photos, candles, sweet bread, and favorite foods to remember loved ones with joy."
      },
      {
        heading: "Bright Orange Marigolds",
        body: "People spread bright orange marigold petals (cempasúchil) because their bright color and smell are believed to guide spirits home."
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

let toastTimer = null;
function showToast(message) {
  const el = document.getElementById("appToast");
  if (!el) return;
  el.textContent = message;
  el.classList.remove("hidden");
  if (toastTimer) clearTimeout(toastTimer);
  toastTimer = setTimeout(() => el.classList.add("hidden"), 2400);
}

function saveState() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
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
        if (activeTab === "search") {
          setTimeout(() => document.getElementById("searchInput").focus(), 50);
        }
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
    showToast(`Welcome, ${name}!`);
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
  pill.textContent = "✓ Offline";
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
  } else if (activeTab === "scan") {
    renderScanBookmarkPage(main);
  } else if (activeTab === "myth") {
    renderMythOrFact(main);
  } else if (activeTab === "textbook") {
    renderTextbookHelper(main);
  } else if (activeTab === "quiz") {
    renderQuiz(main);
  } else if (activeTab === "account") {
    renderProgress(main);
  }
}

function getScanIllustrationSvg() {
  return `
    <svg viewBox="0 0 110 115" width="100%" height="108" role="img" aria-label="Phone scanning a heritage bookmark">
      <path d="M8,18 Q35,10 52,22 L52,98 Q30,90 8,98 Z" fill="#fff" stroke="#111" stroke-width="1.5"/>
      <path d="M52,22 Q76,10 102,18 L102,98 Q78,90 52,98 Z" fill="#fff" stroke="#111" stroke-width="1.5"/>
      <rect x="34" y="14" width="42" height="84" rx="7" fill="#fff" stroke="#111" stroke-width="2"/>
      <rect x="39" y="24" width="32" height="60" rx="3" fill="#f2f2f2" stroke="#111" stroke-width="1"/>
      <rect x="48" y="30" width="14" height="44" rx="2" fill="#111"/>
      <polygon points="55,36 59,46 55,56 51,46" fill="#fff"/>
      <circle cx="55" cy="91" r="3" fill="#111"/>
      <line x1="22" y1="12" x2="28" y2="18" stroke="#111" stroke-width="1.5"/>
      <line x1="16" y1="22" x2="24" y2="24" stroke="#111" stroke-width="1.5"/>
    </svg>`;
}

function getSilkRoadBookmarkSvg() {
  return `
    <svg viewBox="0 0 96 112" width="100%" height="102" role="img" aria-label="Ancient Silk Road Bookmark">
      <path d="M62,10 Q76,10 72,26" fill="none" stroke="#111" stroke-width="1.5"/>
      <line x1="72" y1="26" x2="68" y2="42" stroke="#111" stroke-width="1.5"/>
      <line x1="72" y1="26" x2="75" y2="42" stroke="#111" stroke-width="1.5"/>
      <rect x="28" y="14" width="36" height="86" rx="4" fill="#fff" stroke="#111" stroke-width="1.8"/>
      <rect x="32" y="18" width="28" height="78" fill="#f2f2f2" stroke="#111" stroke-width="1"/>
      <polygon points="46,26 54,42 46,58 38,42" fill="#111"/>
      <circle cx="46" cy="42" r="4" fill="#fff"/>
      <polygon points="46,62 54,76 46,90 38,76" fill="#fff" stroke="#111" stroke-width="1.5"/>
      <circle cx="46" cy="76" r="3" fill="#111"/>
    </svg>`;
}

function renderHomePage(container) {
  const scanCard = document.createElement("section");
  scanCard.className = "ref-card";
  scanCard.innerHTML = `
    <div class="ref-card-header">
      <h2 class="ref-card-title">Scan Heritage Bookmark</h2>
    </div>
    <div class="scan-grid">
      <div class="scan-art-box">${getScanIllustrationSvg()}</div>
      <div>
        <p class="ref-body-text">Scan any physical bookmark to uncover its history and origin</p>
        <button class="btn btn-primary" id="homeScanBtn" style="width:100%;">📷 Scan Bookmark</button>
        <p class="ref-note-small">Works offline with saved cards</p>
      </div>
    </div>
  `;
  scanCard.querySelector("#homeScanBtn").addEventListener("click", () => {
    activeTab = "scan";
    render();
  });
  container.appendChild(scanCard);

  const featuredLesson = LESSONS.find((l) => l.id === "silk-road-bookmark") || LESSONS[0];
  const featCard = document.createElement("section");
  featCard.className = "ref-card";
  featCard.style.cursor = "pointer";
  featCard.innerHTML = `
    <div class="ref-card-header">
      <h2 class="ref-card-title">Featured Bookmark of the Day</h2>
      <span class="ref-pill">★ Pick of the Week</span>
    </div>
    <div class="featured-grid">
      <div class="featured-art-box">${getSilkRoadBookmarkSvg()}</div>
      <div>
        <h3 class="lesson-title">${featuredLesson.title}</h3>
        <p class="ref-body-text" style="margin-bottom:6px;">${featuredLesson.summary}</p>
        <div class="meta-inline">
          <span>✓ Saved Offline</span>
          <span>◷ ${featuredLesson.minutes} min read</span>
        </div>
      </div>
    </div>
  `;
  featCard.addEventListener("click", () => {
    activeLessonId = featuredLesson.id;
    render();
  });
  container.appendChild(featCard);

  const actCard = document.createElement("section");
  actCard.className = "ref-card";
  actCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:4px;">
      <h2 class="ref-card-title">Activities &amp; Quizzes</h2>
    </div>
    <p class="ref-body-text" style="margin-bottom:8px;">Test your knowledge and earn badges</p>
    <div class="activity-chips">
      <button class="activity-chip" id="act60sQuiz">⚡ 60s Quiz</button>
      <button class="activity-chip" id="actHistoryNotes">💬 History Notes</button>
      <button class="activity-chip" id="actMythFact">✓ Myth or Fact</button>
    </div>
    <div class="xp-banner-bar">✦ Earn <strong>+20 XP</strong> for completing today's challenge</div>
  `;
  actCard.querySelector("#act60sQuiz").addEventListener("click", () => {
    activeTab = "quiz";
    startQuiz(null);
  });
  actCard.querySelector("#actHistoryNotes").addEventListener("click", () => {
    activeTab = "textbook";
    render();
  });
  actCard.querySelector("#actMythFact").addEventListener("click", () => {
    activeTab = "myth";
    render();
  });
  container.appendChild(actCard);

  // 4. Visual Heritage Gallery Strip on Home
  const galleryCard = document.createElement("section");
  galleryCard.className = "ref-card";
  galleryCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:4px;">
      <h2 class="ref-card-title">Visual Heritage Gallery</h2>
      <span class="ref-pill">${LESSONS.length} Illustrated Topics</span>
    </div>
    <p class="ref-body-text" style="margin-bottom:6px;">Tap any picture to explore its story and textbook guide</p>
    <div class="home-showcase-grid" id="homeShowcaseGrid"></div>
  `;
  const grid = galleryCard.querySelector("#homeShowcaseGrid");
  LESSONS.slice(1, 7).forEach((lesson) => {
    const tile = document.createElement("button");
    tile.type = "button";
    tile.className = "showcase-tile";
    tile.innerHTML = `
      ${getTopicPictureSvg(lesson, 0)}
      <div class="showcase-tile-title">${lesson.title}</div>
    `;
    tile.addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    grid.appendChild(tile);
  });
  container.appendChild(galleryCard);
}

function renderScanBookmarkPage(container) {
  const card = document.createElement("div");
  card.className = "ref-card";
  card.innerHTML = `
    <div class="btn-row" style="margin-bottom:10px;">
      <button class="btn btn-secondary" id="scanBackBtn">← Home</button>
    </div>
    <h2 class="section-heading">Scan Heritage Bookmark</h2>
    <p class="ref-body-text">Take a photo of your physical bookmark or tap a saved heritage card below to uncover its history offline.</p>
    <input type="file" accept="image/*" capture="environment" id="cameraInput" class="search-input" style="margin-bottom:12px;" />
    <div id="scanPreview" class="ref-note-small"></div>
  `;
  card.querySelector("#scanBackBtn").addEventListener("click", () => {
    activeTab = "home";
    render();
  });
  card.querySelector("#cameraInput").addEventListener("change", (e) => {
    const file = e.target.files && e.target.files[0];
    if (file) {
      card.querySelector("#scanPreview").textContent = `Captured "${file.name}". Select matching bookmark card below to open its offline story:`;
    }
  });
  container.appendChild(card);

  LESSONS.forEach((lesson) => {
    const item = document.createElement("div");
    item.className = "lesson-card";
    item.innerHTML = `
      <h3 class="lesson-title">${lesson.title}</h3>
      <p class="lesson-meta">${lesson.origin} • ${lesson.textbookChapter}</p>
      <button class="btn btn-primary open-scan-btn">Uncover History &amp; Origin</button>
    `;
    item.querySelector(".open-scan-btn").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    container.appendChild(item);
  });
}

function renderMythOrFact(container) {
  const items = [
    { statement: "Inca quipus used knots in groups of 10 to count hundreds, tens, and ones.", isFact: true, note: "Fact! Quipus used a base-10 place value system." },
    { statement: "In Japanese Kintsugi, broken bowls are thrown away and replaced with plastic.", isFact: false, note: "Myth! Kintsugi repairs broken pottery with tree sap and gold." },
    { statement: "The Alhambra palace in Spain shows all 17 wallpaper symmetry groups.", isFact: true, note: "Fact! Its geometric tiles use rotations and mirror flips with zero gaps." }
  ];
  let idx = 0;

  const box = document.createElement("div");
  box.className = "quiz-card";
  const draw = () => {
    const cur = items[idx];
    box.innerHTML = `
      <div class="btn-row" style="margin-bottom:10px;">
        <button class="btn btn-secondary" id="mfBackBtn">← Home</button>
      </div>
      <h2 class="section-heading">Myth or Fact Challenge</h2>
      <p class="lesson-title" style="margin:10px 0 14px;">"${cur.statement}"</p>
      <div class="btn-row">
        <button class="btn btn-primary" id="mfFactBtn">✓ Fact</button>
        <button class="btn btn-secondary" id="mfMythBtn">✕ Myth</button>
      </div>
      <div id="mfFeedback" style="margin-top:12px;"></div>
    `;
    box.querySelector("#mfBackBtn").addEventListener("click", () => { activeTab = "home"; render(); });
    const answer = (choice) => {
      const ok = choice === cur.isFact;
      if (ok) {
        state.totalXp += 20;
        saveState();
      }
      box.querySelector("#mfFeedback").innerHTML = `
        <div class="feedback-banner feedback-ok">
          <strong>${ok ? "Correct! +20 XP" : "Good try!"}</strong> ${cur.note}
          <div style="margin-top:8px;"><button class="btn btn-primary" id="mfNextBtn">${idx < items.length - 1 ? "Next Card →" : "Back to Home"}</button></div>
        </div>
      `;
      box.querySelector("#mfNextBtn").addEventListener("click", () => {
        if (idx < items.length - 1) { idx++; draw(); }
        else { activeTab = "home"; render(); }
      });
    };
    box.querySelector("#mfFactBtn").addEventListener("click", () => answer(true));
    box.querySelector("#mfMythBtn").addEventListener("click", () => answer(false));
  };
  draw();
  container.appendChild(box);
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
  heading.textContent = bookmarksOnly ? "Saved Bookmarks" : "Search Any Topic to Learn";
  container.appendChild(heading);

  if (!bookmarksOnly) {
    const topicBar = document.createElement("div");
    topicBar.className = "chip-row";
    const topics = ["Silk Road", "Stepwells", "Kintsugi", "Symmetry", "Place Value", "Oral History", "Mezze", "Māori"];
    topicBar.innerHTML = topics
      .map((t) => `<button type="button" class="chip-btn search-topic-chip" data-topic="${t}">${t}</button>`)
      .join("") + `<button type="button" class="chip-btn" id="clearSearchChip">All Topics</button>`;
    topicBar.querySelectorAll(".search-topic-chip").forEach((btn) => {
      btn.addEventListener("click", () => {
        document.getElementById("searchInput").value = btn.dataset.topic;
        render();
      });
    });
    topicBar.querySelector("#clearSearchChip").addEventListener("click", () => {
      document.getElementById("searchInput").value = "";
      document.getElementById("regionSelect").value = "All Regions";
      document.getElementById("categorySelect").value = "All Categories";
      document.getElementById("subjectSelect").value = "All School Subjects";
      document.getElementById("myClassOnlyToggle").checked = false;
      render();
    });
    container.appendChild(topicBar);
  }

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
      l.schoolSubject.toLowerCase().includes(q) ||
      l.textbookChapter.toLowerCase().includes(q) ||
      l.textbookExplanation.toLowerCase().includes(q) ||
      l.summary.toLowerCase().includes(q) ||
      l.keyFacts.some((f) => f.toLowerCase().includes(q)) ||
      l.sections.some((s) => s.heading.toLowerCase().includes(q) || s.body.toLowerCase().includes(q))
    );
  }).sort((a, b) => Number(b.recommendedClass === state.learningClass) - Number(a.recommendedClass === state.learningClass));

  const countBar = document.createElement("p");
  countBar.className = "results-count";
  countBar.textContent = q
    ? `Showing ${filtered.length} topic${filtered.length === 1 ? "" : "s"} for "${document.getElementById("searchInput").value.trim()}"`
    : `Showing ${filtered.length} topic${filtered.length === 1 ? "" : "s"}`;
  container.appendChild(countBar);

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
  if (index === 2) {
    return `
      <svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="${lesson.schoolTopic}">
        <rect x="8" y="10" width="264" height="32" rx="6" fill="#000"/>
        <text x="140" y="30" text-anchor="middle" font-size="10" font-weight="700" fill="#fff">${lesson.schoolSubject}</text>
        <rect x="8" y="50" width="264" height="32" rx="6" fill="#f4f4f4" stroke="#000"/>
        <text x="140" y="70" text-anchor="middle" font-size="10" font-weight="700" fill="#000">${lesson.schoolTopic}</text>
      </svg>`;
  }
  return `
    <svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="Cultural Detail">
      <rect x="8" y="8" width="264" height="76" rx="8" fill="#fafafa" stroke="#000"/>
      <circle cx="52" cy="46" r="22" fill="#fff" stroke="#000" stroke-width="1.5"/>
      <polygon points="52,28 60,46 52,64 44,46" fill="#000"/>
      <text x="90" y="38" font-size="10" font-weight="700" fill="#000">${lesson.region} • ${lesson.era.slice(0, 18)}</text>
      <text x="90" y="56" font-size="9.5" fill="#444">${lesson.origin.slice(0, 30)}</text>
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
        <div class="picture-card">
          ${getTopicPictureSvg(lesson, 3)}
          <div class="picture-caption">Fig 4: Cultural Detail (${lesson.era})</div>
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
        (s, idx) => `
      <div class="reader-section">
        <h3>Part ${idx + 1}: ${s.heading}</h3>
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
      showToast(`Lesson completed! +${XP_PER_LESSON} XP`);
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
  if (idx >= 0) {
    state.bookmarked.splice(idx, 1);
    showToast("Removed from Bookmarks");
  } else {
    state.bookmarked.push(lessonId);
    showToast("Saved to Bookmarks");
  }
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
      showToast("Profile name updated!");
    }
  });
  profile.querySelector("#logoutBtn").addEventListener("click", () => {
    state.loggedIn = false;
    saveState();
    syncAuthGate();
    showToast("Signed out");
  });
  container.appendChild(profile);
}

init();
