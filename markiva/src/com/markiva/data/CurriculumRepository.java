package com.markiva.data;

import com.markiva.model.HeritageCategory;
import com.markiva.model.HeritageRegion;
import com.markiva.model.LearningClass;
import com.markiva.model.Lesson;
import com.markiva.model.Lesson.Flashcard;
import com.markiva.model.Lesson.LessonSection;
import com.markiva.model.QuizQuestion;
import com.markiva.model.SchoolSubject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Curated offline-first curriculum of global culture and heritage lessons and quizzes.
 */
public final class CurriculumRepository {

    private final List<Lesson> lessons;
    private final List<QuizQuestion> quizQuestions;

    public CurriculumRepository() {
        this.lessons = Collections.unmodifiableList(buildLessons());
        this.quizQuestions = Collections.unmodifiableList(buildQuizQuestions());
    }

    public List<Lesson> getLessons() {
        return lessons;
    }

    public List<QuizQuestion> getQuizQuestions() {
        return quizQuestions;
    }

    private List<Lesson> buildLessons() {
        List<Lesson> list = new ArrayList<>();

        list.add(new Lesson(
                "indus-stepwells",
                "Stepwells of Western India",
                "Rani ki Vav and the Sacred Geometry of Water",
                HeritageRegion.ASIA,
                HeritageCategory.ARCHITECTURE,
                LearningClass.HIGH,
                SchoolSubject.GEOGRAPHY,
                "Water Conservation & Groundwater Table",
                "Geography Ch. 3: Water Resources & Rainwater Harvesting",
                "In your Geography textbook, the water table is the underground level where soil and rock hold water. Stepwells like Rani ki Vav make this concept visible: as groundwater drops in dry months, people walk down deeper stone steps to reach it—while thick stone walls keep the air cool.",
                List.of(
                        "Groundwater recharge depends on monsoon infiltration through porous rock.",
                        "Traditional stepwells combine water storage with passive architectural cooling."
                ),
                "11th Century CE",
                "Patan, Gujarat, India",
                8,
                "Explore how medieval Indian architects turned subterranean water reservoirs into inverted temples of stone, shade, and sculpture.",
                List.of(
                        new LessonSection(
                                "Engineering for Monsoon Scarcity",
                                "In arid regions of Gujarat and Rajasthan, monsoon rains arrive in brief, intense bursts. Stepwells—known locally as vav or baori—were engineered to capture and preserve groundwater year-round. Descending flights of stone steps allowed communities to reach the water table regardless of seasonal fluctuations."),
                        new LessonSection(
                                "Rani ki Vav: An Inverted Temple",
                                "Commissioned in the 11th century by Queen Udayamati in Patan, Rani ki Vav descends seven levels of sculpted pavilions. Rather than rising skyward like a traditional temple, its corridors plunge downward, honoring the sanctity of water with over 500 principal sculptures and 1,000 minor carvings."),
                        new LessonSection(
                                "Civic Gathering Spaces",
                                "Beyond hydration, stepwells functioned as cool subterranean sanctuaries for travelers, traders, and local women. Passive cooling from thick stone walls and deep shade made them natural community hubs during scorching summers.")
                ),
                List.of(
                        "Rani ki Vav was inscribed as a UNESCO World Heritage Site in 2014.",
                        "Built in the Maru-Gurjara architectural style using sandstone.",
                        "Features seven terraced levels reaching roughly 27 meters below ground."
                ),
                List.of(
                        new Flashcard("Water Table", "The underground level where soil and rock are saturated with water—stepwells descend to reach it year-round."),
                        new Flashcard("Passive Cooling", "Using thick stone walls and deep shade below ground to lower air temperature without electricity."),
                        new Flashcard("Maru-Gurjara Style", "11th-century western Indian stone architecture combining symmetry, pillars, and sculptural friezes.")
                )
        ));

        list.add(new Lesson(
                "japanese-kintsugi",
                "Kintsugi: The Art of Golden Joinery",
                "Mending Broken Ceramics with Lacquer and Gold",
                HeritageRegion.ASIA,
                HeritageCategory.CRAFTS_TEXTILES,
                LearningClass.MIDDLE,
                SchoolSubject.SCIENCE_MATERIALS,
                "Natural Polymers & Material Curing",
                "Science Ch. 4: Natural Polymers, Resins & Material Properties",
                "Your Science textbook explains how monomers link into strong polymers. Kintsugi demonstrates natural polymerization: urushi tree sap reacts with moisture in warm air to cross-link into a tough, waterproof, food-safe resin.",
                List.of(
                        "Polymerization turns liquid sap into a durable solid network.",
                        "Natural adhesives can be both heat-resistant and food-safe once cured."
                ),
                "15th Century – Present",
                "Kyoto & Honshu, Japan",
                6,
                "Discover the Japanese craft of repairing broken pottery with urushi lacquer dusted in gold, celebrating imperfection and resilience.",
                List.of(
                        new LessonSection(
                                "Origins in Tea Ceremony Culture",
                                "Kintsugi ('golden joinery') emerged alongside chanoyu, the Japanese tea ceremony, during the Muromachi period. When prized tea bowls cracked, artisans did not hide the damage; instead, they elevated the repair into a visible aesthetic statement."),
                        new LessonSection(
                                "The Craft of Urushi Lacquer",
                                "Traditional kintsugi relies on urushi—sap harvested from the Toxicodendron vernicifluum tree—which cures in warm, humid conditions into a durable, food-safe bond. Once cured, the seam is dusted with powdered gold, silver, or platinum."),
                        new LessonSection(
                                "Philosophy of Wabi-Sabi",
                                "Kintsugi embodies wabi-sabi, finding beauty in transience and imperfection, and mottainai, a sense of regret over waste. A mended vessel carries its history openly rather than pretending it was never broken.")
                ),
                List.of(
                        "Uses natural urushi tree sap rather than synthetic glue in traditional practice.",
                        "Closely linked to the aesthetics of wabi-sabi and chanoyu.",
                        "Three classic styles include crack (hibi), piece-method (makienaoshi), and joint-call (yobitsugi)."
                ),
                List.of(
                        new Flashcard("Urushi Polymer", "Natural tree sap that hardens via moisture-activated polymerization into a waterproof, food-safe resin."),
                        new Flashcard("Wabi-Sabi", "Aesthetic principle appreciating natural aging, asymmetry, and repair."),
                        new Flashcard("Mottainai", "Cultural value of respecting resources and avoiding unnecessary waste.")
                )
        ));

        list.add(new Lesson(
                "west-african-griots",
                "Griots: Living Libraries of West Africa",
                "Oral History, Genealogy, and the Kora",
                HeritageRegion.AFRICA,
                HeritageCategory.LITERATURE_SCRIPTS,
                LearningClass.COLLEGE,
                SchoolSubject.HISTORY_CIVICS,
                "Oral Historiography & Medieval Mali Empire",
                "History Ch. 5: Kingdoms, Empires & Oral Historical Sources",
                "History textbooks classify sources as archaeological, written, or oral. West African griots show why oral sources matter: trained historians memorized royal lineages, laws (Kouroukan Fouga), and treaties across centuries.",
                List.of(
                        "Primary sources include oral epics alongside written chronicles.",
                        "The Mali Empire flourished in West Africa from the 13th century."
                ),
                "13th Century – Present",
                "Mali, Senegal, Guinea & The Gambia",
                7,
                "Learn how Mandé griots (jali) preserve centuries of history, diplomacy, and epic poetry through voice and the 21-string kora.",
                List.of(
                        new LessonSection(
                                "Guardians of Memory",
                                "Across the former Mali Empire and neighboring regions, griots—known as jali in Mandinka—serve as historians, genealogists, mediators, and praise singers. They memorize lineages, treaties, and epics such as the Epic of Sundiata, founder of the Mali Empire."),
                        new LessonSection(
                                "The Voice of the Kora",
                                "Many griots accompany their recitations on the kora, a 21-string bridge-harp crafted from a large calabash gourd covered with cowhide and a hardwood neck. Its rippling polyrhythms weave together melody and percussion."),
                        new LessonSection(
                                "Oral Tradition in the Modern World",
                                "Far from vanishing, griot traditions have shaped contemporary West African music and global world music, proving that oral archives can adapt across generations without losing historical depth.")
                ),
                List.of(
                        "The Mandé Charter (Kouroukan Fouga) is preserved through griot oral transmission.",
                        "A traditional kora has 21 strings—11 played by the left hand and 10 by the right.",
                        "Griots historically acted as royal advisors and conflict mediators."
                ),
                List.of(
                        new Flashcard("Jali / Griot", "West African oral historian, genealogist, poet, and diplomatic mediator."),
                        new Flashcard("Kora Acoustics", "21-string calabash harp-lute whose gourd acts as a natural sound resonator."),
                        new Flashcard("Kouroukan Fouga", "The 13th-century Mandé Charter outlining social laws and civic rights.")
                )
        ));

        list.add(new Lesson(
                "andes-quipu",
                "Quipu: Knotted Records of the Andes",
                "Tactile Information Systems of the Inca Empire",
                HeritageRegion.AMERICAS,
                HeritageCategory.LITERATURE_SCRIPTS,
                LearningClass.COLLEGE,
                SchoolSubject.MATH_GEOMETRY,
                "Base-10 Positional Number Systems",
                "Mathematics Ch. 1: Place Value & Positional Number Systems",
                "In Mathematics, place value means a digit's position determines whether it counts ones, tens, or hundreds. Inca quipus show place value physically: knots higher up the cord count 100s and 10s, while knots at the bottom count 1s.",
                List.of(
                        "Base-10 systems group quantities in powers of 10 (1, 10, 100, 1000).",
                        "Positional notation works even without written numerals."
                ),
                "c. 1400 – 1532 CE (and earlier Wari precedents)",
                "Cusco & Andean South America",
                7,
                "Uncover how the Inca administered a vast mountain empire without alphabetic writing using knotted cotton and camelid-fiber cords.",
                List.of(
                        new LessonSection(
                                "Anatomy of a Quipu",
                                "A quipu consists of a horizontal primary cord from which dozens—or even thousands—of dyed pendant cords hang. Specialists called quipucamayocs encoded data through cord color, spin direction, spacing, and knot type."),
                        new LessonSection(
                                "Base-10 Accounting",
                                "Numerical quipus used a decimal positional system: figure-eight knots marked single units, long knots indicated values 2 through 9, and simple overhand knots represented tens, hundreds, and thousands."),
                        new LessonSection(
                                "Beyond Numbers",
                                "Colonial chronicles suggest some quipus also encoded narrative histories, calendars, and tribute obligations. Scholars continue to analyze surviving quipus to decode non-numerical patterns.")
                ),
                List.of(
                        "Quipucamayocs ('keepers of the knots') managed imperial censuses and storehouses.",
                        "Made from spun cotton or alpaca and llama wool.",
                        "Used a base-10 positional system with distinct knot types."
                ),
                List.of(
                        new Flashcard("Base-10 Place Value", "Higher knots on a cord represent 100s and 10s, while the lowest knot represents 1s—just like decimal digits."),
                        new Flashcard("Quipucamayoc", "Trained Inca record-keeper who encoded census and tribute data in knotted cords."),
                        new Flashcard("Figure-Eight Knot", "Used specifically to represent the digit 1 in the units position.")
                )
        ));

        list.add(new Lesson(
                "alhambra-geometry",
                "Tessellations of the Alhambra",
                "Mathematics, Light, and Poetry in Nasrid Granada",
                HeritageRegion.EUROPE,
                HeritageCategory.ARCHITECTURE,
                LearningClass.HIGH,
                SchoolSubject.MATH_GEOMETRY,
                "Geometric Tessellations & Plane Symmetry",
                "Mathematics Ch. 10: Symmetry, Rotations & Tessellations",
                "Geometry textbooks define tessellations as repeating shapes that cover a plane with zero gaps or overlaps. The Alhambra's tilework illustrates all 17 mathematical wallpaper symmetry groups using rotations and reflections.",
                List.of(
                        "Tessellations require angles meeting at a vertex to sum to 360 degrees.",
                        "Symmetry transformations include translation, rotation, and reflection."
                ),
                "13th – 14th Century CE",
                "Granada, Spain",
                8,
                "Examine how Nasrid artisans united geometric symmetry, Arabic calligraphy, and water courtyards inside the Alhambra palace complex.",
                List.of(
                        new LessonSection(
                                "Infinite Symmetry in Tilework",
                                "The Alhambra's glazed ceramic zellij mosaics and carved stucco panels showcase intricate geometric tessellations. Mathematicians note that the palace displays all 17 mathematical wallpaper symmetry groups."),
                        new LessonSection(
                                "Calligraphy as Architecture",
                                "Walls and arches are inscribed with Quranic verses and poems by court poets such as Ibn Zamrak. Script transforms stone into a speaking surface that frames light and shadow."),
                        new LessonSection(
                                "Water, Shade, and Acoustics",
                                "In the Court of the Lions and the Generalife gardens, narrow channels and fountains cool the air naturally while creating tranquil acoustic backdrops.")
                ),
                List.of(
                        "Built primarily under the Nasrid dynasty in the Emirate of Granada.",
                        "Famed for muqarnas (honeycomb) vaulting and carved stucco.",
                        "Inspired M. C. Escher's 20th-century studies of regular plane division."
                ),
                List.of(
                        new Flashcard("Tessellation", "Covering a flat surface with repeating geometric tiles without gaps or overlaps."),
                        new Flashcard("17 Symmetry Groups", "All mathematically possible 2D repeating patterns—rotations, reflections, and glide reflections."),
                        new Flashcard("Muqarnas", "Three-dimensional honeycomb vaulting used in Islamic architecture.")
                )
        ));

        list.add(new Lesson(
                "levant-mezze",
                "Hospitality & Spice in Levantine Cuisine",
                "Bread, Olive Oil, and Shared Tables Across the Eastern Mediterranean",
                HeritageRegion.MIDDLE_EAST,
                HeritageCategory.CULINARY_TRADITIONS,
                LearningClass.PRIMARY,
                SchoolSubject.SCIENCE_MATERIALS,
                "Food Preservation & Mediterranean Plants",
                "Science Ch. 2: Microorganisms, Fermentation & Food Preservation",
                "Science textbooks explain how helpful bacteria preserve food by producing lactic acid. Turning milk into labneh and curing olives prevents spoilage by creating an environment where harmful microbes cannot grow.",
                List.of(
                        "Beneficial fermentation extends shelf life and enhances nutrition.",
                        "Drying and salting remove moisture needed by spoilage bacteria."
                ),
                "Ancient – Present",
                "Lebanon, Syria, Jordan & Palestine",
                6,
                "Taste the cultural history of the Levant through communal mezze, wild herbs like za'atar, and centuries-old preservation techniques.",
                List.of(
                        new LessonSection(
                                "The Philosophy of Mezze",
                                "Mezze is not merely an appetizer course—it is a social ritual of unhurried conversation. Small plates of hummus, baba ganoush, tabbouleh, and pickled turnips invite everyone at the table to share equally."),
                        new LessonSection(
                                "Za'atar and Olive Oil",
                                "Wild thyme blended with toasted sesame seeds and tangy sumac forms za'atar, a staple paired with warm flatbread and cold-pressed olive oil from ancient terraced groves."),
                        new LessonSection(
                                "Preservation as Heritage",
                                "Techniques like fermenting yogurt into labneh, sun-drying tomatoes, and curing olives reflect agrarian rhythms designed to honor seasonal abundance.")
                ),
                List.of(
                        "Sumac provides bright citrus-like acidity without lemon juice.",
                        "Ancient olive trees in the Levant can live for over a thousand years.",
                        "Hospitality (karam) is a central cultural value expressed through shared food."
                ),
                List.of(
                        new Flashcard("Fermentation", "Beneficial bacteria turn yogurt into tangy labneh and preserve vegetables naturally."),
                        new Flashcard("Za'atar Blend", "Wild thyme + toasted sesame seeds + tangy sumac berries."),
                        new Flashcard("Mediterranean Climate", "Hot, dry summers and mild, wet winters ideal for olive groves and herbs.")
                )
        ));

        list.add(new Lesson(
                "maori-whakairo",
                "Māori Whakairo & Kapa Haka",
                "Carved Whakapapa and Living Performance in Aotearoa",
                HeritageRegion.OCEANIA,
                HeritageCategory.PERFORMING_ARTS,
                LearningClass.MIDDLE,
                SchoolSubject.ART_LITERATURE,
                "Symbolism, Carving & Oral Storytelling",
                "Social Studies Ch. 6: Cultural Identity, Symbolism & Community",
                "Social Studies textbooks explore how communities express identity through symbols and art. A Māori wharenui uses architectural symbolism—ridgepole as spine, rafters as ribs—to teach genealogy and shared ancestry.",
                List.of(
                        "Cultural architecture can encode family history and community values.",
                        "Performing arts preserve language and collective memory."
                ),
                "Pre-European – Present",
                "Aotearoa (New Zealand)",
                7,
                "Explore how Māori wood carving (whakairo) and performing arts (kapa haka) pass down genealogy, tribal identity, and reverence for the land.",
                List.of(
                        new LessonSection(
                                "Wharenui as Ancestral Body",
                                "A traditional Māori meeting house (wharenui) represents an ancestor's body: the ridgepole is the spine, the rafters are ribs, and the front gable forms the embracing arms. Carved panels record whakapapa (genealogy)."),
                        new LessonSection(
                                "Kapa Haka in Community Life",
                                "Kapa haka brings together choral singing (waiata), poi, and haka—ceremonial posture dances used to welcome guests, celebrate achievements, or honor those who have passed."),
                        new LessonSection(
                                "Living Revitalization",
                                "Through national festivals like Te Matatini and language-immersion schools, Māori arts continue to thrive as vibrant expressions of identity.")
                ),
                List.of(
                        "Whakapapa traces interconnected lineage between people, ancestors, and the natural world.",
                        "Kapa haka combines vocal harmony, rhythmic movement, and storytelling.",
                        "Te Matatini is the premier national kapa haka festival in Aotearoa."
                ),
                List.of(
                        new Flashcard("Whakapapa", "Genealogical framework connecting people, ancestors, and the natural environment."),
                        new Flashcard("Wharenui", "Carved Māori meeting house symbolically structured like an ancestor's body."),
                        new Flashcard("Kapa Haka", "Traditional Māori performing arts uniting song (waiata), poi, and posture dance.")
                )
        ));

        list.add(new Lesson(
                "dia-de-muertos",
                "Día de los Muertos: Memory in Color",
                "Ofrendas, Marigolds, and Mesoamerican Remembrance",
                HeritageRegion.AMERICAS,
                HeritageCategory.FESTIVALS_RITUALS,
                LearningClass.PRIMARY,
                SchoolSubject.ART_LITERATURE,
                "Cultural Symbolism & Folk Art",
                "Language & Art Ch. 4: Cultural Festivals & Visual Symbolism",
                "Art and Language textbooks highlight how festivals use color and objects as symbols. On Día de los Muertos, marigolds, candles, and ofrendas represent light, memory, and cultural syncretism.",
                List.of(
                        "Syncretism blends Indigenous traditions with later cultural influences.",
                        "Visual symbols communicate shared meaning across generations."
                ),
                "Pre-Hispanic Roots – Present",
                "Mexico & Mesoamerica",
                6,
                "Understand how Indigenous Mesoamerican traditions and Catholic All Saints' observances blended into a joyful celebration of remembrance.",
                List.of(
                        new LessonSection(
                                "Building the Ofrenda",
                                "Families construct multi-tiered home altars (ofrendas) adorned with photographs, candles, pan de muerto, and the favorite foods of departed loved ones. The altar welcomes spirits home for a brief reunion."),
                        new LessonSection(
                                "Cempasúchil and Symbolism",
                                "Bright orange Mexican marigolds (cempasúchil) are arranged in petals and paths—their vibrant color and fragrance are believed to guide spirits back to their families."),
                        new LessonSection(
                                "Humor and Acceptance",
                                "Calaveras (playful skeletal figurines and satirical poems) reflect a cultural outlook that faces mortality with affection, artistry, and community solidarity.")
                ),
                List.of(
                        "Recognized by UNESCO as Intangible Cultural Heritage of Humanity in 2008.",
                        "Ofrendas traditionally include elements of earth, wind, fire, and water.",
                        "Cempasúchil comes from the Nahuatl word cempohualxochitl ('twenty flowers')."
                ),
                List.of(
                        new Flashcard("Ofrenda", "Multi-tiered remembrance altar featuring photos, candles, water, and favorite foods."),
                        new Flashcard("Cempasúchil", "Bright orange Mexican marigold whose scent and color symbolize guiding light."),
                        new Flashcard("Syncretism", "Blending of Indigenous Mesoamerican beliefs and later European traditions.")
                )
        ));

        return list;
    }

    private List<QuizQuestion> buildQuizQuestions() {
        List<QuizQuestion> list = new ArrayList<>();

        list.add(new QuizQuestion(
                "q-stepwells-1",
                "indus-stepwells",
                "Why were stepwells like Rani ki Vav built with descending terraced levels?",
                List.of(
                        "To follow seasonal changes in the groundwater table while providing shade",
                        "To serve as defensive underground fortresses against cavalry",
                        "To store grain above the monsoon flood line",
                        "To function as astronomical observatories"
                ),
                0,
                "Descending flights of steps allowed communities to reach water year-round as the water table rose and fell, while thick stone walls kept the interior cool."
        ));
        list.add(new QuizQuestion(
                "q-stepwells-2",
                "indus-stepwells",
                "In which Indian state is the 11th-century Rani ki Vav stepwell located?",
                List.of("Kerala", "Gujarat", "Assam", "Odisha"),
                1,
                "Rani ki Vav is located in Patan, Gujarat, and was inscribed as a UNESCO World Heritage Site in 2014."
        ));

        list.add(new QuizQuestion(
                "q-kintsugi-1",
                "japanese-kintsugi",
                "What natural material forms the traditional adhesive in Japanese kintsugi?",
                List.of(
                        "Pine resin mixed with beeswax",
                        "Urushi sap from the Japanese lacquer tree",
                        "Rice starch paste",
                        "Lime mortar"
                ),
                1,
                "Traditional kintsugi uses urushi tree sap, which cures in humid conditions into a durable, food-safe lacquer before being dusted with gold."
        ));
        list.add(new QuizQuestion(
                "q-kintsugi-2",
                "japanese-kintsugi",
                "Which Japanese aesthetic philosophy is most closely associated with kintsugi?",
                List.of("Wabi-sabi", "Ikebana", "Origami", "Kabuki"),
                0,
                "Wabi-sabi embraces imperfection, transience, and visible history—turning mended cracks into a celebrated feature."
        ));

        list.add(new QuizQuestion(
                "q-griots-1",
                "west-african-griots",
                "What is the traditional 21-string bridge-harp played by many West African griots?",
                List.of("Sitar", "Kora", "Oud", "Balalaika"),
                1,
                "The kora is a 21-string harp-lute made from a large calabash gourd and hardwood neck, central to Mandé griot performance."
        ));
        list.add(new QuizQuestion(
                "q-griots-2",
                "west-african-griots",
                "Which historical epic is famously preserved by Mandé griots?",
                List.of(
                        "The Epic of Gilgamesh",
                        "The Epic of Sundiata",
                        "The Kalevala",
                        "The Tale of Genji"
                ),
                1,
                "The Epic of Sundiata recounts the life of Sundiata Keita, founder of the 13th-century Mali Empire."
        ));

        list.add(new QuizQuestion(
                "q-quipu-1",
                "andes-quipu",
                "What numerical base did Inca quipus use to record censuses and tributes?",
                List.of("Base 2 (binary)", "Base 10 (decimal)", "Base 12 (duodecimal)", "Base 60 (sexagesimal)"),
                1,
                "Quipucamayocs encoded numbers in a base-10 positional system using distinct knot types along pendant cords."
        ));
        list.add(new QuizQuestion(
                "q-quipu-2",
                "andes-quipu",
                "Who were the trained specialists responsible for creating and reading quipus?",
                List.of("Quipucamayocs", "Samurai", "Druids", "Skalds"),
                0,
                "Quipucamayocs ('keepers of the knots') maintained imperial records across the Inca road network."
        ));

        list.add(new QuizQuestion(
                "q-alhambra-1",
                "alhambra-geometry",
                "Which mathematical property is famously illustrated by the tilework of the Alhambra?",
                List.of(
                        "Non-Euclidean hyperbolic domes",
                        "All 17 planar wallpaper symmetry groups",
                        "Fibonacci spiral staircases",
                        "Prime-number column spacing"
                ),
                1,
                "Mathematicians have shown that the Alhambra's geometric mosaics and stucco panels exhibit all 17 two-dimensional wallpaper symmetry groups."
        ));
        list.add(new QuizQuestion(
                "q-alhambra-2",
                "alhambra-geometry",
                "Which dynasty built the core palaces of the Alhambra in Granada?",
                List.of("Nasrid dynasty", "Mughal dynasty", "Ming dynasty", "Plantagenet dynasty"),
                0,
                "The Nasrid dynasty constructed the Alhambra's iconic palaces and courtyards during the 13th and 14th centuries."
        ));

        list.add(new QuizQuestion(
                "q-levant-1",
                "levant-mezze",
                "Which three core ingredients traditionally make up Levantine za'atar?",
                List.of(
                        "Cinnamon, cloves, and nutmeg",
                        "Wild thyme, toasted sesame seeds, and sumac",
                        "Turmeric, cumin, and fenugreek",
                        "Saffron, cardamom, and rosewater"
                ),
                1,
                "Za'atar blends aromatic wild thyme (or oregano/marjoram) with nutty toasted sesame seeds and tangy crimson sumac."
        ));
        list.add(new QuizQuestion(
                "q-levant-2",
                "levant-mezze",
                "What does the tradition of mezze primarily emphasize in Levantine dining?",
                List.of(
                        "Strict silent individual courses",
                        "Communal sharing and unhurried hospitality",
                        "Cooking exclusively over volcanic stone",
                        "Serving desserts before savory dishes"
                ),
                1,
                "Mezze centers on shared small plates that encourage conversation, generosity, and community."
        ));

        list.add(new QuizQuestion(
                "q-maori-1",
                "maori-whakairo",
                "In Māori culture, what does a traditional meeting house (wharenui) symbolically represent?",
                List.of(
                        "A sailing canoe's mast",
                        "The body of an ancestor",
                        "A volcanic crater",
                        "A constellation of stars"
                ),
                1,
                "The wharenui embodies an ancestor—with ridgepole as spine, rafters as ribs, and carvings recording whakapapa (genealogy)."
        ));
        list.add(new QuizQuestion(
                "q-maori-2",
                "maori-whakairo",
                "What is the premier national kapa haka festival held in Aotearoa (New Zealand)?",
                List.of("Te Matatini", "Inti Raymi", "Gion Matsuri", "Naadam"),
                0,
                "Te Matatini celebrates excellence in Māori performing arts, bringing together kapa haka groups from across Aotearoa and beyond."
        ));

        list.add(new QuizQuestion(
                "q-muertos-1",
                "dia-de-muertos",
                "Which flower is traditionally used to guide spirits home to Día de los Muertos ofrendas?",
                List.of("Lotus", "Cempasúchil (Mexican marigold)", "Cherry blossom", "Bluebell"),
                1,
                "Cempasúchil petals are laid in bright orange paths because their color and scent are believed to guide loved ones' spirits."
        ));
        list.add(new QuizQuestion(
                "q-muertos-2",
                "dia-de-muertos",
                "In what year was Día de los Muertos inscribed by UNESCO as Intangible Cultural Heritage?",
                List.of("1985", "1996", "2008", "2020"),
                2,
                "UNESCO inscribed the Indigenous festivity dedicated to the dead in 2008."
        ));

        return list;
    }
}
