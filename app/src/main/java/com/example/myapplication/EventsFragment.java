package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.room.Room;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.data.EventDatabase;
import com.example.myapplication.data.entity.Event;

import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link EventsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class EventsFragment extends Fragment {


    public EventsFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment EventsFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static EventsFragment newInstance(String param1, String param2) {
        EventsFragment fragment = new EventsFragment();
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
        View view = inflater.inflate(R.layout.fragment_events, container, false);

        EventDatabase db = Room.databaseBuilder(getActivity().getApplicationContext(), EventDatabase.class, "db-name").allowMainThreadQueries().build();

        LinearLayout events_container = view.findViewById(R.id.events_container);

        List<Event> events = db.eventDAO().getAll();

        for(Event event : events) {
            LinearLayout linearLayout = new LinearLayout(getActivity());
            TextView eventName = new TextView(getActivity());
            Button deleteButton = new Button(getActivity());

            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ));



            deleteButton.setText("Delete");
            deleteButton.setBackgroundColor(getResources().getColor(R.color.red));



            deleteButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    db.eventDAO().deleteEvent(event);
                    linearLayout.setVisibility(View.GONE);
                    Toast.makeText(requireContext(), "Event deleted", Toast.LENGTH_SHORT).show();
                }
            });

            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   Bundle fragmentBundle = new Bundle();
                   NavController navController = Navigation.findNavController(view);
                   fragmentBundle.putInt("ID", event.id);
                   navController.navigate(R.id.view_event_action, fragmentBundle);
                }
            });

            eventName.setText(event.getEventName());
            linearLayout.addView(eventName);
            linearLayout.addView(deleteButton);
            events_container.addView(linearLayout);



        }



        return  view;
    }
}