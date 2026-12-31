const STORAGE_KEY = "markiva_learner_progress_v1";
const XP_PER_LESSON = 50;
const XP_PER_CORRECT = 25;

const CLASS_META = {
  PRIMARY: { label: "Primary (Classes 1–5)", note: "Indian festivals, folk art, and simple heritage stories." },
  MIDDLE: { label: "Middle School (Classes 6–8)", note: "Indian dances, handlooms, bamboo crafts, and spices." },
  HIGH: { label: "High School (Classes 9–12)", note: "Stepwells, ancient Indian math, and architectural heritage." },
  COLLEGE: { label: "College & Adult Learner", note: "Nalanda, Indian knowledge traditions, and cultural preservation." }
};

const REGIONS = ["All Regions of India", "North India", "South India", "East India", "West India", "Northeast India", "Pan-India"];
const CATEGORIES = [
  "All Categories",
  "Architecture & Monuments",
  "Performing Arts & Music",
  "Culinary Traditions",
  "Festivals & Rituals",
  "Scripts & Oral Traditions",
  "Crafts & Textiles"
];
const SCHOOL_SUBJECTS = [
  "All School Subjects",
  "History & Civics",
  "Geography & Environment",
  "Math & Geometry",
  "Science & Materials",
  "Art & Literature"
];

const LESSONS = [
  {
    id: "indus-stepwells",
    title: "Stepwells of Western India",
    subtitle: "Rani ki Vav and Smart Water Saving in Gujarat",
    region: "West India",
    category: "Architecture & Monuments",
    recommendedClass: "HIGH",
    schoolSubject: "Geography & Environment",
    schoolTopic: "Water Conservation & Groundwater Table",
    textbookChapter: "Geography Ch. 3: Water Resources & Rainwater Harvesting",
    textbookExplanation: "In your Geography textbook, the water table is the level underground where soil holds water. Stepwells like Rani ki Vav show this clearly: when water drops in summer, people walk down more steps to reach it, and thick stone keeps the well cool.",
    examTakeaways: ["Groundwater fills up during rainy monsoon months.", "Stepwells store water and keep the air cool."],
    flashcards: [
      { front: "Water Table", back: "The underground level where soil holds water—stepwells descend to reach it all year." },
      { front: "Vav / Baori", back: "Traditional Indian stepwell built to collect and cool rainwater." }
    ],
    era: "11th Century CE",
    origin: "Patan, Gujarat, India",
    minutes: 8,
    summary: "Learn how builders in old India made deep stone water wells that stayed cool and held water all year.",
    sections: [
      { heading: "Saving Rainwater in Dry Places", body: "In dry parts of Gujarat and Rajasthan, heavy rain falls only for a few months. People built deep stone wells with steps, called vav or baori, to save rainwater underground so everyone had water all year." },
      { heading: "Rani ki Vav: A Temple Going Down", body: "Queen Udayamati built Rani ki Vav in the 11th century. Instead of going up like a tall building, it goes seven floors down into the earth with beautiful stone carvings." },
      { heading: "A Cool Meeting Place", body: "Stepwells were not only for drinking water. Thick stone walls and deep shade kept the air cool, so travelers and local people rested there during hot summers." }
    ],
    keyFacts: ["Rani ki Vav became a UNESCO World Heritage Site in 2014.", "Built in the Maru-Gurjara style using sandstone.", "Has seven levels going about 27 meters underground."]
  },
  {
    id: "india-zero-decimal",
    title: "Zero & the Decimal System of Ancient India",
    subtitle: "How Aryabhata and Indian Scholars Changed World Math",
    region: "North India",
    category: "Scripts & Oral Traditions",
    recommendedClass: "HIGH",
    schoolSubject: "Math & Geometry",
    schoolTopic: "Zero, Place Value & Base-10 Numbers",
    textbookChapter: "Mathematics Ch. 1: Place Value & Indian Number System",
    textbookExplanation: "Your Math textbook uses zero (0) and groups of 10 every day. Ancient Indian scholars like Aryabhata and Brahmagupta gave the world the symbol for zero and place-value rules, making big calculations simple.",
    examTakeaways: ["Zero acts as a placeholder in base-10 place value.", "Brahmagupta wrote clear rules for adding and subtracting with zero."],
    flashcards: [
      { front: "Shunya", back: "Sanskrit word for 'zero' or 'empty' used in ancient Indian math." },
      { front: "Place Value", back: "Where a digit sits (ones, tens, hundreds) tells its value." }
    ],
    era: "5th – 7th Century CE",
    origin: "Kusumapura (Patna) & Bhinmal, India",
    minutes: 6,
    summary: "See how ancient Indian mathematicians invented zero and the base-10 place-value system used worldwide today.",
    sections: [
      { heading: "Why Zero Was a Big Idea", body: "Before zero, writing numbers like 105 or 1000 was confusing. Indian scholars used a dot or circle called shunya (meaning 'empty') to hold an empty place." },
      { heading: "Aryabhata and Brahmagupta", body: "Aryabhata used place-value math in astronomy, and Brahmagupta wrote the first clear rules for working with zero and negative numbers." }
    ],
    keyFacts: ["Shunya is the Sanskrit word for zero.", "The Bakhshali manuscript shows early Indian dot-zero symbols.", "Indian numerals traveled from India to the Arab world and Europe."]
  },
  {
    id: "madhubani-folk-art",
    title: "Madhubani Folk Painting of Bihar",
    subtitle: "Natural Dyes, Symmetry & Stories on Mud Walls",
    region: "East India",
    category: "Crafts & Textiles",
    recommendedClass: "PRIMARY",
    schoolSubject: "Art & Literature",
    schoolTopic: "Natural Dyes, Folk Art & Visual Symmetry",
    textbookChapter: "Language & Art Ch. 4: Indian Folk Art & Natural Colors",
    textbookExplanation: "Art textbooks teach how artists use lines, symmetry, and natural colors. In Mithila (Bihar), women painted Madhubani art on walls using rice paste, turmeric, indigo, and flower petals.",
    examTakeaways: ["Madhubani uses natural plant and mineral colors.", "Every empty space is filled with leaves, fish, or geometric lines."],
    flashcards: [
      { front: "Madhubani", back: "Traditional folk painting from Bihar using natural plant colors." },
      { front: "Natural Dyes", back: "Colors made from turmeric, indigo, leaves, and rice paste." }
    ],
    era: "Ancient – Present",
    origin: "Mithila, Bihar, India",
    minutes: 6,
    summary: "Explore colorful Madhubani paintings made with natural plant colors, bamboo twigs, and traditional Indian stories.",
    sections: [
      { heading: "Art Made from Nature", body: "Instead of chemical paint, artists used turmeric for yellow, indigo for blue, rice paste for white, and lamp soot for black." },
      { heading: "Stories of Nature and Festivals", body: "Paintings show peacocks, lotus flowers, the sun, and village life—bringing joy and good luck to homes during weddings and festivals." }
    ],
    keyFacts: ["Also called Mithila painting after the Mithila region of Bihar.", "Artists traditionally use bamboo sticks wrapped in cotton as brushes.", "Often features double-line borders and repeating patterns."]
  },
  {
    id: "bharatanatyam-dance",
    title: "Bharatanatyam: Classical Dance of India",
    subtitle: "Hand Gestures (Mudras), Rhythm & Storytelling",
    region: "South India",
    category: "Performing Arts & Music",
    recommendedClass: "MIDDLE",
    schoolSubject: "Art & Literature",
    schoolTopic: "Expression, Rhythm & Indian Performing Arts",
    textbookChapter: "Social Studies Ch. 6: Classical Dances & Cultural Heritage of India",
    textbookExplanation: "Social Studies textbooks explain India's eight classical dances. Bharatanatyam from Tamil Nadu uses hand signs (mudras), footwork (tala), and facial expressions (abhinaya) to tell stories without speaking.",
    examTakeaways: ["Bharatanatyam comes from Tamil Nadu in South India.", "Mudras are hand gestures that express ideas and stories."],
    flashcards: [
      { front: "Mudra", back: "Meaningful hand gesture used in Indian classical dance." },
      { front: "Tala", back: "Musical rhythm cycle followed by dancers and drummers." }
    ],
    era: "Ancient (Natyashastra) – Present",
    origin: "Tamil Nadu, South India",
    minutes: 7,
    summary: "Discover how Bharatanatyam dancers use hand signs, music, and graceful steps to tell Indian stories.",
    sections: [
      { heading: "Speaking with Hands and Eyes", body: "Dancers use mudras—special shapes with their fingers—to show a lotus, a deer, rain, or joy. Every movement has a clear meaning." },
      { heading: "Music and Rhythm Together", body: "Dancers wear ankle bells (ghungroo) that match the beat of Carnatic music and drums." }
    ],
    keyFacts: ["Described in the ancient text Natyashastra.", "Combines Bhava (expression), Raga (melody), and Tala (rhythm).", "One of India's oldest living classical dance forms."]
  },
  {
    id: "nalanda-university",
    title: "Nalanda: Ancient Center of Learning",
    subtitle: "Libraries, Debate & Scholars from Across Asia",
    region: "East India",
    category: "Scripts & Oral Traditions",
    recommendedClass: "COLLEGE",
    schoolSubject: "History & Civics",
    schoolTopic: "Ancient Indian Universities & Knowledge Exchange",
    textbookChapter: "History Ch. 5: Ancient Indian Education & Nalanda Mahavihara",
    textbookExplanation: "History textbooks describe Nalanda in Bihar as one of the world's first residential universities. Students from India, China, Korea, and Tibet lived there to study astronomy, medicine, logic, and literature.",
    examTakeaways: ["Nalanda flourished from the 5th to 12th century CE in Bihar.", "Scholars like Xuanzang wrote detailed accounts of Nalanda's libraries."],
    flashcards: [
      { front: "Nalanda", back: "Ancient residential university in Bihar attracting scholars across Asia." },
      { front: "Ratnasagara", back: "One of Nalanda's famous multi-story library buildings." }
    ],
    era: "5th – 12th Century CE",
    origin: "Nalanda, Bihar, India",
    minutes: 7,
    summary: "Learn about Nalanda, India's famous ancient university where thousands of students lived and studied together.",
    sections: [
      { heading: "A Campus Ahead of Its Time", body: "Nalanda had brick monasteries, lecture halls, and three huge library buildings—Ratnasagara, Ratnadadhi, and Ratnaranjaka." },
      { heading: "Open Debate and Discovery", body: "Students learned by asking questions and debating ideas respectfully with teachers from many lands." }
    ],
    keyFacts: ["Inscribed as a UNESCO World Heritage Site in 2016.", "Housed up to 10,000 students and 2,000 teachers at its peak.", "Taught medicine, grammar, logic, math, and astronomy."]
  },
  {
    id: "ayurveda-spices",
    title: "Ayurveda & Medicinal Spices of India",
    subtitle: "Turmeric, Tulsi & Traditional Science of Health",
    region: "South India",
    category: "Culinary Traditions",
    recommendedClass: "PRIMARY",
    schoolSubject: "Science & Materials",
    schoolTopic: "Medicinal Plants, Spices & Everyday Health",
    textbookChapter: "Science Ch. 2: Medicinal Plants & Food Nutrition in India",
    textbookExplanation: "Science textbooks explain how plants help keep our bodies healthy. Traditional Indian kitchens and Ayurveda use turmeric (haldi), tulsi, ginger, and black pepper for their natural healing properties.",
    examTakeaways: ["Turmeric contains curcumin, known for soothing inflammation.", "India's Malabar Coast in Kerala was famous worldwide for black pepper and cardamom."],
    flashcards: [
      { front: "Ayurveda", back: "Ancient Indian system of health and natural balance." },
      { front: "Tulsi", back: "Holy basil plant widely used in Indian homes for immunity." }
    ],
    era: "Ancient – Present",
    origin: "Kerala & Pan-India",
    minutes: 6,
    summary: "See how Indian families use kitchen spices like turmeric, tulsi, and ginger as everyday natural science.",
    sections: [
      { heading: "Kitchen as a Medicine Box", body: "In Indian homes, warm turmeric milk helps soothe a cough, and tulsi tea helps when you have a cold. These habits come from centuries of observation." },
      { heading: "The Spice Coast of Kerala", body: "Kerala's warm, rainy climate grows black pepper, cardamom, and cinnamon—spices that once brought ships from all over the world to India." }
    ],
    keyFacts: ["Ayurveda means 'knowledge of life' in Sanskrit.", "Charaka Samhita and Sushruta Samhita are classic Indian medical texts.", "India is one of the world's largest producers of spices."]
  },
  {
    id: "kalamkari-textiles",
    title: "Kalamkari & Indian Handloom Heritage",
    subtitle: "Hand-Drawn Cotton Fabrics & Natural Plant Dyes",
    region: "South India",
    category: "Crafts & Textiles",
    recommendedClass: "MIDDLE",
    schoolSubject: "Science & Materials",
    schoolTopic: "Natural Dyes, Mordants & Cotton Fibers",
    textbookChapter: "Science Ch. 4: Natural Fibers & Dye Chemistry",
    textbookExplanation: "Science textbooks teach about natural cotton fibers and how dyes stick to cloth. Kalamkari artists in Andhra Pradesh use bamboo pens and natural alum (mordant) so plant colors stay bright even after washing.",
    examTakeaways: ["Kalamkari means 'pen work' (kalam = pen, kari = craft).", "Alum acts as a mordant to bond natural dye to cotton."],
    flashcards: [
      { front: "Kalamkari", back: "Traditional Indian textile art made with a bamboo pen and natural dyes." },
      { front: "Mordant", back: "A natural helper like alum that fixes dye onto cotton fabric." }
    ],
    era: "16th Century – Present",
    origin: "Srikalahasti & Machilipatnam, Andhra Pradesh",
    minutes: 6,
    summary: "Discover how Indian weavers and painters turn cotton cloth into colorful art using bamboo pens and plant dyes.",
    sections: [
      { heading: "Drawing with a Bamboo Pen", body: "Artists dip a pointed bamboo stick in fermented jaggery and iron water to draw crisp black outlines on cotton cloth." },
      { heading: "Colors That Last", body: "Washing the cloth in running river water and boiling it with madder root and myrobalan locks the colors into the cotton." }
    ],
    keyFacts: ["Two famous styles: Srikalahasti (hand-drawn) and Machilipatnam (block-printed).", "Uses cotton cloth treated with milk and myrobalan.", "Part of India's rich handloom textile tradition."]
  },
  {
    id: "diwali-pongal-festivals",
    title: "Diwali & Pongal: Festivals of Light and Harvest",
    subtitle: "Seasonal Rhythms, Lamps & Gratitude Across India",
    region: "Pan-India",
    category: "Festivals & Rituals",
    recommendedClass: "PRIMARY",
    schoolSubject: "History & Civics",
    schoolTopic: "Indian Seasons, Harvests & Community Festivals",
    textbookChapter: "Social Studies Ch. 3: Festivals of India & Harvest Traditions",
    textbookExplanation: "Social Studies textbooks explain that Indian festivals follow seasons and farming cycles. Diwali celebrates light over darkness with clay lamps (diyas), while Pongal, Makar Sankranti, and Baisakhi thank nature for the harvest.",
    examTakeaways: ["Harvest festivals include Pongal (Tamil Nadu), Bihu (Assam), and Lohri (Punjab).", "Clay diyas and rangoli use natural materials from local soil and rice."],
    flashcards: [
      { front: "Diya", back: "Small handmade clay lamp lit during Indian festivals." },
      { front: "Pongal", back: "South Indian harvest festival thanking the sun and farmers." }
    ],
    era: "Ancient – Present",
    origin: "Across All States of India",
    minutes: 5,
    summary: "Celebrate how Indian festivals bring families together with clay lamps, rangoli art, and harvest feasts.",
    sections: [
      { heading: "Clay Lamps and Rangoli", body: "During Diwali, families light earthen diyas and draw colorful rangoli patterns at the doorway to welcome guests and spread joy." },
      { heading: "Thanking Nature for the Harvest", body: "In January, Pongal in Tamil Nadu, Makar Sankranti across India, and Magh Bihu in Assam celebrate fresh rice, sugarcane, and sunny days." }
    ],
    keyFacts: ["Rangoli patterns often use rice flour, which also feeds small birds and ants.", "Harvest festivals happen across every region of India.", "Festivals pass down stories, songs, and recipes to younger generations."]
  },
  {
    id: "northeast-bamboo-craft",
    title: "Bamboo Craft & Living Bridges of Northeast India",
    subtitle: "Eco-Friendly Engineering in Assam, Nagaland & Meghalaya",
    region: "Northeast India",
    category: "Architecture & Monuments",
    recommendedClass: "MIDDLE",
    schoolSubject: "Geography & Environment",
    schoolTopic: "Sustainable Materials & Living Root Bridges",
    textbookChapter: "Geography Ch. 6: Natural Vegetation & Sustainable Living in Northeast India",
    textbookExplanation: "Geography textbooks highlight heavy rainfall and lush forests in Northeast India. Communities weave strong bamboo baskets and guide rubber-tree roots across rivers to grow living bridges that last for centuries.",
    examTakeaways: ["Living root bridges in Meghalaya grow stronger over decades.", "Bamboo grows fast and replaces plastic and steel in daily crafts."],
    flashcards: [
      { front: "Living Root Bridge", back: "Eco-friendly bridge grown from rubber-tree roots in Meghalaya." },
      { front: "Bamboo Craft", back: "Lightweight, renewable Indian craft used for homes, baskets, and music." }
    ],
    era: "Traditional – Present",
    origin: "Meghalaya, Assam & Nagaland, India",
    minutes: 6,
    summary: "Explore how people in Northeast India build living tree-root bridges and weave everyday tools from bamboo.",
    sections: [
      { heading: "Bridges That Grow Alive", body: "In rainy Meghalaya, wooden bridges rot quickly. Khasi and Jaintia communities gently guide aerial roots of rubber fig trees across streams until they form strong, living bridges." },
      { heading: "Bamboo for Everything", body: "Across Assam and Nagaland, artisans weave bamboo into water bottles, houses, baskets, and musical flutes—a zero-waste tradition." }
    ],
    keyFacts: ["Bamboo is actually a giant, fast-growing grass.", "Meghalaya's living root bridges can hold dozens of people safely.", "Showcases deep harmony between Indian communities and forest ecology."]
  },
  {
    id: "warli-tribal-art",
    title: "Warli Traditional Art of Maharashtra",
    subtitle: "Circles, Triangles & Village Life in White Rice Paste",
    region: "West India",
    category: "Crafts & Textiles",
    recommendedClass: "PRIMARY",
    schoolSubject: "Art & Literature",
    schoolTopic: "Geometric Shapes in Traditional Indian Art",
    textbookChapter: "Mathematics & Art Ch. 2: Basic Shapes in Indian Folk Art",
    textbookExplanation: "Your textbook teaches circles, triangles, and squares. Warli artists in Maharashtra use only these three simple shapes—with white rice paste on brown mud walls—to draw dancing people, trees, and farming.",
    examTakeaways: ["Warli art uses circles, triangles, and squares.", "White paint is made from rice paste mixed with water and gum."],
    flashcards: [
      { front: "Warli Art", back: "Traditional Maharashtra art using circles, triangles, and rice paste." },
      { front: "Tarpa Dance", back: "Circle dance often shown in Warli paintings." }
    ],
    era: "Ancient – Present",
    origin: "Palghar & Thane, Maharashtra, India",
    minutes: 5,
    summary: "See how Warli tribal artists in Maharashtra draw lively village scenes using only circles, triangles, and squares.",
    sections: [
      { heading: "Three Simple Shapes", body: "In Warli art, two triangles joined at the tip make a person, a circle shows the sun or moon, and a square frames the painting." },
      { heading: "Painted with Rice Paste", body: "Artists paint with white rice paste using a chewed bamboo stick as a brush on red-brown mud walls." }
    ],
    keyFacts: ["Comes from the Warli community of Maharashtra.", "Famous for the Tarpa circle dance motif.", "Uses only white rice paste on earthen walls."]
  }
];

const QUIZ_QUESTIONS = [
  { id: "q-stepwells-1", lessonId: "indus-stepwells", prompt: "Why were stepwells like Rani ki Vav built with steps going down?", options: ["To reach underground water all year and stay cool", "To hide treasure from ships", "To grow rice underwater", "To watch stars at night"], correctIndex: 0, explanation: "Steps allowed people to reach groundwater even when the water level dropped in summer." },
  { id: "q-stepwells-2", lessonId: "indus-stepwells", prompt: "In which Indian state is Rani ki Vav located?", options: ["Kerala", "Gujarat", "Assam", "Odisha"], correctIndex: 1, explanation: "Rani ki Vav is in Patan, Gujarat, and is a UNESCO World Heritage Site." },
  { id: "q-zero-1", lessonId: "india-zero-decimal", prompt: "What does the Sanskrit word 'shunya' mean in Indian mathematics?", options: ["Ten", "Zero or empty", "Triangle", "Infinity"], correctIndex: 1, explanation: "Shunya means zero or empty, used as a placeholder in India's base-10 system." },
  { id: "q-zero-2", lessonId: "india-zero-decimal", prompt: "Which ancient Indian mathematician wrote rules for adding and subtracting with zero?", options: ["Brahmagupta", "Euclid", "Pythagoras", "Newton"], correctIndex: 0, explanation: "Brahmagupta wrote clear rules for zero and negative numbers in the 7th century CE." },
  { id: "q-madhubani-1", lessonId: "madhubani-folk-art", prompt: "Which Indian state is the home of Madhubani (Mithila) folk painting?", options: ["Punjab", "Bihar", "Goa", "Kerala"], correctIndex: 1, explanation: "Madhubani painting comes from the Mithila region of Bihar." },
  { id: "q-madhubani-2", lessonId: "madhubani-folk-art", prompt: "What do traditional Madhubani artists use to make yellow color?", options: ["Turmeric", "Plastic paint", "Chalk", "Sand"], correctIndex: 0, explanation: "Artists use natural plant ingredients like turmeric for yellow and indigo for blue." },
  { id: "q-dance-1", lessonId: "bharatanatyam-dance", prompt: "Which South Indian state is the birthplace of Bharatanatyam?", options: ["Tamil Nadu", "Assam", "Rajasthan", "Haryana"], correctIndex: 0, explanation: "Bharatanatyam is a classical dance form from Tamil Nadu." },
  { id: "q-dance-2", lessonId: "bharatanatyam-dance", prompt: "What are 'mudras' in Bharatanatyam?", options: ["Hand gestures that tell a story", "Drums", "Stage curtains", "Shoes"], correctIndex: 0, explanation: "Mudras are expressive hand shapes used to communicate ideas and emotions." },
  { id: "q-nalanda-1", lessonId: "nalanda-university", prompt: "Where was the ancient residential university of Nalanda located?", options: ["Bihar", "Gujarat", "Kerala", "Goa"], correctIndex: 0, explanation: "Nalanda Mahavihara was located in Bihar and attracted scholars from across Asia." },
  { id: "q-nalanda-2", lessonId: "nalanda-university", prompt: "What was 'Ratnasagara' at Nalanda?", options: ["A famous multi-story library", "A river", "A mountain", "A festival"], correctIndex: 0, explanation: "Ratnasagara ('Ocean of Jewels') was one of Nalanda's three grand library buildings." },
  { id: "q-ayurveda-1", lessonId: "ayurveda-spices", prompt: "What does the Sanskrit word 'Ayurveda' mean?", options: ["Knowledge of life", "Stone carving", "Star map", "Water well"], correctIndex: 0, explanation: "Ayurveda translates to 'knowledge of life' and focuses on natural health." },
  { id: "q-ayurveda-2", lessonId: "ayurveda-spices", prompt: "Which Indian state is famously known as the Spice Coast?", options: ["Kerala", "Punjab", "Bihar", "Sikkim"], correctIndex: 0, explanation: "Kerala's Malabar Coast has been famous for black pepper and cardamom for centuries." },
  { id: "q-kalamkari-1", lessonId: "kalamkari-textiles", prompt: "What does the word 'Kalamkari' mean?", options: ["Pen work", "Clay pot", "Gold coin", "Stone bridge"], correctIndex: 0, explanation: "Kalam means pen and kari means craft—artists draw on cotton using a bamboo pen." },
  { id: "q-kalamkari-2", lessonId: "kalamkari-textiles", prompt: "Why do Kalamkari artists use alum on cotton cloth?", options: ["To help natural plant dyes stick to the fabric", "To make cloth heavier", "To bleach cloth white", "To burn the edges"], correctIndex: 0, explanation: "Alum acts as a mordant that bonds natural dye molecules to cotton fibers." },
  { id: "q-festivals-1", lessonId: "diwali-pongal-festivals", prompt: "Which South Indian festival celebrates the winter rice harvest?", options: ["Pongal", "Holi", "Raksha Bandhan", "Eid"], correctIndex: 0, explanation: "Pongal is celebrated in Tamil Nadu to thank the sun, nature, and farmers for the harvest." },
  { id: "q-festivals-2", lessonId: "diwali-pongal-festivals", prompt: "What are traditional rangoli patterns often made with so birds and ants can eat too?", options: ["Rice flour", "Glass", "Iron powder", "Plastic"], correctIndex: 0, explanation: "Many families draw rangoli using rice flour as a kind gesture toward small creatures." },
  { id: "q-ne-1", lessonId: "northeast-bamboo-craft", prompt: "In which Indian state do communities grow living root bridges across rivers?", options: ["Meghalaya", "Rajasthan", "Punjab", "Gujarat"], correctIndex: 0, explanation: "Khasi and Jaintia communities in Meghalaya guide rubber-tree roots into living bridges." },
  { id: "q-ne-2", lessonId: "northeast-bamboo-craft", prompt: "Botanically, what kind of plant is bamboo?", options: ["A fast-growing giant grass", "A cactus", "A mushroom", "A seaweed"], correctIndex: 0, explanation: "Bamboo is a fast-growing grass widely used for eco-friendly crafts in Northeast India." },
  { id: "q-warli-1", lessonId: "warli-tribal-art", prompt: "Which three basic shapes are used in Warli traditional art of Maharashtra?", options: ["Circle, triangle, and square", "Cube, cone, and sphere", "Hexagon, star, and oval", "Cylinder and prism"], correctIndex: 0, explanation: "Warli artists use circles, triangles, and squares to draw people, nature, and village life." },
  { id: "q-warli-2", lessonId: "warli-tribal-art", prompt: "What natural material is used to make white paint in traditional Warli art?", options: ["Rice paste", "Chalk dust", "White plastic", "Milk powder"], correctIndex: 0, explanation: "Artists grind rice into a white paste mixed with water and natural gum." }
];

let state = loadState();
let activeTab = "home";
let activeLessonId = null;
let quizState = null;
let toastTimer = null;

function showToast(message) {
  const el = document.getElementById("appToast");
  if (!el) return;
  el.textContent = message;
  el.classList.remove("hidden");
  if (toastTimer) clearTimeout(toastTimer);
  toastTimer = setTimeout(() => el.classList.add("hidden"), 2400);
}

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
  const bmNav = document.querySelector('#navBookmarks span:nth-child(2)');
  if (bmNav) {
    bmNav.textContent = state.bookmarked.length > 0 ? `Bookmarks (${state.bookmarked.length})` : "Bookmarks";
  }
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
    renderBookmarksPage(main);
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

function getFeaturedIndianBookmarkSvg() {
  return `
    <svg viewBox="0 0 96 112" width="100%" height="102" role="img" aria-label="Rani ki Vav Indian Heritage Bookmark">
      <path d="M62,10 Q76,10 72,26" fill="none" stroke="#111" stroke-width="1.5"/>
      <line x1="72" y1="26" x2="68" y2="42" stroke="#111" stroke-width="1.5"/>
      <line x1="72" y1="26" x2="75" y2="42" stroke="#111" stroke-width="1.5"/>
      <rect x="28" y="14" width="36" height="86" rx="4" fill="#fff" stroke="#111" stroke-width="1.8"/>
      <rect x="32" y="18" width="28" height="78" fill="#f2f2f2" stroke="#111" stroke-width="1"/>
      <rect x="36" y="26" width="20" height="8" fill="#111"/>
      <rect x="34" y="38" width="24" height="8" fill="#fff" stroke="#111"/>
      <rect x="36" y="50" width="20" height="8" fill="#111"/>
      <circle cx="46" cy="76" r="9" fill="#fff" stroke="#111" stroke-width="1.5"/>
      <circle cx="46" cy="76" r="3" fill="#111"/>
    </svg>`;
}

function renderHomePage(container) {
  const introCard = document.createElement("section");
  introCard.className = "ref-card";
  introCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:6px;">
      <h2 class="ref-card-title">What Is Culture &amp; Heritage?</h2>
      <span class="ref-pill">Easy English</span>
    </div>
    <p class="ref-body-text" style="margin-bottom:6px;"><strong>Culture</strong> is how we live—our festivals, food, music, dances, and art.</p>
    <p class="ref-body-text" style="margin-bottom:0;"><strong>Heritage</strong> is the special buildings, stories, and skills passed down from our elders to us.</p>
  `;
  container.appendChild(introCard);

  const scanCard = document.createElement("section");
  scanCard.className = "ref-card";
  scanCard.innerHTML = `
    <div class="ref-card-header">
      <h2 class="ref-card-title">Scan Heritage Bookmark</h2>
    </div>
    <div class="scan-grid">
      <div class="scan-art-box">${getScanIllustrationSvg()}</div>
      <div>
        <p class="ref-body-text">Scan any physical bookmark to uncover its Indian history and origin</p>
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

  const featuredLesson = LESSONS[0];
  const featSaved = state.bookmarked.includes(featuredLesson.id);
  const featCard = document.createElement("section");
  featCard.className = "ref-card";
  featCard.innerHTML = `
    <div class="ref-card-header">
      <h2 class="ref-card-title">Featured Bookmark of the Day</h2>
      <button type="button" class="ref-pill" id="featStarBtn">${featSaved ? "★ Starred" : "☆ Star"}</button>
    </div>
    <div class="featured-grid" id="featOpenArea" style="cursor:pointer;">
      <div class="featured-art-box">${getFeaturedIndianBookmarkSvg()}</div>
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
  featCard.querySelector("#featStarBtn").addEventListener("click", (e) => {
    e.stopPropagation();
    toggleBookmark(featuredLesson.id);
    render();
  });
  featCard.querySelector("#featOpenArea").addEventListener("click", () => {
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
    <p class="ref-body-text" style="margin-bottom:8px;">Test your knowledge of Indian culture and earn badges</p>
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

  const galleryCard = document.createElement("section");
  galleryCard.className = "ref-card";
  galleryCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:4px;">
      <h2 class="ref-card-title">Visual Indian Heritage Gallery</h2>
      <span class="ref-pill">${LESSONS.length} Topics</span>
    </div>
    <p class="ref-body-text" style="margin-bottom:6px;">Tap any picture to explore its story and textbook guide</p>
    <div class="home-showcase-grid" id="homeShowcaseGrid"></div>
  `;
  const grid = galleryCard.querySelector("#homeShowcaseGrid");
  LESSONS.slice(1, 7).forEach((lesson) => {
    const isStarred = state.bookmarked.includes(lesson.id);
    const tile = document.createElement("div");
    tile.className = "showcase-tile";
    tile.innerHTML = `
      <div class="tile-open" style="cursor:pointer;">
        ${getTopicPictureSvg(lesson, 0)}
        <div class="showcase-tile-title">${lesson.title}</div>
      </div>
      <button type="button" class="chip-btn tile-star-btn" style="margin-top:6px; width:100%;">${isStarred ? "★ Starred" : "☆ Star"}</button>
    `;
    tile.querySelector(".tile-open").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    tile.querySelector(".tile-star-btn").addEventListener("click", () => {
      toggleBookmark(lesson.id);
      render();
    });
    grid.appendChild(tile);
  });
  container.appendChild(galleryCard);

  const artCard = document.createElement("section");
  artCard.className = "ref-card";
  artCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:4px;">
      <h2 class="ref-card-title">Indian Traditional Art Studio</h2>
      <span class="ref-pill">Folk &amp; Textile Art</span>
    </div>
    <p class="ref-body-text" style="margin-bottom:8px;">Explore Madhubani (Bihar), Warli (Maharashtra), and Kalamkari (Andhra Pradesh)</p>
    <div class="activity-chips">
      <button class="activity-chip" id="artMadhubani">Madhubani Art</button>
      <button class="activity-chip" id="artWarli">Warli Art</button>
      <button class="activity-chip" id="artKalamkari">Kalamkari</button>
    </div>
  `;
  artCard.querySelector("#artMadhubani").addEventListener("click", () => { activeLessonId = "madhubani-folk-art"; render(); });
  artCard.querySelector("#artWarli").addEventListener("click", () => { activeLessonId = "warli-tribal-art"; render(); });
  artCard.querySelector("#artKalamkari").addEventListener("click", () => { activeLessonId = "kalamkari-textiles"; render(); });
  container.appendChild(artCard);
}

function renderScanBookmarkPage(container) {
  const card = document.createElement("div");
  card.className = "ref-card";
  card.innerHTML = `
    <div class="btn-row" style="margin-bottom:10px;">
      <button class="btn btn-secondary" id="scanBackBtn">← Home</button>
    </div>
    <h2 class="section-heading">Scan Heritage Bookmark</h2>
    <p class="ref-body-text">Take a photo of your physical bookmark or tap a saved Indian heritage card below to uncover its history offline.</p>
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
    const isStarred = state.bookmarked.includes(lesson.id);
    const item = document.createElement("div");
    item.className = "lesson-card";
    item.innerHTML = `
      <h3 class="lesson-title">${lesson.title}</h3>
      <p class="lesson-meta">${lesson.origin} • ${lesson.textbookChapter}</p>
      <div class="btn-row">
        <button class="btn btn-primary open-scan-btn">Uncover History &amp; Origin</button>
        <button class="btn btn-secondary scan-star-btn">${isStarred ? "★ Starred" : "☆ Star"}</button>
      </div>
    `;
    item.querySelector(".open-scan-btn").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    item.querySelector(".scan-star-btn").addEventListener("click", () => {
      toggleBookmark(lesson.id);
      render();
    });
    container.appendChild(item);
  });
}

function renderMythOrFact(container) {
  const items = [
    { statement: "Ancient Indian scholars invented the symbol for zero (shunya) and base-10 place value.", isFact: true, note: "Fact! Aryabhata and Brahmagupta shaped modern decimal math." },
    { statement: "Traditional Madhubani artists use plastic chemical paints.", isFact: false, note: "Myth! Madhubani uses natural colors from turmeric, indigo, and rice paste." },
    { statement: "Meghalaya in Northeast India has living bridges grown from tree roots.", isFact: true, note: "Fact! Khasi and Jaintia communities guide rubber-tree roots across rivers." }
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
  heading.textContent = "Indian Textbook Topic Helper";
  container.appendChild(heading);

  const searchCard = document.createElement("div");
  searchCard.className = "lesson-card";
  searchCard.innerHTML = `
    <p style="font-size:0.86rem; font-weight:700; color:#111; margin-bottom:8px;">
      Search any textbook chapter or topic to understand it with Indian culture &amp; heritage:
    </p>
    <input type="search" id="tbInput" class="search-input" placeholder="e.g. water table, zero, Nalanda, turmeric, mudras, bamboo..." value="${textbookQuery}" />
    <div class="chip-row">
      ${["Water Table", "Zero", "Nalanda", "Madhubani", "Ayurveda", "Pongal"]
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
      empty.textContent = "No textbook topics matched. Try 'zero', 'Nalanda', 'water table', or 'Madhubani'.";
      resultsEl.appendChild(empty);
      return;
    }

    matches.forEach((lesson) => {
      const card = document.createElement("article");
      card.className = "lesson-card";
      card.innerHTML = `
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

function renderBookmarksPage(container) {
  const starredLessons = LESSONS.filter((l) => state.bookmarked.includes(l.id));

  const headerCard = document.createElement("div");
  headerCard.className = "ref-card";
  headerCard.innerHTML = `
    <div class="ref-card-header" style="margin-bottom:4px;">
      <h2 class="ref-card-title">★ Starred Bookmarks</h2>
      <span class="ref-pill">${starredLessons.length} Saved</span>
    </div>
    <p class="ref-body-text" style="margin-bottom:0;">
      Every lesson or card you star is stored here for quick offline reading.
    </p>
  `;
  container.appendChild(headerCard);

  if (starredLessons.length === 0) {
    const empty = document.createElement("div");
    empty.className = "lesson-card";
    empty.innerHTML = `
      <h3 class="lesson-title">No Starred Bookmarks Yet</h3>
      <p class="lesson-summary">Tap <strong>☆ Star</strong> on any lesson on Home or Search to store it on this page.</p>
      <button class="btn btn-primary" id="bmExploreBtn">Browse Topics to Star</button>
    `;
    empty.querySelector("#bmExploreBtn").addEventListener("click", () => {
      activeTab = "search";
      render();
    });
    container.appendChild(empty);
    return;
  }

  starredLessons.forEach((lesson) => {
    const card = document.createElement("article");
    card.className = "lesson-card";
    card.innerHTML = `
      <div class="card-thumb">${getTopicPictureSvg(lesson, 0)}</div>
      <div class="badge-row">
        <span class="badge badge-region">${lesson.region}</span>
        <span class="badge badge-subject">${lesson.schoolSubject}</span>
        <span class="badge badge-time">${lesson.minutes} min read</span>
      </div>
      <h3 class="lesson-title">${lesson.title}</h3>
      <p class="lesson-meta">${lesson.origin} • ${lesson.textbookChapter}</p>
      <p class="lesson-summary">${lesson.summary}</p>
      <div class="btn-row">
        <button class="btn btn-primary bm-open-btn">Open Lesson</button>
        <button class="btn btn-secondary bm-unstar-btn">★ Starred (Remove)</button>
      </div>
    `;
    card.querySelector(".bm-open-btn").addEventListener("click", () => {
      activeLessonId = lesson.id;
      render();
    });
    card.querySelector(".bm-unstar-btn").addEventListener("click", () => {
      toggleBookmark(lesson.id);
      render();
    });
    container.appendChild(card);
  });
}

function renderLessonList(container, bookmarksOnly) {
  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = bookmarksOnly ? "Saved Bookmarks" : "Search Any Indian Heritage Topic";
  container.appendChild(heading);

  if (!bookmarksOnly) {
    const topicBar = document.createElement("div");
    topicBar.className = "chip-row";
    const topics = ["Stepwells", "Zero", "Madhubani", "Bharatanatyam", "Nalanda", "Ayurveda", "Kalamkari", "Diwali", "Bamboo"];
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
      document.getElementById("regionSelect").value = "All Regions of India";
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
    if (region !== "All Regions of India" && l.region !== region) return false;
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
        <button class="btn btn-secondary save-btn">${saved ? "★ Starred" : "☆ Star"}</button>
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
      "india-zero-decimal": `
        <circle cx="65" cy="46" r="24" fill="#fff" stroke="#000" stroke-width="3"/><text x="65" y="52" text-anchor="middle" font-size="18" font-weight="700" fill="#000">0</text>
        <text x="185" y="42" text-anchor="middle" font-size="11" font-weight="700" fill="#000">Shunya (Zero)</text>
        <text x="185" y="58" text-anchor="middle" font-size="10" fill="#444">1 • 10 • 100 • 1000</text>`,
      "madhubani-folk-art": `
        <rect x="24" y="14" width="90" height="64" fill="#fff" stroke="#000" stroke-width="2"/><rect x="30" y="20" width="78" height="52" fill="#f4f4f4" stroke="#000"/>
        <circle cx="69" cy="46" r="16" fill="#000"/><circle cx="69" cy="46" r="7" fill="#fff"/>
        <text x="200" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Mithila Folk Art</text>`,
      "bharatanatyam-dance": `
        <circle cx="70" cy="24" r="10" fill="#000"/><polygon points="70,34 50,74 90,74" fill="#fff" stroke="#000" stroke-width="2"/>
        <line x1="50" y1="44" x2="34" y2="30" stroke="#000" stroke-width="2"/><line x1="90" y1="44" x2="108" y2="32" stroke="#000" stroke-width="2"/>
        <text x="195" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Mudras &amp; Rhythm</text>`,
      "nalanda-university": `
        <rect x="26" y="34" width="100" height="44" fill="#fff" stroke="#000" stroke-width="2"/><polygon points="22,34 76,12 130,34" fill="#000"/>
        <rect x="44" y="48" width="16" height="30" fill="#000"/><rect x="70" y="48" width="16" height="30" fill="#000"/><rect x="96" y="48" width="16" height="30" fill="#000"/>
        <text x="205" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Nalanda Library</text>`,
      "ayurveda-spices": `
        <circle cx="64" cy="48" r="24" fill="#f4f4f4" stroke="#000" stroke-width="2"/><path d="M52,58 Q64,28 78,42 Q66,64 52,58 Z" fill="#000"/>
        <text x="188" y="44" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Turmeric &amp; Tulsi</text>
        <text x="188" y="60" text-anchor="middle" font-size="9.5" fill="#444">Kerala Spice Coast</text>`,
      "kalamkari-textiles": `
        <rect x="28" y="18" width="94" height="56" fill="#fff" stroke="#000" stroke-width="2"/><line x1="36" y1="32" x2="112" y2="32" stroke="#000" stroke-width="1.5"/>
        <circle cx="74" cy="52" r="12" fill="#000"/><circle cx="74" cy="52" r="5" fill="#fff"/>
        <text x="200" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Hand-Drawn Cotton</text>`,
      "diwali-pongal-festivals": `
        <path d="M40,56 Q75,82 110,56 Z" fill="#000"/><polygon points="75,20 84,48 66,48" fill="#fff" stroke="#000" stroke-width="1.5"/>
        <text x="195" y="48" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Clay Diya &amp; Harvest</text>`,
      "northeast-bamboo-craft": `
        <path d="M24,62 Q76,28 132,62" fill="none" stroke="#000" stroke-width="4"/><line x1="24" y1="68" x2="132" y2="68" stroke="#000" stroke-width="2"/>
        <text x="205" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Living Root Bridge</text>`,
      "warli-tribal-art": `
        <rect x="24" y="14" width="90" height="64" fill="#1a1a1a" stroke="#000"/>
        <circle cx="48" cy="30" r="8" fill="#fff"/>
        <polygon points="78,34 68,50 88,50" fill="#fff"/><polygon points="78,66 68,50 88,50" fill="#fff"/>
        <text x="200" y="50" text-anchor="middle" font-size="10" font-weight="700" fill="#000">Warli Shapes</text>`
    };
    return `<svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="${lesson.title} illustration">${artByLesson[lesson.id] || ""}</svg>`;
  }
  if (index === 1) {
    const processSteps = {
      "indus-stepwells": ["1. Rain Falls", "2. Fills Steps", "3. Cool Water"],
      "india-zero-decimal": ["1. Empty Spot", "2. Add 0", "3. 10, 100, 1000"],
      "madhubani-folk-art": ["1. Turmeric", "2. Bamboo Twig", "3. Wall Art"],
      "bharatanatyam-dance": ["1. Hand Mudra", "2. Beat (Tala)", "3. Tell Story"],
      "nalanda-university": ["1. Read Books", "2. Ask & Debate", "3. Share Ideas"],
      "ayurveda-spices": ["1. Pick Spice", "2. Warm Cup", "3. Stay Well"],
      "kalamkari-textiles": ["1. Bamboo Pen", "2. Alum Fixer", "3. Plant Dye"],
      "diwali-pongal-festivals": ["1. Clay Diya", "2. Add Oil", "3. Light Up"],
      "northeast-bamboo-craft": ["1. Guide Roots", "2. Weave Strong", "3. Cross River"],
      "warli-tribal-art": ["1. Rice Paste", "2. Draw ○ △ □", "3. Village Art"]
    };
    const steps = processSteps[lesson.id] || ["1. Observe", "2. Apply", "3. Master"];
    return `
      <svg viewBox="0 0 280 92" width="100%" height="88" role="img" aria-label="Easy visual process for ${lesson.title}">
        <rect x="6" y="18" width="78" height="54" rx="8" fill="#f4f4f4" stroke="#000" stroke-width="1.3"/>
        <circle cx="45" cy="34" r="6" fill="#fff" stroke="#000"/>
        <text x="45" y="56" text-anchor="middle" font-size="9.5" font-weight="700" fill="#000">${steps[0]}</text>
        <line x1="84" y1="45" x2="100" y2="45" stroke="#000" stroke-width="2"/>
        <polygon points="96,41 102,45 96,49" fill="#000"/>
        <rect x="100" y="18" width="78" height="54" rx="8" fill="#e6e6e6" stroke="#000" stroke-width="1.3"/>
        <rect x="133" y="28" width="12" height="12" fill="#fff" stroke="#000"/>
        <text x="139" y="56" text-anchor="middle" font-size="9.5" font-weight="700" fill="#000">${steps[1]}</text>
        <line x1="178" y1="45" x2="194" y2="45" stroke="#000" stroke-width="2"/>
        <polygon points="190,41 196,45 190,49" fill="#000"/>
        <rect x="194" y="18" width="80" height="54" rx="8" fill="#000" stroke="#000" stroke-width="1.3"/>
        <polygon points="234,27 240,39 228,39" fill="#fff"/>
        <text x="234" y="56" text-anchor="middle" font-size="9.5" font-weight="700" fill="#fff">${steps[2]}</text>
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
      <button class="btn btn-secondary" id="bookmarkBtn">${saved ? "★ Starred" : "☆ Star"}</button>
      <button class="btn btn-primary" id="completeBtn" ${done ? "disabled" : ""}>
        ${done ? "Completed (+50 XP)" : "Mark Complete (+50 XP)"}
      </button>
      <button class="btn btn-secondary" id="lessonQuizBtn">Take Quiz</button>
    </div>
    <h2 class="section-heading" style="margin-bottom: 4px;">${lesson.title}</h2>
    <p class="reader-subtitle">${lesson.subtitle}</p>
    <p class="lesson-meta">${lesson.schoolSubject} • ${lesson.region} • ${lesson.origin} (${lesson.era})</p>
    <div class="facts-box" style="margin-top:10px;">
      <h4>In Simple Words</h4>
      <p style="font-size:0.92rem;">${lesson.summary}</p>
    </div>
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
    showToast("Reading lesson aloud...");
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
    showToast("☆ Removed from Bookmarks");
  } else {
    state.bookmarked.push(lessonId);
    showToast("★ Starred & saved to Bookmarks");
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
  heading.textContent = quizState.lessonId ? "Lesson Knowledge Check" : "Indian Heritage Quiz Arena";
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
        <button class="btn btn-secondary" id="allQuizBtn">Full ${QUIZ_QUESTIONS.length}-Question Quiz</button>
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

function processLearnerProgress() {
  const xp = state.totalXp;
  let nextRank = "Max Rank Reached";
  let xpLeft = 0;
  if (xp < 150) { nextRank = "Heritage Explorer"; xpLeft = 150 - xp; }
  else if (xp < 350) { nextRank = "Cultural Archivist"; xpLeft = 350 - xp; }
  else if (xp < 600) { nextRank = "Master Heritage Curator"; xpLeft = 600 - xp; }

  const nextLesson = LESSONS.find((l) => !state.completed.includes(l.id) && l.recommendedClass === state.learningClass)
    || LESSONS.find((l) => !state.completed.includes(l.id))
    || null;

  const subjectMap = {};
  LESSONS.forEach((l) => {
    if (!subjectMap[l.schoolSubject]) subjectMap[l.schoolSubject] = { done: 0, total: 0 };
    subjectMap[l.schoolSubject].total += 1;
    if (state.completed.includes(l.id)) subjectMap[l.schoolSubject].done += 1;
  });

  return { nextRank, xpLeft, nextLesson, subjectMap };
}

function renderProgress(container) {
  const pct = Math.round((state.completed.length * 100) / LESSONS.length);
  const proc = processLearnerProgress();
  const heading = document.createElement("h2");
  heading.className = "section-heading";
  heading.textContent = "User Account & Learner Progressor";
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
    <p style="font-size:0.9rem; font-weight:700;">Learner Progressor: ${pct}% Complete</p>
    <div class="progress-track"><div class="progress-fill" style="width:${pct}%"></div></div>
    <p class="ref-note-small">Next Rank: <strong>${proc.nextRank}</strong> (${proc.xpLeft} XP left)${proc.nextLesson ? ` • Next Lesson: <strong>${proc.nextLesson.title}</strong>` : ""}</p>
    <div class="facts-box" style="margin-top:12px;">
      <h4>Subject Mastery Breakdown</h4>
      <ul>${Object.entries(proc.subjectMap).map(([sub, c]) => `<li><strong>${sub}:</strong> ${c.done}/${c.total} completed</li>`).join("")}</ul>
    </div>
    <div class="facts-box" style="margin-top:14px;">
      <h4>100% Offline &amp; Student-Friendly</h4>
      <p style="font-size:0.86rem;">All ${LESSONS.length} Indian heritage lessons, textbook explanations, visual diagrams, flashcards, and quizzes are stored inside this app—no internet required.</p>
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
