package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Book> bookList;
    private ViewPager2 viewPagerSlideshow;
    private LinearLayout layoutIndicators;
    private Handler sliderHandler = new Handler(Looper.getMainLooper());
    private Runnable sliderRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        View scrollView = findViewById(R.id.nestedScrollView);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
                return insets;
            });
        }

        if (bottomNav != null) {
            ViewCompat.setOnApplyWindowInsetsListener(bottomNav, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), systemBars.bottom);
                
                if (scrollView != null) {
                    // Update scroll view padding to account for both bottom nav and system bar
                    int basePadding = (int) (80 * getResources().getDisplayMetrics().density);
                    scrollView.setPadding(
                        scrollView.getPaddingLeft(),
                        scrollView.getPaddingTop(),
                        scrollView.getPaddingRight(),
                        basePadding + systemBars.bottom
                    );
                }
                return insets;
            });
        }

        bookList = getBookData();
        setupSlideshow();

        ImageView welcomeImg = findViewById(R.id.welcomeImage);
        if (welcomeImg != null) {
            welcomeImg.setImageResource(R.drawable.logo);
        }

        MaterialButton btnExplore = findViewById(R.id.btnExploreBooks);
        if (btnExplore != null) {
            btnExplore.setIconResource(R.drawable.logo);
            btnExplore.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                startActivity(intent);
            });
        }
        
        setupClickListeners();
        setupFeaturedBooks();
        setupCategories();
        setupRecommendedBooks();
        setupBottomNavigation();
    }

    private void setupClickListeners() {
        TextView tvViewAllFeatured = findViewById(R.id.tvViewAllFeatured);
        if (tvViewAllFeatured != null) {
            tvViewAllFeatured.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CategoryActivity.class)));
        }

        TextView tvSeeAllContinue = findViewById(R.id.tvSeeAllContinue);
        if (tvSeeAllContinue != null) {
            tvSeeAllContinue.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CategoryActivity.class)));
        }

        TextView tvViewAllRecommended = findViewById(R.id.tvViewAllRecommended);
        if (tvViewAllRecommended != null) {
            tvViewAllRecommended.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CategoryActivity.class)));
        }

        MaterialButton btnContinueReading = findViewById(R.id.btnContinueReading);
        if (btnContinueReading != null) {
            btnContinueReading.setOnClickListener(v -> {
                for (Book book : bookList) {
                    if (book.getTitle().equals("The Alchemist")) {
                        Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
                        intent.putExtra("book", book);
                        startActivity(intent);
                        break;
                    }
                }
            });
        }
    }

    private void setupSlideshow() {
        viewPagerSlideshow = findViewById(R.id.viewPagerSlideshow);
        layoutIndicators = findViewById(R.id.layoutIndicators);

        if (viewPagerSlideshow == null) return;

        List<BannerAdapter.BannerItem> bannerItems = new ArrayList<>();
        bannerItems.add(new BannerAdapter.BannerItem("New Arrivals", "Discover the latest books added this week.", R.drawable.pic18));
        bannerItems.add(new BannerAdapter.BannerItem("Best Sellers", "Check out what everyone is reading right now.", R.drawable.pic19));
        bannerItems.add(new BannerAdapter.BannerItem("Special Offers", "Get up to 50% off on selected education books.", R.drawable.pic14));
        bannerItems.add(new BannerAdapter.BannerItem("Science Fiction", "Explore worlds beyond imagination.", R.drawable.pic16));
        bannerItems.add(new BannerAdapter.BannerItem("Tech Mastery", "Learn the latest programming frameworks.", R.drawable.pic1));
        bannerItems.add(new BannerAdapter.BannerItem("Classic Literature", "Timeless stories that shaped the world.", R.drawable.pic12));
        bannerItems.add(new BannerAdapter.BannerItem("Business Growth", "Strategies from top entrepreneurs.", R.drawable.pic5));
        bannerItems.add(new BannerAdapter.BannerItem("History Revealed", "Deep dive into ancient civilizations.", R.drawable.pic13));
        bannerItems.add(new BannerAdapter.BannerItem("Epic Journeys", "Start your next adventure today.", R.drawable.pic15));
        bannerItems.add(new BannerAdapter.BannerItem("Programming Gems", "Master the art of clean code.", R.drawable.pic2));

        BannerAdapter bannerAdapter = new BannerAdapter(bannerItems, item -> {
            Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
            startActivity(intent);
        });
        viewPagerSlideshow.setAdapter(bannerAdapter);

        setupIndicators(bannerItems.size());
        setCurrentIndicator(0);

        viewPagerSlideshow.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentIndicator(position);
                sliderHandler.removeCallbacks(sliderRunnable);
                sliderHandler.postDelayed(sliderRunnable, 3000);
            }
        });

        sliderRunnable = new Runnable() {
            @Override
            public void run() {
                int currentItem = viewPagerSlideshow.getCurrentItem();
                int nextItem = (currentItem + 1) % bannerItems.size();
                viewPagerSlideshow.setCurrentItem(nextItem, true);
            }
        };
    }

    private void setupIndicators(int count) {
        if (layoutIndicators == null) return;
        layoutIndicators.removeAllViews();
        ImageView[] indicators = new ImageView[count];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(8, 0, 8, 0);
        for (int i = 0; i < count; i++) {
            indicators[i] = new ImageView(getApplicationContext());
            indicators[i].setImageDrawable(ContextCompat.getDrawable(
                    getApplicationContext(),
                    R.drawable.indicator_inactive
            ));
            indicators[i].setLayoutParams(layoutParams);
            layoutIndicators.addView(indicators[i]);
        }
    }

    private void setCurrentIndicator(int index) {
        if (layoutIndicators == null) return;
        int childCount = layoutIndicators.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) layoutIndicators.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(ContextCompat.getDrawable(
                        getApplicationContext(),
                        R.drawable.indicator_active
                ));
            } else {
                imageView.setImageDrawable(ContextCompat.getDrawable(
                        getApplicationContext(),
                        R.drawable.indicator_inactive
                ));
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }

    private void setupFeaturedBooks() {
        RecyclerView rvFeatured = findViewById(R.id.rvFeatured);
        if (rvFeatured != null) {
            rvFeatured.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            List<Book> featuredList = new ArrayList<>();
            int limit = Math.min(bookList.size(), 4);
            for (int i = 0; i < limit; i++) {
                featuredList.add(bookList.get(i));
            }
            BookHorizontalAdapter adapter = new BookHorizontalAdapter(this, featuredList, true, book -> {
                Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            });
            rvFeatured.setAdapter(adapter);
        }
    }

    private void setupCategories() {
        GridLayout gridCategories = findViewById(R.id.gridCategories);
        if (gridCategories != null) {
            String[] labels = {"Fiction", "Science", "Programming", "History", "Business", "Technology", "Romance", "Education"};
            int[] fallbackIcons = {R.drawable.pic1, R.drawable.pic2, R.drawable.pic3, R.drawable.pic4, R.drawable.pic5, R.drawable.pic6, R.drawable.pic7, R.drawable.pic8};

            LayoutInflater inflater = LayoutInflater.from(this);
            gridCategories.removeAllViews();
            for (int i = 0; i < labels.length; i++) {
                View categoryView = inflater.inflate(R.layout.item_category, gridCategories, false);
                TextView label = categoryView.findViewById(R.id.categoryLabel);
                ImageView icon = categoryView.findViewById(R.id.categoryIcon);
                label.setText(labels[i]);
                
                String resName = "cat_" + (i + 1);
                int resId = getResources().getIdentifier(resName, "drawable", getPackageName());
                if (resId != 0) {
                    icon.setImageResource(resId);
                } else {
                    icon.setImageResource(fallbackIcons[i]);
                }
                
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                params.width = 0;
                params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
                params.setMargins(8, 8, 8, 8);
                categoryView.setLayoutParams(params);
                
                final String categoryName = labels[i];
                categoryView.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                    intent.putExtra("category", categoryName);
                    startActivity(intent);
                });
                gridCategories.addView(categoryView);
            }
        }
    }

    private void setupRecommendedBooks() {
        RecyclerView rvRecommended = findViewById(R.id.rvRecommended);
        if (rvRecommended != null) {
            rvRecommended.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            List<Book> recommendedList = new ArrayList<>();
            if (bookList.size() > 4) {
                for (int i = 4; i < bookList.size(); i++) {
                    recommendedList.add(bookList.get(i));
                }
            } else if (bookList.size() > 0) {
                recommendedList.addAll(bookList);
            }
            BookHorizontalAdapter adapter = new BookHorizontalAdapter(this, recommendedList, false, book -> {
                Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            });
            rvRecommended.setAdapter(adapter);
        }
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    return true;
                } else if (itemId == R.id.nav_categories) {
                    startActivity(new Intent(this, CategoryActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_cart) {
                    startActivity(new Intent(this, CartActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(this, ProfileActivity.class));
                    finish();
                    return true;
                }
                return false;
            });
        }
    }

    public static List<Book> getBookData() {
        List<Book> list = new ArrayList<>();
        list.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction", "The story of the wealthy Jay Gatsby and his unrequited love for Daisy Buchanan.", R.drawable.pic9, 4.8, 1200));
        list.add(new Book("1984", "George Orwell", "Fiction", "A dystopian social science fiction novel and cautionary tale about totalitarianism.", R.drawable.pic10, 4.7, 1000));
        list.add(new Book("The Alchemist", "Paulo Coelho", "Fiction", "A fable about following your dream, telling the story of an Andalusian shepherd boy.", R.drawable.pic11, 4.6, 950));
        list.add(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction", "A novel about the roots of human behavior—to innocence and experience, kindness and cruelty.", R.drawable.pic12, 4.9, 1300));
        list.add(new Book("The Last Ember", "Daniel Roth", "History", "A former archaeologist is pulled into a deadly conspiracy involving an ancient artifact.", R.drawable.pic13, 4.5, 1400));
        list.add(new Book("Atomic Habits", "James Clear", "Education", "An easy and proven way to build good habits and break bad ones.", R.drawable.pic14, 4.8, 1500));
        list.add(new Book("The Hobbit", "J.R.R. Tolkien", "Fiction", "The adventure of Bilbo Baggins who is swept into an epic quest to reclaim the lost Dwarf Kingdom.", R.drawable.pic15, 4.7, 1100));
        list.add(new Book("Sapiens", "Yuval Noah Harari", "Science", "Explores the history of humankind from the Evolution of Archaic Human Species in the Stone Age.", R.drawable.pic16, 4.6, 1800));
        list.add(new Book("Deep Work", "Cal Newport", "Business", "Rules for focused success in a distracted world.", R.drawable.pic17, 4.7, 1600));
        list.add(new Book("Clean Code", "Robert C. Martin", "Programming", "A Handbook of Agile Software Craftsmanship.", R.drawable.pic1, 4.8, 2500));
        list.add(new Book("Design Patterns", "Erich Gamma", "Programming", "Elements of Reusable Object-Oriented Software.", R.drawable.pic2, 4.9, 3200));
        list.add(new Book("Space Exploration", "Carl Sagan", "Science", "Understanding our place in the cosmos.", R.drawable.pic3, 4.7, 1700));
        list.add(new Book("Tech Trends", "Kevin Kelly", "Technology", "What technology wants and where it is going.", R.drawable.pic4, 4.5, 1450));
        list.add(new Book("Startup Way", "Eric Ries", "Business", "How modern companies use entrepreneurial management to transform culture.", R.drawable.pic5, 4.6, 1900));
        list.add(new Book("AI Futures", "Nick Bostrom", "Technology", "Paths, Dangers, Strategies of Superintelligence.", R.drawable.pic6, 4.4, 2100));
        list.add(new Book("Modern Romance", "Aziz Ansari", "Romance", "An investigation into the changing landscape of modern love.", R.drawable.pic7, 4.3, 1150));
        list.add(new Book("Learning How to Learn", "Barbara Oakley", "Education", "Powerful mental tools to help you master tough subjects.", R.drawable.pic8, 4.9, 900));
        return list;
    }
}
