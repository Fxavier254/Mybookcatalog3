package com.example.mybookcatalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookcatalog.ui.theme.*

@Composable
fun HomeScreen(books: List<Book>, onBookClick: (Book) -> Unit) {
    Scaffold(
        bottomBar = { BottomNavigationBar() },
        containerColor = Color.Black
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.Black),
            verticalArrangement = Arrangement.spacedBy(22.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp)
        ) {
            item { SlideshowSection() }
            item { WelcomeBanner() }
            
            item {
                SectionHeader("Featured Books")
                FeaturedBooksRow(books, onBookClick)
            }
            
            item {
                // Typo preserved from image: "Ceatgories"
                SectionHeader("Ceatgories", showViewAll = false)
                CategoriesGrid()
            }
            
            item {
                SectionHeader("Continue Reading", "See All")
                ContinueReadingCard()
            }
            
            item {
                SectionHeader("Recommended For You")
                RecommendedBooksRow(books)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, actionText: String = "View All", showViewAll: Boolean = true) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.sp, fontWeight = FontWeight.Bold),
            color = Color.White
        )
        if (showViewAll) {
            Text(
                text = actionText,
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp, fontWeight = FontWeight.Medium),
                color = GoldAccent
            )
        }
    }
}

@Composable
fun SlideshowSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(185.dp)
            .padding(horizontal = 18.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(CardBackground)
    ) {
        // Overlay gradient for dark aesthetic
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color.Black.copy(alpha = 0.9f), Color.Transparent),
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(22.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "New Arrivals",
                style = MaterialTheme.typography.headlineMedium.copy(fontFamily = FontFamily.Serif, fontSize = 26.sp),
                color = Color.White
            )
            Text(
                "Discover the latest books\nadded this week.",
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp, lineHeight = 18.sp, color = Color(0xFFC0C0C0))
            )
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                modifier = Modifier.height(34.dp)
            ) {
                Text("Explore Now", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
        
        // Indicators
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            repeat(5) { i ->
                Box(
                    modifier = Modifier
                        .size(if (i == 0) 10.dp else 8.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(if (i == 0) GoldAccent else Color.White.copy(alpha = 0.3f))
                )
            }
        }
    }
}

@Composable
fun WelcomeBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(CardBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
        ) {
            Text("Welcome to", color = GoldAccent, style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold))
            Text(
                "MyBookCatalog",
                style = MaterialTheme.typography.headlineMedium.copy(fontFamily = FontFamily.Serif, fontSize = 30.sp),
                color = Color.White
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                "Your digital library,\nalways with you.",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Color.White)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                "Discover, explore, and keep track of your\nfavorite books all in one place.\nStart your reading journey today.",
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, lineHeight = 16.sp, color = Color(0xFFB0B0B0))
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Icon(Icons.Default.Explore, contentDescription = null, tint = Color.Black, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Explore Books", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun FeaturedBooksRow(books: List<Book>, onBookClick: (Book) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(books) { book ->
            FeaturedBookCard(book, onBookClick)
        }
    }
}

@Composable
fun FeaturedBookCard(book: Book, onBookClick: (Book) -> Unit) {
    Card(
        modifier = Modifier
            .width(135.dp)
            .clickable { onBookClick(book) },
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(Color(0xFF2C2C2C))
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = book.getTitle(),
                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp, fontWeight = FontWeight.Bold),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = book.getAuthor(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, color = Color(0xFFAAAAAA)),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = StarYellow, modifier = Modifier.size(12.dp))
                    Text(" 4.8", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp), color = GoldAccent)
                }
                OutlinedButton(
                    onClick = { onBookClick(book) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp),
                    contentPadding = PaddingValues(0.dp),
                    border = ButtonDefaults.outlinedButtonBorder.copy(width = 0.5.dp, brush = Brush.linearGradient(listOf(Color(0xFF555555), Color(0xFF555555)))),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text("View Details", fontSize = 10.sp, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun CategoriesGrid() {
    val categories = listOf(
        "Fiction" to Icons.Default.MenuBook,
        "Science" to Icons.Default.Science,
        "Programming" to Icons.Default.Terminal,
        "History" to Icons.Default.AccountBalance,
        "Business" to Icons.Default.Work,
        "Technology" to Icons.Default.Devices,
        "Romance" to Icons.Default.Favorite,
        "Education" to Icons.Default.School
    )
    
    Column(modifier = Modifier.padding(horizontal = 18.dp)) {
        for (i in 0 until categories.size step 4) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (j in 0 until 4) {
                    val index = i + j
                    if (index < categories.size) {
                        CategoryItem(categories[index].first, categories[index].second, Modifier.weight(1f))
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun CategoryItem(label: String, icon: ImageVector, modifier: Modifier) {
    Surface(
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(8.dp),
        color = CardBackground
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(label, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ContinueReadingCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(45.dp, 65.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFF2C2C2C)))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("The Alchemist", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, fontSize = 14.sp), color = Color.White)
                Text("Paulo Coelho", style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp), color = Color(0xFFAAAAAA))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Reading Progress", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp), color = Color(0xFF999999))
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LinearProgressIndicator(
                        progress = { 0.65f },
                        modifier = Modifier.weight(1f).height(3.dp).clip(RoundedCornerShape(1.5.dp)),
                        color = GoldAccent,
                        trackColor = Color.White.copy(alpha = 0.1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("65%", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp), color = Color(0xFFAAAAAA))
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.width(95.dp).height(45.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                Text("Continue\nReading", fontSize = 9.sp, lineHeight = 11.sp, color = Color.Black, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.width(2.dp))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Black, modifier = Modifier.size(14.dp))
            }
        }
    }
}

@Composable
fun RecommendedBooksRow(books: List<Book>) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(books.reversed()) { book ->
            RecommendedBookCard(book)
        }
    }
}

@Composable
fun RecommendedBookCard(book: Book) {
    Card(
        modifier = Modifier
            .width(185.dp)
            .height(105.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(10.dp)) {
            Box(modifier = Modifier.size(52.dp, 82.dp).clip(RoundedCornerShape(6.dp)).background(Color(0xFF2C2C2C)))
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = book.getTitle(),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = book.getAuthor(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, color = Color(0xFFAAAAAA)),
                    maxLines = 1
                )
                Text(
                    text = book.getGenre().split(" / ")[0],
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, color = Color(0xFFAAAAAA))
                )
                Spacer(modifier = Modifier.weight(1f))
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = StarYellow, modifier = Modifier.size(12.dp))
                        Text(" 4.7", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp), color = GoldAccent)
                    }
                    Icon(Icons.Outlined.FavoriteBorder, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color.Black,
        tonalElevation = 0.dp,
        modifier = Modifier.height(64.dp)
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.size(24.dp)) },
            label = { Text("Home", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
            selected = true,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = GoldAccent,
                selectedTextColor = GoldAccent,
                unselectedIconColor = Color(0xFF666666),
                unselectedTextColor = Color(0xFF666666),
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.GridView, contentDescription = null, modifier = Modifier.size(24.dp)) },
            label = { Text("Categories", fontSize = 11.sp) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color(0xFF666666),
                unselectedTextColor = Color(0xFF666666)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(24.dp)) },
            label = { Text("Cart", fontSize = 11.sp) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color(0xFF666666),
                unselectedTextColor = Color(0xFF666666)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(24.dp)) },
            label = { Text("Profile", fontSize = 11.sp) },
            selected = false,
            onClick = { },
            colors = NavigationBarItemDefaults.colors(
                unselectedIconColor = Color(0xFF666666),
                unselectedTextColor = Color(0xFF666666)
            )
        )
    }
}
