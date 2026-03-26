package com.example.soccermanagement;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.soccermanagement.fragments.MatchesFragment;
import com.example.soccermanagement.fragments.PlayersFragment;
import com.example.soccermanagement.fragments.TeamsFragment;

public class ViewPageAdapter extends FragmentStateAdapter{
    // output the fragment base on the position
    public ViewPageAdapter(@NonNull androidx.fragment.app.FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new TeamsFragment();
            case 1:
                return new PlayersFragment();
            case 2:
                return new MatchesFragment();
            default:
                return new TeamsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
