package com.example.food_vault.data.database

import android.content.Context
import androidx.room.*
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.food_vault.R
import com.example.food_vault.data.dao.CartDao
import com.example.food_vault.data.dao.FoodDao
import com.example.food_vault.data.model.CartItem
import com.example.food_vault.data.model.FoodItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [FoodItem::class, CartItem::class],
    version = 5,
    exportSchema = false
)
abstract class FoodDatabase : RoomDatabase() {

    abstract fun foodDao(): FoodDao
    abstract fun cartDao(): CartDao

    companion object {

        @Volatile
        private var INSTANCE: FoodDatabase? = null

        fun getDatabase(context: Context): FoodDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FoodDatabase::class.java,
                    "food_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance

                // 🔥 AUTO-INSERT 25 ITEMS IF DB IS EMPTY
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = instance.foodDao()
                    if (dao.getAllFoodOnce().isEmpty()) {
                        dao.insertAll(getFoodList())
                    }
                }

                instance
            }
        }


        private fun getFoodList(): List<FoodItem> {
            return listOf(

                FoodItem(1,
                    "Chicken Biryani",
                    "Spicy layered rice with chicken",
                    180.0,
                    R.drawable.biryani,
                    false,
                    "1. Wash chicken thoroughly and make deep slits so spices can penetrate\n" +
                            "2. Add curd, ginger garlic paste, turmeric, chilli powder, garam masala, salt and lemon juice\n" +
                            "3. Mix well so every piece is coated and rest for 1–8 hours for deep marination\n" +
                            "4. Wash basmati rice 3–4 times to remove starch and soak for 30 minutes\n" +
                            "5. Heat ghee and fry sliced onions until golden brown to create biryani aroma base\n" +
                            "6. In same pot add whole spices like cinnamon, cloves, cardamom, bay leaf and sauté\n" +
                            "7. Add marinated chicken and cook until it releases moisture and becomes 70–80% done\n" +
                            "8. Add chopped mint, coriander and green chilli for fresh aroma\n" +
                            "9. Layer partially cooked rice over chicken without mixing layers\n" +
                            "10. Pour hot salted water so rice cooks with steam from chicken gravy\n" +
                            "11. Add fried onions and saffron milk for color and flavor\n" +
                            "12. Seal pot and cook on low flame (dum) for 20–25 minutes\n" +
                            "13. Rest before opening so flavors settle and serve layered"),

                FoodItem(2,
                    "Bisibelebath",
                    "Karnataka rice & lentil dish",
                    90.0,
                    R.drawable.bisibelebath,
                    false,
                    "1. Wash rice and toor dal and pressure cook until soft and mushy\n" +
                            "2. Soak tamarind in warm water and extract thick pulp\n" +
                            "3. Cook tamarind extract with spices like sambar powder, turmeric, salt\n" +
                            "4. Mix cooked rice and dal together until well combined\n" +
                            "5. Add tamarind-spice mixture and cook until flavors absorb\n" +
                            "6. Prepare tempering using ghee, mustard seeds, curry leaves and dry red chilli\n" +
                            "7. Pour tempering over bisibelebath and mix well\n" +
                            "8. Serve hot with ghee on top"),

                FoodItem(3,
                    "Burger",
                    "Juicy grilled burger",
                    120.0,
                    R.drawable.burger,
                    false,
                    "1. Prepare patty using minced meat, spices, salt and shape into round discs\n" +
                            "2. Grill or pan fry patty until cooked and slightly crispy outside\n" +
                            "3. Slice burger buns and toast them lightly with butter\n" +
                            "4. Spread sauces like mayonnaise, ketchup or mustard on buns\n" +
                            "5. Place lettuce, tomato, onion slices on bottom bun\n" +
                            "6. Add hot patty and cheese slice on top\n" +
                            "7. Cover with top bun and press lightly before serving"),

                FoodItem(4,
                    "Butter Paneer",
                    "Creamy paneer curry",
                    160.0,
                    R.drawable.butterpaneer,
                    false,
                    "1. Boil tomatoes and remove skin then blend into smooth puree\n" +
                            "2. Soak cashews and grind into paste for creamy texture\n" +
                            "3. Heat butter in pan and sauté ginger garlic paste\n" +
                            "4. Add tomato puree and cook until raw smell disappears\n" +
                            "5. Add chilli powder, salt, garam masala and cook until oil separates\n" +
                            "6. Add cashew paste for thickness and richness\n" +
                            "7. Add paneer cubes and simmer gently\n" +
                            "8. Finish with fresh cream and butter for rich gravy"),

                FoodItem(5,
                    "Chicken Curry",
                    "Spicy chicken curry",
                    170.0,
                    R.drawable.chickencurry,
                    false,
                    "1. Heat oil and fry sliced onions until golden brown\n" +
                            "2. Add ginger garlic paste and cook until raw smell disappears\n" +
                            "3. Add chopped tomatoes and cook until soft and mushy\n" +
                            "4. Add turmeric, chilli powder, coriander powder and mix well\n" +
                            "5. Add chicken pieces and sauté until coated with masala\n" +
                            "6. Add water depending on gravy thickness needed\n" +
                            "7. Cover and cook until chicken is soft and tender\n" +
                            "8. Finish with garam masala and coriander leaves"),

                FoodItem(6,
                    "Chicken Tikka Masala",
                    "Grilled chicken in gravy",
                    190.0,
                    R.drawable.chickentikka,
                    false,
                    "1. Marinate chicken with curd, lemon juice, ginger garlic paste and spices\n" +
                            "2. Rest chicken for several hours for deep flavor absorption\n" +
                            "3. Grill or pan-cook chicken pieces until slightly charred\n" +
                            "4. Prepare gravy by frying onions in butter\n" +
                            "5. Add tomato puree and cashew paste and cook well\n" +
                            "6. Add spices and simmer until gravy thickens\n" +
                            "7. Add grilled chicken pieces into gravy\n" +
                            "8. Finish with cream and butter for restaurant-style taste"),

                FoodItem(7,
                    "Chole Kulcha",
                    "Chickpeas with bread",
                    100.0,
                    R.drawable.cholekulcha,
                    false,
                    "1. Soak chickpeas overnight and pressure cook until soft\n" +
                            "2. Heat oil and sauté onions, ginger garlic paste\n" +
                            "3. Add tomatoes and cook until soft\n" +
                            "4. Add chole masala, turmeric, chilli powder and salt\n" +
                            "5. Add cooked chickpeas and mix well\n" +
                            "6. Simmer until gravy thickens and flavors blend\n" +
                            "7. Serve hot with soft kulcha bread"),

            FoodItem(8, "Dosa", "Crispy dosa", 60.0, R.drawable.dosa, false,
                "1. Soak rice and urad dal separately for 6–8 hours\n" +
                        "2. Grind into smooth batter and mix well\n" +
                        "3. Ferment batter overnight until fluffy and slightly sour\n" +
                        "4. Heat tawa and spread thin layer of batter\n" +
                        "5. Drizzle oil around edges\n" +
                        "6. Cook until golden and crispy\n" +
                        "7. Fold and serve with chutney and sambar"),

            FoodItem(9, "Egg Rice", "Spicy egg rice", 110.0, R.drawable.eggrice, false,
                "1. Break eggs into a bowl and beat with salt and pepper\n" +
                        "2. Heat oil in pan and scramble eggs until soft and fluffy\n" +
                        "3. Remove eggs and keep aside\n" +
                        "4. In same pan, add chopped onions and sauté until soft\n" +
                        "5. Add cooked rice and break any lumps\n" +
                        "6. Add soy sauce, chilli sauce, salt and pepper for flavor\n" +
                        "7. Mix everything on high flame so rice absorbs sauces\n" +
                        "8. Add scrambled eggs back and mix gently\n" +
                        "9. Cook for 1–2 minutes and serve hot"),

            FoodItem(10, "Fries", "Crispy fries", 70.0, R.drawable.fries, false,
                "1. Peel potatoes and cut into even thin strips\n" +
                        "2. Soak in cold water to remove starch for crispiness\n" +
                        "3. Dry completely using cloth or tissue\n" +
                        "4. First fry at low temperature to cook inside\n" +
                        "5. Remove and cool for few minutes\n" +
                        "6. Fry again at high heat until golden and crispy\n" +
                        "7. Sprinkle salt immediately and serve hot"),

            FoodItem(11, "Haleem", "Slow cooked dish", 180.0, R.drawable.haleem, false,
                "1. Cook wheat, lentils and meat separately until soft\n" +
                        "2. Shred cooked meat into fine pieces\n" +
                        "3. Blend wheat and lentils into thick paste\n" +
                        "4. Heat ghee and fry onions until golden\n" +
                        "5. Add shredded meat and spices and cook together\n" +
                        "6. Combine with wheat paste and mix continuously\n" +
                        "7. Slow cook for hours until creamy texture forms\n" +
                        "8. Garnish with fried onions, lemon and coriander"),

            FoodItem(12, "Jeera Rice & Dal", "Rice and dal combo", 120.0, R.drawable.jeerarice, false,
                "1. Wash rice and cook until fluffy and separate grains form\n" +
                        "2. Cook dal with turmeric and salt until soft\n" +
                        "3. Heat ghee in pan and add cumin seeds until they splutter\n" +
                        "4. Pour tempering into dal and mix well\n" +
                        "5. Serve hot dal with jeera rice on side"),

            FoodItem(13, "Malai Chicken", "Creamy chicken", 200.0, R.drawable.malaichicken, false,
                "1. Marinate chicken with cream, spices, ginger garlic paste\n" +
                        "2. Rest chicken to absorb flavors\n" +
                        "3. Heat butter and cook chicken until half done\n" +
                        "4. Add creamy gravy base and cook further\n" +
                        "5. Pour fresh cream and mix gently\n" +
                        "6. Simmer until thick rich gravy forms"),

            FoodItem(14, "Chicken Mandi", "Arabic rice dish", 220.0, R.drawable.mandi, false,
                "1. Marinate chicken with mandi spices and salt\n" +
                        "2. Roast or cook chicken until tender\n" +
                        "3. Cook basmati rice using chicken stock for flavor\n" +
                        "4. Prepare spice-infused broth separately\n" +
                        "5. Layer rice and chicken in large pot\n" +
                        "6. Add ghee and cover tightly\n" +
                        "7. Steam (dum) until flavors combine fully\n" +
                        "8. Serve hot with sauce"),

            FoodItem(15, "Mutton Curry", "Spicy mutton", 240.0, R.drawable.muttoncurry, false,
                "1. Heat oil and fry onions until dark golden brown\n" +
                        "2. Add ginger garlic paste and cook raw smell disappears\n" +
                        "3. Add tomatoes and cook until soft and mashed\n" +
                        "4. Add spices like chilli, turmeric and coriander powder\n" +
                        "5. Add mutton pieces and sauté well\n" +
                        "6. Add water and pressure cook until tender\n" +
                        "7. Simmer until gravy thickens\n" +
                        "8. Finish with garam masala and coriander leaves"),

            FoodItem(16, "Mutton Fry", "Dry mutton", 230.0, R.drawable.muttonfry, false,
                "1. Pressure cook mutton with salt and turmeric until soft\n" +
                        "2. Heat oil and fry onions until golden\n" +
                        "3. Add ginger garlic paste and spices\n" +
                        "4. Add cooked mutton pieces\n" +
                        "5. Stir fry on high flame until water dries\n" +
                        "6. Roast until slightly crispy texture forms\n" +
                        "7. Serve hot with lemon"),

            FoodItem(17, "Shami Kebab", "Minced kebab", 180.0, R.drawable.muttonshamikabab, false,
                "1. Cook mutton and chana dal together until very soft\n" +
                        "2. Drain excess water and cool mixture\n" +
                        "3. Grind into smooth thick paste with spices\n" +
                        "4. Add egg to bind mixture\n" +
                        "5. Shape into small round patties\n" +
                        "6. Shallow fry in oil until golden brown on both sides\n" +
                        "7. Serve hot with chutney"),

            FoodItem(18, "Noodles", "Stir fried noodles", 100.0, R.drawable.noodles, false,
                "1. Boil noodles in salted water until soft but not overcooked\n" +
                        "2. Drain immediately and apply a little oil to prevent sticking\n" +
                        "3. Heat oil in a pan or wok on high flame\n" +
                        "4. Add chopped garlic and sauté briefly for aroma\n" +
                        "5. Add sliced onions and cook until slightly soft\n" +
                        "6. Add mixed vegetables like cabbage, carrot, capsicum and stir fry\n" +
                        "7. Add soy sauce, vinegar, chilli sauce and salt for flavor balance\n" +
                        "8. Toss boiled noodles into the pan\n" +
                        "9. Mix everything on high flame so sauces coat evenly\n" +
                        "10. Serve hot immediately"),

            FoodItem(19, "Punjabi Thali", "Full meal", 250.0, R.drawable.panjabithali, false,
                "1. Prepare multiple dishes including dal, chole, rajma, sabzi separately\n" +
                        "2. Soak and cook rice until fluffy and separate grains form\n" +
                        "3. Knead wheat flour with water and salt to prepare soft roti dough\n" +
                        "4. Roll and cook rotis on hot tawa with light ghee\n" +
                        "5. Cook each curry using onion, tomato, ginger garlic paste and spices\n" +
                        "6. Prepare tempering for dal using ghee, garlic and cumin seeds\n" +
                        "7. Fry or roast papad until crisp\n" +
                        "8. Arrange all dishes together with rice, roti, pickle and salad\n" +
                        "9. Serve as a complete balanced thali meal"),

            FoodItem(20, "Pasta", "Tomato pasta", 140.0, R.drawable.pasta, false,
                "1. Boil pasta in salted water until al dente texture is achieved\n" +
                        "2. Drain pasta and lightly coat with olive oil\n" +
                        "3. Heat olive oil in pan and sauté chopped garlic until aromatic\n" +
                        "4. Add tomato puree and cook until thick sauce forms\n" +
                        "5. Add oregano, chilli flakes, salt and mix well\n" +
                        "6. Simmer sauce until oil slightly separates\n" +
                        "7. Add boiled pasta into sauce\n" +
                        "8. Toss well so pasta absorbs sauce evenly\n" +
                        "9. Top with cheese and serve hot"),

            FoodItem(21, "Pav Bhaji", "Veg mash", 90.0, R.drawable.pavbhaji, false,
                "1. Boil potatoes, cauliflower, peas and mash them together\n" +
                        "2. Heat butter in pan and sauté chopped garlic and onions\n" +
                        "3. Add tomatoes and cook until soft and mushy\n" +
                        "4. Add pav bhaji masala, salt and red chilli powder\n" +
                        "5. Add mashed vegetables and mix well\n" +
                        "6. Add water and simmer until thick consistency forms\n" +
                        "7. Heat butter and toast pav buns on tawa\n" +
                        "8. Serve bhaji hot with buttered pav, onion and lemon"),

            FoodItem(22, "Pizza", "Cheesy pizza", 200.0, R.drawable.pizza, false,
                "1. Prepare dough using flour, yeast, sugar, salt and warm water\n" +
                        "2. Knead dough until soft and elastic, then rest for fermentation\n" +
                        "3. Roll dough into circular pizza base\n" +
                        "4. Spread pizza sauce evenly over base\n" +
                        "5. Add toppings like onion, capsicum, tomato\n" +
                        "6. Add generous layer of mozzarella cheese\n" +
                        "7. Sprinkle oregano and chilli flakes\n" +
                        "8. Bake in oven at high temperature until crust turns golden\n" +
                        "9. Slice and serve hot"),

            FoodItem(23, "Seekh Kebab", "Grilled kebab", 180.0, R.drawable.seekhkebab, false,
                "1. Mince meat and mix with onion, ginger garlic paste and spices\n" +
                        "2. Add egg for binding and mix into sticky mixture\n" +
                        "3. Shape mixture onto skewers evenly\n" +
                        "4. Grill or roast on high heat while rotating\n" +
                        "5. Cook until kebabs are evenly browned and cooked inside\n" +
                        "6. Brush with butter for extra flavor\n" +
                        "7. Serve hot with chutney or salad"),

            FoodItem(24, "Shawarma", "Wrap", 150.0, R.drawable.shawarma, false,
                "1. Slice chicken into thin strips and marinate with yogurt, garlic, lemon juice and spices\n" +
                        "2. Rest chicken for several hours for flavor absorption\n" +
                        "3. Grill or pan cook chicken until browned and fully cooked\n" +
                        "4. Prepare garlic mayo sauce by mixing mayonnaise, garlic and lemon juice\n" +
                        "5. Warm pita bread or roti on pan\n" +
                        "6. Add cooked chicken strips inside bread\n" +
                        "7. Add salad vegetables like onion, lettuce and tomato\n" +
                        "8. Drizzle garlic mayo and roll tightly\n" +
                        "9. Serve fresh and warm"),

            FoodItem(25, "Veg Meal", "Simple thali", 130.0, R.drawable.vegmeal, false,
                "1. Cook dal using pressure cooker until soft\n" +
                        "2. Prepare sabzi using vegetables, onion, tomato and spices\n" +
                        "3. Cook rice until fluffy and separate grains form\n" +
                        "4. Knead flour and prepare soft rotis\n" +
                        "5. Fry or roast papad until crisp\n" +
                        "6. Serve pickle and salad as side dishes\n" +
                        "7. Arrange all items together on plate as a complete thali\n" +
                        "8. Serve hot and fresh")
            )
        }
    }
}