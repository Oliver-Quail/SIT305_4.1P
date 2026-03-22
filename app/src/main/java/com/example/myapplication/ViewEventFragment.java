package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.room.Room;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.myapplication.data.EventDatabase;
import com.example.myapplication.data.entity.Event;


public class ViewEventFragment extends Fragment {

    public ViewEventFragment() {
        // Required empty public constructor
    }


    public static ViewEventFragment newInstance(String param1, String param2) {
        ViewEventFragment fragment = new ViewEventFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_view_event, container, false);

        EventDatabase db = Room.databaseBuilder(getActivity().getApplicationContext(), EventDatabase.class, "db-name").allowMainThreadQueries().build();

        int eventId = getArguments().getInt("ID");


        Event currentEvent = db.eventDAO().getEventById(eventId);

        TextView event_title = view.findViewById(R.id.event_title);
        TextView event_catergory = view.findViewById(R.id.event_catergory);
        TextView event_location = view.findViewById(R.id.event_location);
        TextView event_date_and_time = view.findViewById(R.id.event_date_and_time);

        event_title.setText(currentEvent.getEventName());
        event_catergory.setText(currentEvent.getCatergory());
        event_location.setText(currentEvent.getLocation());

        event_date_and_time.setText(String.valueOf(currentEvent.getHour()) + ":" + String.valueOf(currentEvent.getMinute()) + " " + String.valueOf(currentEvent.getDay()) + "/" + String.valueOf(currentEvent.getMonth()) + "/" + String.valueOf(currentEvent.getYear()));

        //Buttons

        Button modify_event_button = view.findViewById(R.id.modify_event_button);
        Button back_button = view.findViewById(R.id.back_button);

        back_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle fragmentBundle = new Bundle();
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.nav_events, fragmentBundle);
            }
        });

        modify_event_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle fragmentBundle = new Bundle();
                fragmentBundle.putInt("ID", eventId);
                NavController navController = Navigation.findNavController(view);
                navController.navigate(R.id.modify_event, fragmentBundle);
            }
        });






        return view;
    }
}