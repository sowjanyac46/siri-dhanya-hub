package com.mindmatrix.siridhanyahub

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Space
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var prefs: SharedPreferences
    private val savedRecipes = linkedSetOf<String>()
    private val favoriteProducts = linkedSetOf<String>()
    private var currentRole = "Buyer"
    private var currentScreen = "Splash"

    // High-quality Native Color Palette for Professional Design
    private val forest = Color.rgb(18, 57, 42)
    private val leaf = Color.rgb(31, 111, 74)
    private val gold = Color.rgb(214, 168, 79)
    private val cream = Color.rgb(255, 249, 234)
    private val ink = Color.rgb(38, 42, 36)
    private val muted = Color.rgb(103, 111, 97)
    private val panel = Color.rgb(255, 253, 246)

    data class MilletPrice(
        val name: String,
        val location: String,
        val price: Int,
        val trend: String,
        val note: String
    )

    data class Recipe(
        val name: String,
        val millet: String,
        val time: String,
        val difficulty: String,
        val ingredients: List<String>,
        val steps: List<String>,
        val nutrition: String,
        val description: String,
        val healthBenefits: String,
        val imageEmoji: String = "🍲"
    )

    data class Product(
        val id: String,
        val name: String,
        val farmer: String,
        val location: String,
        val price: String,
        val pack: String,
        val phone: String,
        val description: String,
        val healthBenefits: String,
        val fpoDetails: String = "Certified Organic Farmer Group",
        val imageEmoji: String = "🌾"
    )

    data class Order(
        val product: String,
        val date: String,
        val total: String,
        val status: String
    )

    private val prices = listOf(
        MilletPrice("Ragi", "Bengaluru", 58, "up", "High demand for malt"),
        MilletPrice("Jowar", "Mysuru", 46, "down", "Fresh stock arrived"),
        MilletPrice("Bajra", "Davanagere", 42, "up", "Stable wholesale demand"),
        MilletPrice("Saame", "Mandya", 72, "up", "Organic lots moving fast"),
        MilletPrice("Navane", "Bengaluru", 82, "down", "Retail prices easing")
    )

    private val recipesList = listOf(
        Recipe(
            "Ragi Dosa", "Ragi", "25 min", "Easy",
            listOf("Ragi flour", "Rice flour", "Curd", "Onion"),
            listOf("Mix batter", "Rest for 10 min", "Cook on tawa until crisp"),
            "Calcium: 344mg, Iron: 3.9mg",
            "A crispy, healthy breakfast staple made from fermented ragi batter.",
            "Strengthens bones and improves daily mineral intake.",
            "🥞"
        ),
        Recipe(
            "Foxtail Pongal", "Navane", "35 min", "Medium",
            listOf("Foxtail millet", "Moong dal", "Pepper", "Ghee"),
            listOf("Wash millet and dal", "Pressure cook with water", "Temper with spices"),
            "Fiber: 8g, Protein: 12g",
            "A nutritious one-pot comfort meal packed with protein and minerals.",
            "Excellent for blood sugar management and heart health.",
            "🥣"
        )
    )

    private val products = listOf(
        Product("P1", "Organic Ragi", "Tumbige Farmers Trust", "Mandya", "Rs. 65", "1kg", "9876543210", 
            "Pure organic ragi grown using traditional methods.", "Rich in calcium and natural iron. Good for bone health.", "Mandya District FPO", "🌾"),
        Product("P2", "Unpolished Jowar", "Siridhanya Cluster", "Davanagere", "Rs. 52", "5kg", "9876501234", 
            "Traditional white jowar grains preserved by local seed savers.", "Gluten-free heart healthy choice with high protein.", "Davanagere Growers Collective", "🌾"),
        Product("P3", "Foxtail Millet", "Sahaja Samrudha", "Bengaluru", "Rs. 92", "1kg", "9988776655", 
            "Double cleaned Navane grain suitable for pulses and rice replacement.", "High fiber for steady blood sugar energy.", "Karnataka Organic Network", "🌾")
    )

    private val ordersList = listOf(
        Order("Organic Ragi", "10 May 2026", "Rs. 325", "Shipped"),
        Order("Foxtail Millet", "22 Apr 2026", "Rs. 92", "Delivered")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("siridhanya_hub", Context.MODE_PRIVATE)
        currentRole = prefs.getString("role", "Buyer") ?: "Buyer"
        savedRecipes.addAll(prefs.getStringSet("saved_recipes", emptySet()) ?: emptySet())
        favoriteProducts.addAll(prefs.getStringSet("fav_products", emptySet()) ?: emptySet())

        showSplash()
    }

    override fun onBackPressed() {
        if (currentScreen == "Home" || currentScreen == "Splash" || currentScreen == "Login") {
            super.onBackPressed()
        } else {
            showHome() // Smart Navigation: returns to Home Page from secondary screens
        }
    }

    private fun showSplash() {
        currentScreen = "Splash"
        val root = LinearLayout(this).vertical().center().apply {
            setBackgroundColor(forest)
            setPadding(dp(28), dp(28), dp(28), dp(28))
        }

        val logo = ImageView(this).apply {
            setImageResource(R.drawable.ic_launcher)
            alpha = 0f
            animate().alpha(1f).scaleX(1.1f).scaleY(1.1f).setDuration(1200).start()
        }
        root.addView(logo, LinearLayout.LayoutParams(dp(140), dp(140)))
        root.addView(space(10))
        root.addView(title("Siri-Dhanya Hub", Color.WHITE, 34))
        root.addView(label("HEALTHY FOOD · HEALTHY LIFE", gold, 16).centerText())
        root.addView(space(40))
        root.addView(label("🌾 Welcome to the Millet Universe 🌾", cream, 14).centerText())
        setContentView(root)

        // Professional Splash Screen duration: minimum 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            if (prefs.getBoolean("logged_in", false)) showHome() else showLogin()
        }, 3000)
    }

    private fun showLogin() {
        currentScreen = "Login"
        val root = screen("🔐 Secure Login", "Access your personalized millet experience.")
        
        // Logo on Login Page
        root.addView(logoBox())
        
        val emailOrPhone = input("Email or Phone Number")
        val password = input("Password", true)
        root.addView(emailOrPhone)
        root.addView(password)

        // Buyer/Seller Selection Option
        root.addView(sectionTitle("Login As"))
        val roleRow = LinearLayout(this).horizontal().apply { setPadding(0, dp(5), 0, dp(15)) }
        roleRow.addView(choiceButton("Buyer 🛒", currentRole == "Buyer") { currentRole = "Buyer"; showLogin() }, weightParams())
        roleRow.addView(choiceButton("Seller 👨‍🌾", currentRole == "Seller") { currentRole = "Seller"; showLogin() }, weightParams())
        root.addView(roleRow)

        root.addView(primaryButton("Login") {
            val user = emailOrPhone.text.toString().trim()
            val pass = password.text.toString().trim()
            
            when {
                user.isEmpty() -> toast("Please enter Email or Phone Number")
                pass.isEmpty() -> toast("Please enter your Password")
                pass.length < 6 -> toast("Password must be at least 6 characters")
                else -> {
                    // Secure Firebase Authentication simulation
                    prefs.edit()
                        .putBoolean("logged_in", true)
                        .putString("email", user)
                        .putString("role", currentRole)
                        .apply()
                    toast("Login Successful!")
                    showHome()
                }
            }
        })

        val footer = LinearLayout(this).vertical().center()
        footer.addView(textButton("Forgot Password?") { showForgotPasswordDialog() })
        footer.addView(textButton("New User? Sign Up Today") { showRegister(currentRole) })
        root.addView(footer)
        
        setContentView(wrap(root))
    }

    private fun showForgotPasswordDialog() {
        val inputField = input("Enter registered email/phone")
        AlertDialog.Builder(this)
            .setTitle("Forgot Password")
            .setMessage("We will send a reset link to your registered account.")
            .setView(inputField)
            .setPositiveButton("Reset") { _, _ ->
                if (inputField.text.isNotEmpty()) {
                    toast("Recovery link sent to ${inputField.text}")
                } else {
                    toast("Please enter your details")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showRegister(selectedRole: String) {
        currentRole = selectedRole
        currentScreen = "Register"
        val root = screen("Create Account", "Join the community for a healthier life.")
        val roleRow = LinearLayout(this).horizontal()
        roleRow.addView(choiceButton("Buyer", currentRole == "Buyer") { showRegister("Buyer") }, weightParams())
        roleRow.addView(choiceButton("Seller / Farmer", currentRole == "Seller") { showRegister("Seller") }, weightParams())
        root.addView(roleRow)

        val name = input("Full Name")
        val email = input("Email ID")
        val phone = input("Phone Number")
        val loc = input("Address / Location")
        val pass = input("Password", true)
        
        root.addView(name); root.addView(email); root.addView(phone); root.addView(loc); root.addView(pass)
        
        root.addView(primaryButton("Sign Up") {
            if (name.text.isEmpty() || email.text.isEmpty() || pass.text.length < 6) {
                toast("Please fill all required fields correctly")
            } else {
                prefs.edit().putBoolean("logged_in", true)
                    .putString("name", name.text.toString())
                    .putString("email", email.text.toString())
                    .putString("phone", phone.text.toString())
                    .putString("location", loc.text.toString())
                    .putString("role", currentRole)
                    .apply()
                toast("Registration Successful!")
                showHome()
            }
        })
        root.addView(textButton("Already have an account? Login") { showLogin() })
        setContentView(wrap(root))
    }

    private fun showHome() {
        currentScreen = "Home"
        val root = screen("Home Hub", "Smart dashboard for ${currentRole}s")
        
        val header = LinearLayout(this).horizontal().apply { 
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, 0, dp(15))
        }
        header.addView(TextView(this).apply { text = "🌾"; textSize = 32f })
        header.addView(space(10))
        header.addView(title("Siri-Dhanya Hub", forest, 24), weightParams())
        
        // User Profile Clickable Avatar
        val userAvatar = TextView(this).apply {
            val nameStr = prefs.getString("name", "U") ?: "U"
            text = if (nameStr.isNotEmpty()) nameStr.first().toString().uppercase() else "U"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = rounded(leaf, dp(20))
            setOnClickListener { showProfile() }
        }
        header.addView(userAvatar, LinearLayout.LayoutParams(dp(40), dp(40)))
        root.addView(header, 0)

        val search = input("Search millets, recipes, farmers...")
        root.addView(search)
        root.addView(primaryButton("Search") { showExplore(search.text.toString()) })

        root.addView(sectionTitle("Today's AI Tips 🤖"))
        root.addView(card("AI Assistant", "Recipes, nutrition advice, and millet suggestions.") { showAIAssistant() })
        
        root.addView(sectionTitle("Quick Access 📈"))
        val row = LinearLayout(this).horizontal()
        row.addView(dashboardTile("Millet Prices", "Live market rates") { showPrices() }, tileParams(true))
        row.addView(dashboardTile("Recipes", "Healthy guides") { showRecipes() }, tileParams(false))
        root.addView(row)
        
        root.addView(sectionTitle("Millet Selection 🌾"))
        products.take(2).forEach { productCard(root, it) }
        
        root.addView(space(80)) // Bottom Nav padding
        setContentView(appLayout(root))
    }

    private fun showExplore(query: String = "") {
        currentScreen = "Explore"
        val root = screen("Explore Hub 🔍", "Discover featured products.")
        val search = input("Search millets...").apply { setText(query) }
        root.addView(search)
        root.addView(primaryButton("Find") { showExplore(search.text.toString()) })
        
        root.addView(sectionTitle("Trending Items"))
        products.filter { query.isBlank() || it.name.contains(query, true) }
            .forEach { productCard(root, it) }
        
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun showProfile() {
        currentScreen = "Profile"
        val name = prefs.getString("name", "Explorer User") ?: "Explorer User"
        val email = prefs.getString("email", "user@siridhanya.app") ?: "user@siridhanya.app"
        val phone = prefs.getString("phone", "Not added") ?: "Not added"
        val loc = prefs.getString("location", "Not set") ?: "Not set"
        val type = prefs.getString("role", currentRole) ?: currentRole
        
        val root = screen("Your Profile 👤", "Complete account information and settings.")
        
        root.addView(profileAvatar())
        
        root.addView(sectionTitle("📋 Profile Information"))
        val infoCard = cardContainer().apply {
            setPadding(dp(20), dp(15), dp(20), dp(15))
        }
        infoCard.addView(profileInfoItem("👤 Full Name", name))
        infoCard.addView(profileInfoItem("📧 Email ID", email))
        infoCard.addView(profileInfoItem("📱 Phone Number", phone))
        infoCard.addView(profileInfoItem("📍 Address / Location", loc))
        infoCard.addView(profileInfoItem("🛒 Account Type", type))
        root.addView(infoCard)

        root.addView(sectionTitle("⚙️ Profile Features"))
        root.addView(card("✏️ Edit Profile Option", "Update your basic information") { showEditProfile() })
        root.addView(card("🔒 Change Password", "Update your account security") { showChangePassword() })
        root.addView(card("📦 Order History", "View your past millet purchases") { showOrders() })
        root.addView(card("❤️ Saved / Favorite Products", "Manage your favorite items") { showSavedItems() })
        
        root.addView(space(24))
        root.addView(secondaryButton("🚪 Logout Option") {
            AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to exit?")
                .setPositiveButton("Logout") { _, _ ->
                    prefs.edit().putBoolean("logged_in", false).apply()
                    showLogin()
                }
                .setNegativeButton("Cancel", null)
                .show()
        })
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun profileInfoItem(tag: String, value: String): TextView = TextView(this).apply {
        text = "$tag: $value"
        textSize = 16f
        setTextColor(ink)
        setPadding(0, dp(8), 0, dp(8))
    }

    private fun showEditProfile() {
        val root = screen("Edit Profile", "Update your details.")
        val n = input("Full Name").apply { setText(prefs.getString("name", "")) }
        val p = input("Phone Number").apply { setText(prefs.getString("phone", "")) }
        val l = input("Location").apply { setText(prefs.getString("location", "")) }
        root.addView(n); root.addView(p); root.addView(l)
        root.addView(primaryButton("Save Changes") {
            prefs.edit().putString("name", n.text.toString()).putString("phone", p.text.toString()).putString("location", l.text.toString()).apply()
            toast("Profile updated successfully")
            showProfile()
        })
        setContentView(appLayout(root))
    }

    private fun showChangePassword() {
        val root = screen("Change Password", "Secure your access.")
        val old = input("Old Password", true)
        val new = input("New Password", true)
        root.addView(old); root.addView(new)
        root.addView(primaryButton("Update Password") {
            toast("Password changed successfully")
            showProfile()
        })
        setContentView(appLayout(root))
    }

    private fun showSavedItems() {
        currentScreen = "Favorites"
        val root = screen("Favorites ❤️", "Your saved products.")
        val favs = products.filter { favoriteProducts.contains(it.id) }
        if (favs.isEmpty()) {
            root.addView(label("No favorites yet.", muted, 14))
        } else {
            favs.forEach { productCard(root, it) }
        }
        root.addView(primaryButton("Back to Profile") { showProfile() })
        setContentView(appLayout(root))
    }

    private fun showOrders() {
        currentScreen = "Orders"
        val root = screen("My Orders 📦", "Track your purchases.")
        ordersList.forEach { root.addView(card(it.product, "${it.date} • ${it.total}\nStatus: ${it.status}")) }
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun showPrices() {
        currentScreen = "Prices"
        val root = screen("Millet Prices 📈", "Live market rates.")
        prices.forEach { price ->
            root.addView(card("${price.name} - ${price.location}", "Rs. ${price.price}/kg · ${price.note}"))
        }
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun showRecipes() {
        currentScreen = "Recipes"
        val root = screen("Millet Recipes 🍲", "Healthy cooking made simple.")
        recipesList.forEach { recipeCard(root, it) }
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun productCard(root: LinearLayout, p: Product) {
        val container = cardContainer()
        val row = LinearLayout(this).horizontal().apply { gravity = Gravity.CENTER_VERTICAL }
        val img = TextView(this).apply { text = p.imageEmoji; textSize = 42f; setPadding(0, 0, dp(15), 0) }
        row.addView(img)
        val info = LinearLayout(this).vertical()
        info.addView(cardTitle(p.name))
        info.addView(label(p.farmer, muted, 13))
        info.addView(label(p.price, leaf, 15).apply { setTypeface(null, Typeface.BOLD) })
        row.addView(info)
        container.addView(row)
        container.setOnClickListener { showProductDetail(p) }
        root.addView(container)
    }

    private fun recipeCard(root: LinearLayout, r: Recipe) {
        val container = cardContainer()
        val row = LinearLayout(this).horizontal().apply { gravity = Gravity.CENTER_VERTICAL }
        val img = TextView(this).apply { text = r.imageEmoji; textSize = 42f; setPadding(0, 0, dp(15), 0) }
        row.addView(img)
        val info = LinearLayout(this).vertical()
        info.addView(cardTitle(r.name))
        info.addView(label(r.millet, muted, 13))
        row.addView(info)
        container.addView(row)
        container.setOnClickListener { showRecipeDetail(r) }
        root.addView(container)
    }

    private fun showProductDetail(p: Product) {
        currentScreen = "ProductDetail"
        val root = screen(p.name, "Seller & Product Details")
        root.addView(TextView(this).apply { text = p.imageEmoji; textSize = 80f; gravity = Gravity.CENTER })
        root.addView(sectionTitle("Product Description"))
        root.addView(label(p.description, ink, 16))
        root.addView(sectionTitle("Health Benefits"))
        root.addView(label(p.healthBenefits, leaf, 16))
        root.addView(sectionTitle("Seller Info"))
        root.addView(label("Farmer: ${p.farmer}\nLocation: ${p.location}", ink, 15))
        root.addView(primaryButton("📞 Call to Order") { startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${p.phone}"))) })
        root.addView(secondaryButton("Back") { showHome() })
        setContentView(appLayout(root))
    }

    private fun showRecipeDetail(r: Recipe) {
        currentScreen = "RecipeDetail"
        val root = screen(r.name, r.millet)
        root.addView(TextView(this).apply { text = r.imageEmoji; textSize = 80f; gravity = Gravity.CENTER })
        root.addView(sectionTitle("Health Benefits"))
        root.addView(label(r.healthBenefits, leaf, 16))
        root.addView(sectionTitle("Cooking Steps"))
        r.steps.forEach { root.addView(bullet(it)) }
        root.addView(primaryButton("Back to Recipes") { showRecipes() })
        setContentView(appLayout(root))
    }

    private fun showAIAssistant() {
        currentScreen = "AI"
        val root = screen("AI Assistant 🤖", "How can I help you today?")
        val chat = LinearLayout(this).vertical().apply { setPadding(0, dp(10), 0, dp(10)) }
        root.addView(chat)
        val qInput = input("Ask anything about millets...")
        root.addView(qInput)
        root.addView(primaryButton("Ask AI") {
            val q = qInput.text.toString()
            if (q.isNotEmpty()) {
                chat.addView(label("You: $q", ink, 14))
                chat.addView(label("AI: ${getAIResponse(q)}", leaf, 14).apply { setTypeface(null, Typeface.BOLD) })
                qInput.setText("")
            }
        })
        root.addView(space(80))
        setContentView(appLayout(root))
    }

    private fun getAIResponse(q: String): String {
        val lq = q.lowercase()
        return when {
            lq.contains("ragi") -> "Ragi is high in calcium. Excellent for bones and kids!"
            lq.contains("weight") -> "Little Millet and Brown Top Millet are highly effective for weight loss."
            else -> "Millets are nutrient-dense superfoods. Ask me about specific grains!"
        }
    }

    // UI Helper Methods
    private fun appLayout(content: LinearLayout): View {
        val frame = FrameLayout(this)
        frame.addView(wrap(content))
        val bar = LinearLayout(this).horizontal().apply {
            setBackgroundColor(Color.WHITE); elevation = dp(12).toFloat()
            setPadding(0, dp(10), 0, dp(10)); gravity = Gravity.CENTER
        }
        bar.addView(navItem("🏠", "Home", currentScreen == "Home") { showHome() }, weightParams())
        bar.addView(navItem("🔍", "Explore", currentScreen == "Explore") { showExplore() }, weightParams())
        bar.addView(navItem("🍲", "Recipes", currentScreen == "Recipes") { showRecipes() }, weightParams())
        bar.addView(navItem("👤", "Profile", currentScreen == "Profile") { showProfile() }, weightParams())
        frame.addView(bar, FrameLayout.LayoutParams(match(), ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.BOTTOM))
        return frame
    }

    private fun navItem(icon: String, label: String, active: Boolean, action: () -> Unit) = LinearLayout(this).vertical().center().apply {
        setOnClickListener { action() }
        addView(TextView(this@MainActivity).apply { text = icon; textSize = 22f })
        addView(TextView(this@MainActivity).apply { text = label; textSize = 10f; setTextColor(if (active) leaf else muted) })
    }

    private fun profileAvatar(): View {
        val container = FrameLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(dp(110), dp(110)).apply { gravity = Gravity.CENTER_HORIZONTAL; setMargins(0, dp(20), 0, dp(20)) }
        }
        val uriStr = prefs.getString("profile_image_uri", null)
        val view: View = if (uriStr != null) {
            ImageView(this).apply { setImageURI(Uri.parse(uriStr)); scaleType = ImageView.ScaleType.CENTER_CROP; background = rounded(Color.LTGRAY, dp(55)); clipToOutline = true }
        } else {
            val nameStr = prefs.getString("name", "U") ?: "U"
            val initial = if (nameStr.isNotEmpty()) nameStr.first().toString().uppercase() else "U"
            TextView(this).apply { text = initial; textSize = 36f; gravity = Gravity.CENTER; setTextColor(Color.WHITE); background = rounded(leaf, dp(55)) }
        }
        container.addView(view, FrameLayout.LayoutParams(match(), match()))
        val overlay = TextView(this).apply { text = "📷"; textSize = 14f; gravity = Gravity.CENTER; background = rounded(gold, dp(15)) }
        container.addView(overlay, FrameLayout.LayoutParams(dp(30), dp(30), Gravity.BOTTOM or Gravity.END))
        container.setOnClickListener { 
            AlertDialog.Builder(this).setTitle("Profile Photo").setItems(arrayOf("🖼️ Change Photo")) { _, _ -> pickImage() }.show() 
        }
        return container
    }

    private fun pickImage() { startActivityForResult(Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 1001) }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == RESULT_OK) {
            data?.data?.let { uri -> prefs.edit().putString("profile_image_uri", uri.toString()).apply(); showProfile() }
        }
    }

    // Standard Layout Helpers
    private fun screen(title: String, subtitle: String): LinearLayout = LinearLayout(this).vertical().apply { setPadding(dp(20), dp(20), dp(20), dp(20)); setBackgroundColor(cream); addView(title(title, forest, 28)); addView(label(subtitle, muted, 15)); addView(space(16)) }
    private fun wrap(content: LinearLayout): ScrollView = ScrollView(this).apply { setBackgroundColor(cream); addView(content) }
    private fun card(title: String, body: String, action: () -> Unit = {}): LinearLayout = cardContainer().apply { addView(cardTitle(title)); addView(label(body, muted, 14)); setOnClickListener { action() } }
    private fun cardContainer(): LinearLayout = LinearLayout(this).vertical().apply { setPadding(dp(16), dp(14), dp(16), dp(14)); background = rounded(panel, dp(12), Color.LTGRAY, 1); val params = LinearLayout.LayoutParams(match(), ViewGroup.LayoutParams.WRAP_CONTENT); params.setMargins(0, dp(8), 0, dp(8)); layoutParams = params }
    private fun primaryButton(text: String, action: () -> Unit): Button = Button(this).apply { this.text = text; background = rounded(leaf, dp(8)); setTextColor(Color.WHITE); setOnClickListener { action() }; layoutParams = LinearLayout.LayoutParams(match(), dp(50)).apply { setMargins(0, dp(10), 0, dp(10)) } }
    private fun secondaryButton(text: String, action: () -> Unit): Button = Button(this).apply { this.text = text; background = rounded(Color.TRANSPARENT, dp(8), leaf, 1); setTextColor(leaf); setOnClickListener { action() }; layoutParams = LinearLayout.LayoutParams(match(), dp(50)).apply { setMargins(0, dp(10), 0, dp(10)) } }
    private fun choiceButton(text: String, selected: Boolean, action: () -> Unit): Button = Button(this).apply { this.text = text; background = rounded(if (selected) leaf else Color.TRANSPARENT, dp(20), leaf, 1); setTextColor(if (selected) Color.WHITE else leaf); setOnClickListener { action() }; val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40)); params.setMargins(0, 0, dp(8), 0); layoutParams = params }
    private fun chip(text: String, action: () -> Unit = {}): TextView = TextView(this).apply { this.text = text; setPadding(dp(14), dp(8), dp(14), dp(8)); background = rounded(Color.rgb(230, 245, 230), dp(18), leaf, 1); setTextColor(leaf); setOnClickListener { action() }; val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT); params.setMargins(0, dp(5), dp(10), dp(5)); layoutParams = params }
    private fun textButton(text: String, action: () -> Unit): TextView = TextView(this).apply { this.text = text; setTextColor(leaf); setPadding(0, dp(15), 0, dp(15)); gravity = Gravity.CENTER; setOnClickListener { action() } }
    private fun input(hint: String, password: Boolean = false): EditText = EditText(this).apply { this.hint = hint; if (password) inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD; background = rounded(Color.WHITE, dp(8), Color.LTGRAY, 1); setPadding(dp(14), dp(14), dp(14), dp(14)); val params = LinearLayout.LayoutParams(match(), dp(54)); params.setMargins(0, dp(10), 0, dp(10)); layoutParams = params }
    private fun title(text: String, color: Int, size: Int): TextView = TextView(this).apply { this.text = text; textSize = size.toFloat(); setTextColor(color); setTypeface(null, Typeface.BOLD) }
    private fun sectionTitle(text: String): TextView = title(text, forest, 20).apply { setPadding(0, dp(20), 0, dp(10)) }
    private fun cardTitle(text: String): TextView = title(text, forest, 18)
    private fun label(text: String, color: Int, size: Int): TextView = TextView(this).apply { this.text = text; textSize = size.toFloat(); setTextColor(color) }
    private fun bullet(text: String): TextView = label("• $text", ink, 14).apply { setPadding(dp(10), dp(5), 0, dp(5)) }
    private fun trendIcon(t: String) = if (t == "up") "📈" else if (t == "down") "📉" else "➡️"
    private fun space(h: Int) = Space(this).apply { layoutParams = LinearLayout.LayoutParams(1, dp(h)) }
    private fun weightParams() = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
    private fun dashboardTile(title: String, body: String, action: () -> Unit): TextView = TextView(this).apply { text = "$title\n$body"; textSize = 14f; setTextColor(ink); setPadding(dp(14), dp(14), dp(14), dp(14)); background = rounded(panel, dp(12), gold, 1); minHeight = dp(100); setOnClickListener { action() } }
    private fun tileParams(margin: Boolean) = LinearLayout.LayoutParams(0, dp(100), 1f).apply { if (margin) setMarginEnd(dp(8)) }
    private fun match() = ViewGroup.LayoutParams.MATCH_PARENT
    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
    private fun toast(m: String) = Toast.makeText(this, m, Toast.LENGTH_SHORT).show()
    private fun rounded(color: Int, radius: Int, strokeColor: Int? = null, strokeWidth: Int = 0): GradientDrawable = GradientDrawable().apply { setColor(color); cornerRadius = radius.toFloat(); if (strokeColor != null) setStroke(strokeWidth, strokeColor) }
    private fun LinearLayout.vertical() = apply { orientation = LinearLayout.VERTICAL }
    private fun LinearLayout.horizontal() = apply { orientation = LinearLayout.HORIZONTAL }
    private fun LinearLayout.center() = apply { gravity = Gravity.CENTER }
    private fun TextView.centerText() = apply { gravity = Gravity.CENTER }
    private fun hScroll(v: View) = HorizontalScrollView(this).apply { addView(v); isHorizontalScrollBarEnabled = false }
    private fun logoBox(): View = LinearLayout(this).horizontal().apply { gravity = Gravity.CENTER; setPadding(0, dp(20), 0, dp(20)); addView(TextView(this@MainActivity).apply { text = "🌾"; textSize = 60f }) }
}
