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
 * Curated offline-first curriculum focused on Indian culture, heritage, and school textbook topics.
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
                "Rani ki Vav and Smart Water Saving in Gujarat",
                HeritageRegion.WEST_INDIA,
                HeritageCategory.ARCHITECTURE,
                LearningClass.HIGH,
                SchoolSubject.GEOGRAPHY,
                "Water Conservation & Groundwater Table",
                "Geography Ch. 3: Water Resources & Rainwater Harvesting",
                "In your Geography textbook, the water table is the level underground where soil holds water. Stepwells like Rani ki Vav show this clearly: when water drops in summer, people walk down more steps to reach it, and thick stone keeps the well cool.",
                List.of(
                        "Groundwater fills up during rainy monsoon months.",
                        "Stepwells store water and keep the air cool."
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
                                "Queen Udayamati built Rani ki Vav in the 11th century. Instead of going up like a tall building, it goes seven floors down into the earth with beautiful stone carvings."),
                        new LessonSection(
                                "A Cool Meeting Place",
                                "Stepwells were not only for drinking water. Thick stone walls and deep shade kept the air cool, so travelers and local people rested there during hot summers.")
                ),
                List.of(
                        "Rani ki Vav became a UNESCO World Heritage Site in 2014.",
                        "Built in the Maru-Gurjara style using sandstone.",
                        "Has seven levels going about 27 meters underground."
                ),
                List.of(
                        new Flashcard("Water Table", "The underground level where soil holds water—stepwells descend to reach it all year."),
                        new Flashcard("Vav / Baori", "Traditional Indian stepwell built to collect and cool rainwater."),
                        new Flashcard("Maru-Gurjara Style", "11th-century western Indian stone architecture with detailed carvings.")
                )
        ));

        list.add(new Lesson(
                "india-zero-decimal",
                "Zero & the Decimal System of Ancient India",
                "How Aryabhata and Indian Scholars Changed World Math",
                HeritageRegion.NORTH_INDIA,
                HeritageCategory.LITERATURE_SCRIPTS,
                LearningClass.HIGH,
                SchoolSubject.MATH_GEOMETRY,
                "Zero, Place Value & Base-10 Numbers",
                "Mathematics Ch. 1: Place Value & Indian Number System",
                "Your Math textbook uses zero (0) and groups of 10 every day. Ancient Indian scholars like Aryabhata and Brahmagupta gave the world the symbol for zero and place-value rules, making big calculations simple.",
                List.of(
                        "Zero acts as a placeholder in base-10 place value.",
                        "Brahmagupta wrote clear rules for adding and subtracting with zero."
                ),
                "5th – 7th Century CE",
                "Kusumapura (Patna) & Bhinmal, India",
                6,
                "See how ancient Indian mathematicians invented zero and the base-10 place-value system used worldwide today.",
                List.of(
                        new LessonSection(
                                "Why Zero Was a Big Idea",
                                "Before zero, writing numbers like 105 or 1000 was confusing. Indian scholars used a dot or circle called shunya (meaning 'empty') to hold an empty place."),
                        new LessonSection(
                                "Aryabhata and Brahmagupta",
                                "Aryabhata used place-value math in astronomy, and Brahmagupta wrote the first clear rules for working with zero and negative numbers.")
                ),
                List.of(
                        "Shunya is the Sanskrit word for zero.",
                        "The Bakhshali manuscript shows early Indian dot-zero symbols.",
                        "Indian numerals traveled from India to the Arab world and Europe."
                ),
                List.of(
                        new Flashcard("Shunya", "Sanskrit word for 'zero' or 'empty' used in ancient Indian math."),
                        new Flashcard("Place Value", "Where a digit sits (ones, tens, hundreds) tells its value.")
                )
        ));

        list.add(new Lesson(
                "madhubani-folk-art",
                "Madhubani Folk Painting of Bihar",
                "Natural Dyes, Symmetry & Stories on Mud Walls",
                HeritageRegion.EAST_INDIA,
                HeritageCategory.CRAFTS_TEXTILES,
                LearningClass.PRIMARY,
                SchoolSubject.ART_LITERATURE,
                "Natural Dyes, Folk Art & Visual Symmetry",
                "Language & Art Ch. 4: Indian Folk Art & Natural Colors",
                "Art textbooks teach how artists use lines, symmetry, and natural colors. In Mithila (Bihar), women painted Madhubani art on walls using rice paste, turmeric, indigo, and flower petals.",
                List.of(
                        "Madhubani uses natural plant and mineral colors.",
                        "Every empty space is filled with leaves, fish, or geometric lines."
                ),
                "Ancient – Present",
                "Mithila, Bihar, India",
                6,
                "Explore colorful Madhubani paintings made with natural plant colors, bamboo twigs, and traditional Indian stories.",
                List.of(
                        new LessonSection(
                                "Art Made from Nature",
                                "Instead of chemical paint, artists used turmeric for yellow, indigo for blue, rice paste for white, and lamp soot for black."),
                        new LessonSection(
                                "Stories of Nature and Festivals",
                                "Paintings show peacocks, lotus flowers, the sun, and village life—bringing joy and good luck to homes during weddings and festivals.")
                ),
                List.of(
                        "Also called Mithila painting after the Mithila region of Bihar.",
                        "Artists traditionally use bamboo sticks wrapped in cotton as brushes.",
                        "Often features double-line borders and repeating patterns."
                ),
                List.of(
                        new Flashcard("Madhubani", "Traditional folk painting from Bihar using natural plant colors."),
                        new Flashcard("Natural Dyes", "Colors made from turmeric, indigo, leaves, and rice paste.")
                )
        ));

        list.add(new Lesson(
                "bharatanatyam-dance",
                "Bharatanatyam: Classical Dance of India",
                "Hand Gestures (Mudras), Rhythm & Storytelling",
                HeritageRegion.SOUTH_INDIA,
                HeritageCategory.PERFORMING_ARTS,
                LearningClass.MIDDLE,
                SchoolSubject.ART_LITERATURE,
                "Expression, Rhythm & Indian Performing Arts",
                "Social Studies Ch. 6: Classical Dances & Cultural Heritage of India",
                "Social Studies textbooks explain India's eight classical dances. Bharatanatyam from Tamil Nadu uses hand signs (mudras), footwork (tala), and facial expressions (abhinaya) to tell stories without speaking.",
                List.of(
                        "Bharatanatyam comes from Tamil Nadu in South India.",
                        "Mudras are hand gestures that express ideas and stories."
                ),
                "Ancient (Natyashastra) – Present",
                "Tamil Nadu, South India",
                7,
                "Discover how Bharatanatyam dancers use hand signs, music, and graceful steps to tell Indian stories.",
                List.of(
                        new LessonSection(
                                "Speaking with Hands and Eyes",
                                "Dancers use mudras—special shapes with their fingers—to show a lotus, a deer, rain, or joy. Every movement has a clear meaning."),
                        new LessonSection(
                                "Music and Rhythm Together",
                                "Dancers wear ankle bells (ghungroo) that match the beat of Carnatic music and drums.")
                ),
                List.of(
                        "Described in the ancient text Natyashastra.",
                        "Combines Bhava (expression), Raga (melody), and Tala (rhythm).",
                        "One of India's oldest living classical dance forms."
                ),
                List.of(
                        new Flashcard("Mudra", "Meaningful hand gesture used in Indian classical dance."),
                        new Flashcard("Tala", "Musical rhythm cycle followed by dancers and drummers.")
                )
        ));

        list.add(new Lesson(
                "nalanda-university",
                "Nalanda: Ancient Center of Learning",
                "Libraries, Debate & Scholars from Across Asia",
                HeritageRegion.EAST_INDIA,
                HeritageCategory.LITERATURE_SCRIPTS,
                LearningClass.COLLEGE,
                SchoolSubject.HISTORY_CIVICS,
                "Ancient Indian Universities & Knowledge Exchange",
                "History Ch. 5: Ancient Indian Education & Nalanda Mahavihara",
                "History textbooks describe Nalanda in Bihar as one of the world's first residential universities. Students from India, China, Korea, and Tibet lived there to study astronomy, medicine, logic, and literature.",
                List.of(
                        "Nalanda flourished from the 5th to 12th century CE in Bihar.",
                        "Scholars like Xuanzang wrote detailed accounts of Nalanda's libraries."
                ),
                "5th – 12th Century CE",
                "Nalanda, Bihar, India",
                7,
                "Learn about Nalanda, India's famous ancient university where thousands of students lived and studied together.",
                List.of(
                        new LessonSection(
                                "A Campus Ahead of Its Time",
                                "Nalanda had brick monasteries, lecture halls, and three huge library buildings—Ratnasagara, Ratnadadhi, and Ratnaranjaka."),
                        new LessonSection(
                                "Open Debate and Discovery",
                                "Students learned by asking questions and debating ideas respectfully with teachers from many lands.")
                ),
                List.of(
                        "Inscribed as a UNESCO World Heritage Site in 2016.",
                        "Housed up to 10,000 students and 2,000 teachers at its peak.",
                        "Taught medicine, grammar, logic, math, and astronomy."
                ),
                List.of(
                        new Flashcard("Nalanda", "Ancient residential university in Bihar attracting scholars across Asia."),
                        new Flashcard("Ratnasagara", "One of Nalanda's famous multi-story library buildings.")
                )
        ));

        list.add(new Lesson(
                "ayurveda-spices",
                "Ayurveda & Medicinal Spices of India",
                "Turmeric, Tulsi & Traditional Science of Health",
                HeritageRegion.SOUTH_INDIA,
                HeritageCategory.CULINARY_TRADITIONS,
                LearningClass.PRIMARY,
                SchoolSubject.SCIENCE_MATERIALS,
                "Medicinal Plants, Spices & Everyday Health",
                "Science Ch. 2: Medicinal Plants & Food Nutrition in India",
                "Science textbooks explain how plants help keep our bodies healthy. Traditional Indian kitchens and Ayurveda use turmeric (haldi), tulsi, ginger, and black pepper for their natural healing properties.",
                List.of(
                        "Turmeric contains curcumin, known for soothing inflammation.",
                        "India's Malabar Coast in Kerala was famous worldwide for black pepper and cardamom."
                ),
                "Ancient – Present",
                "Kerala & Pan-India",
                6,
                "See how Indian families use kitchen spices like turmeric, tulsi, and ginger as everyday natural science.",
                List.of(
                        new LessonSection(
                                "Kitchen as a Medicine Box",
                                "In Indian homes, warm turmeric milk helps soothe a cough, and tulsi tea helps when you have a cold. These habits come from centuries of observation."),
                        new LessonSection(
                                "The Spice Coast of Kerala",
                                "Kerala's warm, rainy climate grows black pepper, cardamom, and cinnamon—spices that once brought ships from all over the world to India.")
                ),
                List.of(
                        "Ayurveda means 'knowledge of life' in Sanskrit.",
                        "Charaka Samhita and Sushruta Samhita are classic Indian medical texts.",
                        "India is one of the world's largest producers of spices."
                ),
                List.of(
                        new Flashcard("Ayurveda", "Ancient Indian system of health and natural balance."),
                        new Flashcard("Tulsi", "Holy basil plant widely used in Indian homes for immunity.")
                )
        ));

        list.add(new Lesson(
                "kalamkari-textiles",
                "Kalamkari & Indian Handloom Heritage",
                "Hand-Drawn Cotton Fabrics & Natural Plant Dyes",
                HeritageRegion.SOUTH_INDIA,
                HeritageCategory.CRAFTS_TEXTILES,
                LearningClass.MIDDLE,
                SchoolSubject.SCIENCE_MATERIALS,
                "Natural Dyes, Mordants & Cotton Fibers",
                "Science Ch. 4: Natural Fibers & Dye Chemistry",
                "Science textbooks teach about natural cotton fibers and how dyes stick to cloth. Kalamkari artists in Andhra Pradesh use bamboo pens and natural alum (mordant) so plant colors stay bright even after washing.",
                List.of(
                        "Kalamkari means 'pen work' (kalam = pen, kari = craft).",
                        "Alum acts as a mordant to bond natural dye to cotton."
                ),
                "16th Century – Present",
                "Srikalahasti & Machilipatnam, Andhra Pradesh",
                6,
                "Discover how Indian weavers and painters turn cotton cloth into colorful art using bamboo pens and plant dyes.",
                List.of(
                        new LessonSection(
                                "Drawing with a Bamboo Pen",
                                "Artists dip a pointed bamboo stick in fermented jaggery and iron water to draw crisp black outlines on cotton cloth."),
                        new LessonSection(
                                "Colors That Last",
                                "Washing the cloth in running river water and boiling it with madder root and myrobalan locks the colors into the cotton.")
                ),
                List.of(
                        "Two famous styles: Srikalahasti (hand-drawn) and Machilipatnam (block-printed).",
                        "Uses cotton cloth treated with milk and myrobalan.",
                        "Part of India's rich handloom textile tradition."
                ),
                List.of(
                        new Flashcard("Kalamkari", "Traditional Indian textile art made with a bamboo pen and natural dyes."),
                        new Flashcard("Mordant", "A natural helper like alum that fixes dye onto cotton fabric.")
                )
        ));

        list.add(new Lesson(
                "diwali-pongal-festivals",
                "Diwali & Pongal: Festivals of Light and Harvest",
                "Seasonal Rhythms, Lamps & Gratitude Across India",
                HeritageRegion.PAN_INDIA,
                HeritageCategory.FESTIVALS_RITUALS,
                LearningClass.PRIMARY,
                SchoolSubject.HISTORY_CIVICS,
                "Indian Seasons, Harvests & Community Festivals",
                "Social Studies Ch. 3: Festivals of India & Harvest Traditions",
                "Social Studies textbooks explain that Indian festivals follow seasons and farming cycles. Diwali celebrates light over darkness with clay lamps (diyas), while Pongal, Makar Sankranti, and Baisakhi thank nature for the harvest.",
                List.of(
                        "Harvest festivals include Pongal (Tamil Nadu), Bihu (Assam), and Lohri (Punjab).",
                        "Clay diyas and rangoli use natural materials from local soil and rice."
                ),
                "Ancient – Present",
                "Across All States of India",
                5,
                "Celebrate how Indian festivals bring families together with clay lamps, rangoli art, and harvest feasts.",
                List.of(
                        new LessonSection(
                                "Clay Lamps and Rangoli",
                                "During Diwali, families light earthen diyas and draw colorful rangoli patterns at the doorway to welcome guests and spread joy."),
                        new LessonSection(
                                "Thanking Nature for the Harvest",
                                "In January, Pongal in Tamil Nadu, Makar Sankranti across India, and Magh Bihu in Assam celebrate fresh rice, sugarcane, and sunny days.")
                ),
                List.of(
                        "Rangoli patterns often use rice flour, which also feeds small birds and ants.",
                        "Harvest festivals happen across every region of India.",
                        "Festivals pass down stories, songs, and recipes to younger generations."
                ),
                List.of(
                        new Flashcard("Diya", "Small handmade clay lamp lit during Indian festivals."),
                        new Flashcard("Pongal", "South Indian harvest festival thanking the sun and farmers.")
                )
        ));

        list.add(new Lesson(
                "northeast-bamboo-craft",
                "Bamboo Craft & Living Bridges of Northeast India",
                "Eco-Friendly Engineering in Assam, Nagaland & Meghalaya",
                HeritageRegion.NORTHEAST_INDIA,
                HeritageCategory.ARCHITECTURE,
                LearningClass.MIDDLE,
                SchoolSubject.GEOGRAPHY,
                "Sustainable Materials & Living Root Bridges",
                "Geography Ch. 6: Natural Vegetation & Sustainable Living in Northeast India",
                "Geography textbooks highlight heavy rainfall and lush forests in Northeast India. Communities weave strong bamboo baskets and guide rubber-tree roots across rivers to grow living bridges that last for centuries.",
                List.of(
                        "Living root bridges in Meghalaya grow stronger over decades.",
                        "Bamboo grows fast and replaces plastic and steel in daily crafts."
                ),
                "Traditional – Present",
                "Meghalaya, Assam & Nagaland, India",
                6,
                "Explore how people in Northeast India build living tree-root bridges and weave everyday tools from bamboo.",
                List.of(
                        new LessonSection(
                                "Bridges That Grow Alive",
                                "In rainy Meghalaya, wooden bridges rot quickly. Khasi and Jaintia communities gently guide aerial roots of rubber fig trees across streams until they form strong, living bridges."),
                        new LessonSection(
                                "Bamboo for Everything",
                                "Across Assam and Nagaland, artisans weave bamboo into water bottles, houses, baskets, and musical flutes—a zero-waste tradition.")
                ),
                List.of(
                        "Bamboo is actually a giant, fast-growing grass.",
                        "Meghalaya's living root bridges can hold dozens of people safely.",
                        "Showcases deep harmony between Indian communities and forest ecology."
                ),
                List.of(
                        new Flashcard("Living Root Bridge", "Eco-friendly bridge grown from rubber-tree roots in Meghalaya."),
                        new Flashcard("Bamboo Craft", "Lightweight, renewable Indian craft used for homes, baskets, and music.")
                )
        ));

        list.add(new Lesson(
                "warli-tribal-art",
                "Warli Traditional Art of Maharashtra",
                "Circles, Triangles & Village Life in White Rice Paste",
                HeritageRegion.WEST_INDIA,
                HeritageCategory.CRAFTS_TEXTILES,
                LearningClass.PRIMARY,
                SchoolSubject.ART_LITERATURE,
                "Geometric Shapes in Traditional Indian Art",
                "Mathematics & Art Ch. 2: Basic Shapes in Indian Folk Art",
                "Your textbook teaches circles, triangles, and squares. Warli artists in Maharashtra use only these three simple shapes—with white rice paste on brown mud walls—to draw dancing people, trees, and farming.",
                List.of(
                        "Warli art uses circles (sun/moon), triangles (mountains/trees), and squares (sacred space).",
                        "White paint is made from rice paste mixed with water and gum."
                ),
                "Ancient – Present",
                "Palghar & Thane, Maharashtra, India",
                5,
                "See how Warli tribal artists in Maharashtra draw lively village scenes using only circles, triangles, and squares.",
                List.of(
                        new LessonSection(
                                "Three Simple Shapes",
                                "In Warli art, two triangles joined at the tip make a person, a circle shows the sun or moon, and a square frames the painting."),
                        new LessonSection(
                                "Painted with Rice Paste",
                                "Artists paint with white rice paste using a chewed bamboo stick as a brush on red-brown mud walls.")
                ),
                List.of(
                        "Comes from the Warli community of Maharashtra.",
                        "Famous for the Tarpa circle dance motif.",
                        "Uses only white rice paste on earthen walls."
                ),
                List.of(
                        new Flashcard("Warli Art", "Traditional Maharashtra art using circles, triangles, and rice paste."),
                        new Flashcard("Tarpa Dance", "Circle dance often shown in Warli paintings.")
                )
        ));

        return list;
    }

    private List<QuizQuestion> buildQuizQuestions() {
        List<QuizQuestion> list = new ArrayList<>();

        list.add(new QuizQuestion(
                "q-stepwells-1",
                "indus-stepwells",
                "Why were stepwells like Rani ki Vav built with steps going down?",
                List.of(
                        "To reach underground water all year and stay cool",
                        "To hide treasure from ships",
                        "To grow rice underwater",
                        "To watch stars at night"
                ),
                0,
                "Steps allowed people to reach groundwater even when the water level dropped in summer."
        ));
        list.add(new QuizQuestion(
                "q-stepwells-2",
                "indus-stepwells",
                "In which Indian state is Rani ki Vav located?",
                List.of("Kerala", "Gujarat", "Assam", "Odisha"),
                1,
                "Rani ki Vav is in Patan, Gujarat, and is a UNESCO World Heritage Site."
        ));

        list.add(new QuizQuestion(
                "q-zero-1",
                "india-zero-decimal",
                "What does the Sanskrit word 'shunya' mean in Indian mathematics?",
                List.of("Ten", "Zero or empty", "Triangle", "Infinity"),
                1,
                "Shunya means zero or empty, used as a placeholder in India's base-10 system."
        ));
        list.add(new QuizQuestion(
                "q-zero-2",
                "india-zero-decimal",
                "Which ancient Indian mathematician wrote rules for adding and subtracting with zero?",
                List.of("Brahmagupta", "Euclid", "Pythagoras", "Newton"),
                0,
                "Brahmagupta wrote clear rules for zero and negative numbers in the 7th century CE."
        ));

        list.add(new QuizQuestion(
                "q-madhubani-1",
                "madhubani-folk-art",
                "Which Indian state is the home of Madhubani (Mithila) folk painting?",
                List.of("Punjab", "Bihar", "Goa", "Kerala"),
                1,
                "Madhubani painting comes from the Mithila region of Bihar."
        ));
        list.add(new QuizQuestion(
                "q-madhubani-2",
                "madhubani-folk-art",
                "What do traditional Madhubani artists use to make yellow color?",
                List.of("Turmeric", "Plastic paint", "Chalk", "Sand"),
                0,
                "Artists use natural plant ingredients like turmeric for yellow and indigo for blue."
        ));

        list.add(new QuizQuestion(
                "q-dance-1",
                "bharatanatyam-dance",
                "Which South Indian state is the birthplace of Bharatanatyam?",
                List.of("Tamil Nadu", "Assam", "Rajasthan", "Haryana"),
                0,
                "Bharatanatyam is a classical dance form from Tamil Nadu."
        ));
        list.add(new QuizQuestion(
                "q-dance-2",
                "bharatanatyam-dance",
                "What are 'mudras' in Bharatanatyam?",
                List.of("Hand gestures that tell a story", "Drums", "Stage curtains", "Shoes"),
                0,
                "Mudras are expressive hand shapes used to communicate ideas and emotions."
        ));

        list.add(new QuizQuestion(
                "q-nalanda-1",
                "nalanda-university",
                "Where was the ancient residential university of Nalanda located?",
                List.of("Bihar", "Gujarat", "Kerala", "Goa"),
                0,
                "Nalanda Mahavihara was located in Bihar and attracted scholars from across Asia."
        ));
        list.add(new QuizQuestion(
                "q-nalanda-2",
                "nalanda-university",
                "What was 'Ratnasagara' at Nalanda?",
                List.of("A famous multi-story library", "A river", "A mountain", "A festival"),
                0,
                "Ratnasagara ('Ocean of Jewels') was one of Nalanda's three grand library buildings."
        ));

        list.add(new QuizQuestion(
                "q-ayurveda-1",
                "ayurveda-spices",
                "What does the Sanskrit word 'Ayurveda' mean?",
                List.of("Knowledge of life", "Stone carving", "Star map", "Water well"),
                0,
                "Ayurveda translates to 'knowledge of life' and focuses on natural health."
        ));
        list.add(new QuizQuestion(
                "q-ayurveda-2",
                "ayurveda-spices",
                "Which Indian state is famously known as the Spice Coast?",
                List.of("Kerala", "Punjab", "Bihar", "Sikkim"),
                0,
                "Kerala's Malabar Coast has been famous for black pepper and cardamom for centuries."
        ));

        list.add(new QuizQuestion(
                "q-kalamkari-1",
                "kalamkari-textiles",
                "What does the word 'Kalamkari' mean?",
                List.of("Pen work", "Clay pot", "Gold coin", "Stone bridge"),
                0,
                "Kalam means pen and kari means craft—artists draw on cotton using a bamboo pen."
        ));
        list.add(new QuizQuestion(
                "q-kalamkari-2",
                "kalamkari-textiles",
                "Why do Kalamkari artists use alum on cotton cloth?",
                List.of("To help natural plant dyes stick to the fabric", "To make cloth heavier", "To bleach cloth white", "To burn the edges"),
                0,
                "Alum acts as a mordant that bonds natural dye molecules to cotton fibers."
        ));

        list.add(new QuizQuestion(
                "q-festivals-1",
                "diwali-pongal-festivals",
                "Which South Indian festival celebrates the winter rice harvest?",
                List.of("Pongal", "Holi", "Raksha Bandhan", "Eid"),
                0,
                "Pongal is celebrated in Tamil Nadu to thank the sun, nature, and farmers for the harvest."
        ));
        list.add(new QuizQuestion(
                "q-festivals-2",
                "diwali-pongal-festivals",
                "What are traditional rangoli patterns often made with so birds and ants can eat too?",
                List.of("Rice flour", "Glass", "Iron powder", "Plastic"),
                0,
                "Many families draw rangoli using rice flour as a kind gesture toward small creatures."
        ));

        list.add(new QuizQuestion(
                "q-ne-1",
                "northeast-bamboo-craft",
                "In which Indian state do communities grow living root bridges across rivers?",
                List.of("Meghalaya", "Rajasthan", "Punjab", "Gujarat"),
                0,
                "Khasi and Jaintia communities in Meghalaya guide rubber-tree roots into living bridges."
        ));
        list.add(new QuizQuestion(
                "q-ne-2",
                "northeast-bamboo-craft",
                "Botanically, what kind of plant is bamboo?",
                List.of("A fast-growing giant grass", "A cactus", "A mushroom", "A seaweed"),
                0,
                "Bamboo is a fast-growing grass widely used for eco-friendly crafts in Northeast India."
        ));

        list.add(new QuizQuestion(
                "q-warli-1",
                "warli-tribal-art",
                "Which three basic shapes are used in Warli traditional art of Maharashtra?",
                List.of("Circle, triangle, and square", "Cube, cone, and sphere", "Hexagon, star, and oval", "Cylinder and prism"),
                0,
                "Warli artists use circles, triangles, and squares to draw people, nature, and village life."
        ));
        list.add(new QuizQuestion(
                "q-warli-2",
                "warli-tribal-art",
                "What natural material is used to make white paint in traditional Warli art?",
                List.of("Rice paste", "Chalk dust", "White plastic", "Milk powder"),
                0,
                "Artists grind rice into a white paste mixed with water and natural gum."
        ));

        return list;
    }
}
