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
import com.example.soccermanagement.models.Team;

import java.util.ArrayList;
import java.util.List;

public class TeamsFragment extends Fragment{
    public TeamsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // get recyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerTeams);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        DataProvider provider = new DataProvider();

        // get sample from hardcoded data
        List<Team> teams = provider.createSampleTeams();

        List<String> teamNames = new ArrayList<>();
        for (Team team : teams) {
            teamNames.add(team.getName() + " " + team.getLeague());
        }
        TextAdapter adapter = new TextAdapter(teamNames);
        recyclerView.setAdapter(adapter);
    }
}
