package com.example.soccermanagement.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.soccermanagement.R;
import com.example.soccermanagement.adapter.TextAdapter;
import com.example.soccermanagement.data.DataProvider;
import com.example.soccermanagement.models.Match;

import java.util.ArrayList;
import java.util.List;

public class MatchesFragment extends Fragment{
    public MatchesFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerTeams);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        DataProvider provider = new DataProvider();
        List<Match> matches = provider.createSampleMatches();

        List<String> matchNames = new ArrayList<>();
        for (Match match : matches) {
            matchNames.add(match.getName() + " " + match.getScore());
        }
        TextAdapter adapter = new TextAdapter(matchNames);
        recyclerView.setAdapter(adapter);
    }
}
