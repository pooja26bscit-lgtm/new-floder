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
                "In your Geography textbook, the water table is the level underground where soil holds water. Stepwells like Rani ki Vav show this clearly: when water drops in summer, people walk down more steps to reach it, and thick stone keeps the well cool.",
                List.of(
                        "Groundwater recharge depends on monsoon infiltration through porous rock.",
                        "Traditional stepwells combine water storage with passive architectural cooling."
                ),
                "11th Century CE",
                "Patan, Gujarat, India",
                8,
                "Learn how builders in old India made deep stone water wells that stayed cool and held water all year.",
                List.of(
                        new LessonSection(
                                "Saving Rainwater in Dry Places",
                                "In dry parts of Gujarat and Rajasthan, heavy rain falls only for a few months. People built deep stone wells with steps, called vav or baori, to save rainwater underground so everyone had water all year."),
                        new LessonSection(
                                "Rani ki Vav: A Temple Going Down",
                                "Queen Udayamati built Rani ki Vav in the 11th century. Instead of going up like a tall building, it goes seven floors down into the earth with beautiful stone carvings on the walls."),
                        new LessonSection(
                                "A Cool Meeting Place",
                                "Stepwells were not only for drinking water. The thick stone walls and deep shade kept the air cool, so travelers and local people rested and talked there during hot summers.")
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
                "Your Science textbook talks about how small parts join to make strong materials called polymers. In Kintsugi, natural tree sap joins with moisture in the air to turn into a hard, waterproof glue.",
                List.of(
                        "Polymerization turns liquid sap into a durable solid network.",
                        "Natural adhesives can be both heat-resistant and food-safe once cured."
                ),
                "15th Century – Present",
                "Kyoto & Honshu, Japan",
                6,
                "See how Japanese artists fix broken bowls with tree sap and gold, showing that imperfection can be beautiful.",
                List.of(
                        new LessonSection(
                                "How It Started",
                                "Kintsugi means 'golden joinery'. Long ago in Japan, when a favorite tea bowl broke, artists did not throw it away. They fixed it carefully and made the crack shine with gold."),
                        new LessonSection(
                                "Using Natural Tree Sap",
                                "Artists use urushi, a natural sap from a tree. In warm, damp air, the sap dries into a strong, food-safe glue. Then they sprinkle gold powder on top."),
                        new LessonSection(
                                "A Lesson About Life",
                                "Kintsugi teaches us not to hide mistakes or broken things. Fixing what we have with care makes it special and avoids waste.")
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
                "History textbooks explain that we learn about the past from old objects, books, and spoken stories. West African griots show how spoken stories kept laws and kingdom history alive for hundreds of years.",
                List.of(
                        "Primary sources include oral epics alongside written chronicles.",
                        "The Mali Empire flourished in West Africa from the 13th century."
                ),
                "13th Century – Present",
                "Mali, Senegal, Guinea & The Gambia",
                7,
                "Meet the storytellers of West Africa who remember centuries of history through songs and a 21-string harp.",
                List.of(
                        new LessonSection(
                                "Keepers of History",
                                "In West Africa, griots (also called jali) are trained storytellers and historians. Before books were common, they remembered family trees, laws, and famous stories like the story of King Sundiata."),
                        new LessonSection(
                                "Music with the Kora",
                                "Griots often play a 21-string instrument called a kora. It is made from a large dried gourd and wood, and its gentle music helps listeners remember the stories."),
                        new LessonSection(
                                "Still Alive Today",
                                "Today, griot songs still inspire modern African music and teach young people about their roots and values.")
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
                "In Math, place value means where a number sits tells us if it is ones, tens, or hundreds. Inca quipus show this with knots: high knots mean 100s, middle knots mean 10s, and low knots mean 1s.",
                List.of(
                        "Base-10 systems group quantities in powers of 10 (1, 10, 100, 1000).",
                        "Positional notation works even without written numerals."
                ),
                "c. 1400 – 1532 CE (and earlier Wari precedents)",
                "Cusco & Andean South America",
                7,
                "See how the Inca people counted and saved records using knotted strings instead of writing on paper.",
                List.of(
                        new LessonSection(
                                "What Is a Quipu?",
                                "A quipu is made of one main string with many colored strings hanging down. Trained helpers tied knots in different places to record numbers and facts."),
                        new LessonSection(
                                "Counting in Tens",
                                "Quipus used groups of ten—just like our math today! Knots near the top stood for hundreds, middle knots stood for tens, and bottom knots stood for ones."),
                        new LessonSection(
                                "More Than Numbers",
                                "Some quipus may also have recorded calendars, taxes, and stories. Scientists are still studying old quipus to learn all their secrets.")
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
                "Geometry textbooks teach that tessellations are shapes that repeat with no gaps. The Alhambra palace shows all 17 mathematical wallpaper symmetry groups using turns and mirror flips.",
                List.of(
                        "Tessellations require angles meeting at a vertex to sum to 360 degrees.",
                        "Symmetry transformations include translation, rotation, and reflection."
                ),
                "13th – 14th Century CE",
                "Granada, Spain",
                8,
                "Discover how builders in Spain used repeating math shapes, poetry, and water fountains in the Alhambra palace.",
                List.of(
                        new LessonSection(
                                "Repeating Shapes Without Gaps",
                                "The walls of the Alhambra are covered in colorful tiles that fit together like a puzzle with no empty spaces. These repeating shapes follow real math rules!"),
                        new LessonSection(
                                "Writing on the Walls",
                                "Artists carved short poems onto the stone walls and arches so light and shadow made the writing look alive."),
                        new LessonSection(
                                "Water That Cools the Air",
                                "Fountains and narrow water channels run through the courtyards. They make soft, peaceful sounds and keep the palace cool.")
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
                "Science textbooks explain that good bacteria can help keep food fresh. Turning milk into thick labneh and salting olives stops bad germs from spoiling the food.",
                List.of(
                        "Beneficial fermentation extends shelf life and enhances nutrition.",
                        "Drying and salting remove moisture needed by spoilage bacteria."
                ),
                "Ancient – Present",
                "Lebanon, Syria, Jordan & Palestine",
                6,
                "Learn how families in the Middle East share small dishes, herbs, and fresh bread to welcome guests.",
                List.of(
                        new LessonSection(
                                "Sharing at the Table",
                                "Mezze means putting many small plates of food in the middle of the table—like hummus, fresh salad, and warm bread—so everyone shares and talks together."),
                        new LessonSection(
                                "Za'atar and Olive Oil",
                                "Za'atar is a tasty mix of wild thyme, toasted sesame seeds, and tangy sumac. People dip warm bread in olive oil and za'atar."),
                        new LessonSection(
                                "Keeping Food Fresh",
                                "People also learned smart ways to save food for later, like drying tomatoes in the sun and turning yogurt into thick labneh.")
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
                "Social Studies textbooks show how people use art and buildings to tell their story. A Māori meeting house uses carved wood to show family roots and bring neighbors together.",
                List.of(
                        "Cultural architecture can encode family history and community values.",
                        "Performing arts preserve language and collective memory."
                ),
                "Pre-European – Present",
                "Aotearoa (New Zealand)",
                7,
                "Learn how Māori wood carving and group songs pass down family stories and respect for nature.",
                List.of(
                        new LessonSection(
                                "A House Shaped Like an Ancestor",
                                "A Māori meeting house (wharenui) stands for a family ancestor. The top beam is the spine, the roof beams are ribs, and the carvings tell family stories."),
                        new LessonSection(
                                "Songs and Dances Together",
                                "Kapa haka brings people together to sing, dance, and welcome guests with energy and pride."),
                        new LessonSection(
                                "Keeping Culture Strong",
                                "Today, schools and big festivals like Te Matatini keep Māori language, carving, and songs alive for young people.")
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
                "Art and Language textbooks explain how colors and objects can stand for big ideas. In Día de los Muertos, marigolds and candles stand for love, light, and family memory.",
                List.of(
                        "Syncretism blends Indigenous traditions with later cultural influences.",
                        "Visual symbols communicate shared meaning across generations."
                ),
                "Pre-Hispanic Roots – Present",
                "Mexico & Mesoamerica",
                6,
                "Learn how families in Mexico remember loved ones with bright orange flowers, candles, and favorite foods.",
                List.of(
                        new LessonSection(
                                "Making a Memory Table",
                                "Families set up a colorful table at home called an ofrenda. They put photos, candles, sweet bread, and favorite foods to remember loved ones with joy."),
                        new LessonSection(
                                "Bright Orange Marigolds",
                                "People spread bright orange marigold petals (cempasúchil) because their bright color and smell are believed to guide spirits home."),
                        new LessonSection(
                                "A Warm Celebration",
                                "Instead of being scary, Día de los Muertos is a warm, colorful time for families to share stories and remember people they love.")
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
