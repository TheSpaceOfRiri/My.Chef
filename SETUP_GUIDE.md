# 🍳 MyChef App — Android Studio Setup Guide

## Step 1: Import Project into Android Studio

1. Open **Android Studio**
2. Click **"Open"** (not "New Project")
3. Navigate to the **MyChef** folder you received
4. Click **OK**
5. Wait for Gradle to sync (bottom bar will show progress)

---

## Step 2: Add the Chibi Mascot Image

Your chibi chef image (uploaded as `1772615627449_image.png`) goes here:

```
app/src/main/res/drawable/ic_mascot_chibi.png
```

**How to do it in Android Studio:**
1. In Project panel → go to `res/drawable/`
2. Right-click → **"Show in Explorer/Finder"**
3. Copy your chibi PNG there, rename it `ic_mascot_chibi.png`
4. Delete `ic_mascot_chibi.xml` (the placeholder)
5. Android Studio will auto-detect the new file

The chibi will automatically appear on the splash screen, dashboard, and all mascot spots! 🎉

---

## Step 3: Add the Font (MagicDust)

1. Download **MagicDust** font from [dafont.com](https://www.dafont.com) (search "Magic Dust")  
   OR use a free alternative: **Pacifico** or **Fredoka One** from [fonts.google.com](https://fonts.google.com)
2. Rename the `.ttf` file to `magicdust.ttf`
3. Place it in: `app/src/main/res/font/magicdust.ttf`
4. Build & run — all text will use your font automatically!

---

## Step 4: Add Food Images (Optional but Recommended)

Add food photos to make recipe cards look great:

```
res/drawable/recipe_pasta.png
res/drawable/recipe_stirfry.png
res/drawable/recipe_eggs.png
res/drawable/recipe_smoothie.png
res/drawable/recipe_soup.png
res/drawable/recipe_placeholder.png   ← fallback image
```

**Free food photos:** [unsplash.com](https://unsplash.com) (search dish names, free to use)

Then in `RecipeSuggestionsActivity.java`, uncomment these lines:
```java
int imgRes = getResources().getIdentifier(recipe.getImageResName(), "drawable", getPackageName());
holder.thumbnail.setImageResource(imgRes > 0 ? imgRes : R.drawable.recipe_placeholder);
```

---

## Step 5: Add Custom Icons (Optional)

Replace the placeholder circle icons with cute cooking icons:

| File name | Used for |
|-----------|----------|
| `ic_pantry.png` | Pantry button on dashboard |
| `ic_recipes.png` | Recipes button |
| `ic_calendar.png` | Meal planner button |
| `ic_warning.png` | Expiring alerts |
| `ic_favorite.png` | Empty heart (save recipe) |
| `ic_favorite_filled.png` | Filled heart (saved) |
| `ic_profile.png` | Profile button |
| `ic_veggie.png` | Vegetable category icon |
| `ic_dairy.png` | Dairy category icon |

**Free icons:** [flaticon.com](https://flaticon.com) or [iconscout.com](https://iconscout.com)  
Size: **48x48dp** or **96x96px** recommended.

---

## Step 6: Add Lottie Animations (Optional - Makes it Extra Cute!)

Lottie animations are JSON files that play as cute animated illustrations.

1. Go to [lottiefiles.com](https://lottiefiles.com) — it's free!
2. Search: "chef", "cooking", "food", "pantry"  
3. Download as **JSON**
4. Place in `app/src/main/res/raw/chef_animation.json`

5. In `activity_splash.xml`, **uncomment** the Lottie block:
```xml
<com.airbnb.android.lottie.LottieAnimationView
    android:id="@+id/splash_lottie"
    android:layout_width="220dp"
    android:layout_height="220dp"
    app:lottie_rawRes="@raw/chef_animation"
    app:lottie_autoPlay="true"
    app:lottie_loop="true"/>
```
6. Comment out or remove the static `ImageView` for the mascot on splash.

---

## Step 7: Connect Your Phone & Run

1. On your Android phone: **Settings → Developer Options → USB Debugging → Enable**  
   *(If Developer Options isn't visible: Settings → About Phone → tap "Build Number" 7 times)*

2. Connect phone via USB cable

3. In Android Studio, top bar → **select your device** from the dropdown  
   (it should show your phone's name)

4. Click the **▶ Run** button (green triangle)

5. The app will install and launch on your phone! 🎉

---

## Step 8: Add More Recipes

Open `PantryManager.java` and add more recipes in the `getAllRecipes()` method:

```java
recipes.add(new Recipe(6, "Fried Rice", "recipe_friedrice",
    Arrays.asList("rice", "egg", "soy sauce", "carrot", "peas", "oil"),
    Arrays.asList(
        "Cook rice and let it cool.",
        "Scramble egg in hot wok.",
        "Add rice and vegetables.",
        "Season with soy sauce and stir fry 3 min!"
    ), 15, "Easy", "Asian"));
```

---

## 🎨 Where to Add Art — Quick Reference

| What | Where |
|------|-------|
| Chibi mascot | `res/drawable/ic_mascot_chibi.png` |
| Splash background | `res/drawable/splash_background.png` |
| Food photos | `res/drawable/recipe_NAME.png` |
| Cooking icons | `res/drawable/ic_NAME.png` |
| Lottie animations | `res/raw/animation_name.json` |
| Font file | `res/font/magicdust.ttf` |
| App logo | `res/mipmap-*/ic_launcher.png` (all sizes) |

---

## Troubleshooting

**"Unresolved reference" error** → Rebuild: Build → Clean Project → Rebuild Project

**"Font not found"** → Make sure `magicdust.ttf` is in `res/font/` folder, or temporarily remove `android:fontFamily` from themes.xml

**App crashes on start** → Check Logcat (bottom panel in Android Studio) for error message

**Gradle sync failed** → Check internet connection, then File → Invalidate Caches → Restart

---

## App Structure Overview

```
MyChef/
├── app/src/main/
│   ├── AndroidManifest.xml          ← All screens registered here
│   ├── java/com/example/mychef/
│   │   ├── SplashActivity.java      ← Launch screen + animation
│   │   ├── OnboardingActivity.java  ← 3-slide tutorial
│   │   ├── MainActivity.java        ← Dashboard with mascot
│   │   ├── PantryActivity.java      ← Ingredient list
│   │   ├── AddIngredientActivity.java ← Add new ingredient
│   │   ├── RecipeSuggestionsActivity.java ← Recipe cards
│   │   ├── RecipeDetailActivity.java  ← Full recipe + steps
│   │   ├── MealPlannerActivity.java   ← Weekly planner
│   │   ├── SavedRecipesActivity.java  ← Bookmarked recipes
│   │   ├── ExpiryAlertsActivity.java  ← Expiring items
│   │   ├── ProfileActivity.java       ← Settings
│   │   ├── PantryManager.java         ← Data storage + recipes
│   │   ├── Ingredient.java            ← Ingredient model
│   │   └── Recipe.java                ← Recipe model
│   └── res/
│       ├── layout/                    ← All screen XML files
│       ├── drawable/                  ← Images & icons (ADD YOURS HERE)
│       ├── anim/                      ← Animations (bounce, wiggle, etc.)
│       ├── font/                      ← Font files (ADD magicdust.ttf)
│       ├── raw/                       ← Lottie JSON files (optional)
│       └── values/                    ← Colors, strings, themes
```

---

Made with ❤️ — Happy cooking, Chef! 🍳✨
