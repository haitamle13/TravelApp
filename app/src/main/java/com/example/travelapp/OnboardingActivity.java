package com.example.travelapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private OnboardingAdapter onboardingAdapter;
    private LinearLayout indicatorsContainer;
    private MaterialButton btnNext, btnSkip;
    private ViewPager2 onboardingViewPager;
    private List<OnboardingItem> onboardingItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        indicatorsContainer = findViewById(R.id.indicatorsContainer);
        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);
        onboardingViewPager = findViewById(R.id.onboardingViewPager);

        setupOnboardingItems();

        onboardingAdapter = new OnboardingAdapter(onboardingItems);
        onboardingViewPager.setAdapter(onboardingAdapter);

        setupIndicators();
        setCurrentIndicator(0);

        onboardingViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentIndicator(position);

                // Mettre à jour le texte du bouton Suivant
                if (position == onboardingItems.size() - 1) {
                    btnNext.setText("Commencer");
                } else {
                    btnNext.setText("Suivant");
                }
            }
        });

        // Configurer les boutons
        btnNext.setOnClickListener(v -> {
            if (onboardingViewPager.getCurrentItem() + 1 < onboardingItems.size()) {
                onboardingViewPager.setCurrentItem(onboardingViewPager.getCurrentItem() + 1);
            } else {
                finishOnboarding();
            }
        });

        btnSkip.setOnClickListener(v -> finishOnboarding());
    }

    private void setupOnboardingItems() {
        onboardingItems = new ArrayList<>();

        OnboardingItem item1 = new OnboardingItem();
        item1.setImageResId(R.drawable.vacance1);
        item1.setTitle("Découvrez le monde");
        item1.setDescription("Explorez des destinations de rêve et créez des souvenirs inoubliables pour toute la vie.");

        OnboardingItem item2 = new OnboardingItem();
        item2.setImageResId(R.drawable.vacance2);
        item2.setTitle("Planifiez sans effort");
        item2.setDescription("Organisez votre voyage idéal avec notre application intuitive et nos recommandations personnalisées.");

        OnboardingItem item3 = new OnboardingItem();
        item3.setImageResId(R.drawable.vacance3);
        item3.setTitle("Vivez l'aventure");
        item3.setDescription("Profitez pleinement de chaque moment de votre voyage grâce à nos conseils d'initier et astuces locales.");

        onboardingItems.add(item1);
        onboardingItems.add(item2);
        onboardingItems.add(item3);
    }

    private void setupIndicators() {
        ImageView[] indicators = new ImageView[onboardingAdapter.getItemCount()];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(8, 0, 8, 0);

        for (int i = 0; i < indicators.length; i++) {
            indicators[i] = new ImageView(getApplicationContext());
            indicators[i].setImageDrawable(getDrawable(R.drawable.indicator_inactive));
            indicators[i].setLayoutParams(layoutParams);
            indicatorsContainer.addView(indicators[i]);
        }
    }

    private void setCurrentIndicator(int index) {
        int childCount = indicatorsContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) indicatorsContainer.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(getDrawable(R.drawable.indicator_active));
            } else {
                imageView.setImageDrawable(getDrawable(R.drawable.indicator_inactive));
            }
        }
    }

    private void finishOnboarding() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("isFirstTime", false);
        editor.apply();

        startActivity(new Intent(getApplicationContext(), LoginActivity.class));
        finish();
    }

    // Classe pour représenter un élément du tutoriel
    static class OnboardingItem {
        private int imageResId;
        private String title;
        private String description;

        public int getImageResId() {
            return imageResId;
        }

        public void setImageResId(int imageResId) {
            this.imageResId = imageResId;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }

    // Adaptateur pour le ViewPager
    class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder> {

        private List<OnboardingItem> onboardingItems;

        public OnboardingAdapter(List<OnboardingItem> onboardingItems) {
            this.onboardingItems = onboardingItems;
        }

        @NonNull
        @Override
        public OnboardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new OnboardingViewHolder(
                    getLayoutInflater().inflate(R.layout.item_onboarding_page, parent, false)
            );
        }

        @Override
        public void onBindViewHolder(@NonNull OnboardingViewHolder holder, int position) {
            holder.bind(onboardingItems.get(position));
        }

        @Override
        public int getItemCount() {
            return onboardingItems.size();
        }

        class OnboardingViewHolder extends RecyclerView.ViewHolder {
            private ImageView imageOnboarding;
            private TextView titleOnboarding;
            private TextView descriptionOnboarding;

            public OnboardingViewHolder(@NonNull View itemView) {
                super(itemView);
                imageOnboarding = itemView.findViewById(R.id.imageOnboarding);
                titleOnboarding = itemView.findViewById(R.id.titleOnboarding);
                descriptionOnboarding = itemView.findViewById(R.id.descriptionOnboarding);
            }

            void bind(OnboardingItem onboardingItem) {
                imageOnboarding.setImageResource(onboardingItem.getImageResId());
                titleOnboarding.setText(onboardingItem.getTitle());
                descriptionOnboarding.setText(onboardingItem.getDescription());
            }
        }
    }
}
