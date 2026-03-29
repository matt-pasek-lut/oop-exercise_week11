package com.example.oop_exercise_week11;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.example.oop_exercise_week11.fragment.MatchesFragment;
import com.example.oop_exercise_week11.fragment.PlayersFragment;
import com.example.oop_exercise_week11.fragment.SoccerListFragment;
import com.example.oop_exercise_week11.fragment.TeamsFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import android.widget.PopupMenu;

public class MainActivity extends AppCompatActivity {

    private SectionsPagerAdapter pagerAdapter;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        EditText searchEditText = findViewById(R.id.search_edit_text);
        ImageButton sortButton = findViewById(R.id.btn_sort);

        pagerAdapter = new SectionsPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(pagerAdapter.getTitle(position))
        ).attach();

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                SoccerListFragment fragment = pagerAdapter.getFragment(viewPager.getCurrentItem());
                if (fragment != null) fragment.filter(s.toString());
            }
        });

        sortButton.setOnClickListener(v -> {
            SoccerListFragment fragment = pagerAdapter.getFragment(viewPager.getCurrentItem());
            if (fragment == null) return;

            PopupMenu popup = new PopupMenu(this, v);
            for (String option : fragment.getSortOptions()) {
                popup.getMenu().add(option);
            }
            popup.setOnMenuItemClickListener(item -> {
                fragment.sort(item.getTitle().toString());
                return true;
            });
            popup.show();
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                String query = searchEditText.getText().toString();
                SoccerListFragment fragment = pagerAdapter.getFragment(position);
                if (fragment != null) fragment.filter(query);
            }
        });
    }

    private static class SectionsPagerAdapter extends FragmentStateAdapter {
        private static final String[] TITLES = {"Teams", "Players", "Matches"};
        private final Fragment[] fragments = {
                new TeamsFragment(),
                new PlayersFragment(),
                new MatchesFragment()
        };

        SectionsPagerAdapter(FragmentActivity activity) {
            super(activity);
        }

        @Override
        public Fragment createFragment(int position) {
            return fragments[position];
        }

        @Override
        public int getItemCount() {
            return fragments.length;
        }

        String getTitle(int position) {
            return TITLES[position];
        }

        SoccerListFragment getFragment(int position) {
            Fragment f = fragments[position];
            return (f instanceof SoccerListFragment) ? (SoccerListFragment) f : null;
        }
    }
}
