package com.example.myapplication;

import static com.google.android.material.snackbar.BaseTransientBottomBar.LENGTH_LONG;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.myapplication.data.EventDatabase;
import com.example.myapplication.data.entity.Event;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;


public class AddEventsFragment extends Fragment {

    String eventName = "";
    String eventCatergory = "";
    String location = "";
    int eventYear = 0;
    int eventMonth = 0;
    int eventDay = 0;
    int eventHour = 0;
    int eventMinute = -1;


    public AddEventsFragment() {
        // Required empty public constructor
    }
    public static AddEventsFragment newInstance(String param1, String param2) {
        AddEventsFragment fragment = new AddEventsFragment();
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
        View view = inflater.inflate(R.layout.fragment_add_events, container, false);

        EventDatabase db = Room.databaseBuilder(getActivity().getApplicationContext(), EventDatabase.class, "db-name").allowMainThreadQueries().build();

        TextView fragment_title= view.findViewById(R.id.fragment_title);

        Button time_date_button = view.findViewById(R.id.time_date_button);
        Button complete_button = view.findViewById(R.id.complete_button);
        Button back_button = view.findViewById(R.id.back_button);

        EditText event_name_input = view.findViewById(R.id.event_name_input);
        Spinner catergory_spinner = view.findViewById(R.id.spinner_catergory);
        EditText event_location_input = view.findViewById(R.id.event_location_input);
        Event event;
        int eventId = -1;
        try {
            eventId = getArguments().getInt("ID");
            final int finalTempId = eventId;
            event = db.eventDAO().getEventById(eventId);
            fragment_title.setText("Modify an event");

            back_button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle fragmentBundle = new Bundle();
                    fragmentBundle.putInt("ID", finalTempId);
                    NavController navController = Navigation.findNavController(view);
                    navController.navigate(R.id.view_event_fragment, fragmentBundle);

                }
            });

            eventYear = event.getYear();
            eventMonth = event.getMonth();
            eventDay = event.getDay();
            eventHour = event.getHour();
            eventMinute = event.getMinute();

            event_name_input.setText(event.getEventName());
            event_location_input.setText(event.getLocation());
            switch (event.getCatergory()) {
                case "Social":
                    catergory_spinner.setSelection(0);
                break;
                case "Work":
                    catergory_spinner.setSelection(1);
                break;
                case "Travel":
                    catergory_spinner.setSelection(2);
                break;
                case "Family":
                    catergory_spinner.setSelection(3);
                break;
            }


        } catch (Exception e) {
            Log.d("AddEventFragment", "No id provided");
        }

        final int eventIdCopy = eventId;



        time_date_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDateDialog();
            }
        });


        complete_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("bbbb", String.valueOf(eventYear));

                if(event_name_input.getText().isEmpty() || eventMinute == -1) {
                    Toast.makeText(requireContext(), "Missing Title or date", Toast.LENGTH_SHORT).show();
                    return;
                }

                LocalDate currentDate = LocalDate.now();

                if(eventYear <= currentDate.getYear() && eventMonth <= currentDate.getMonthValue() && eventDay < currentDate.getDayOfMonth()) {
                    Toast.makeText(requireContext(), "Invalid date", Toast.LENGTH_SHORT).show();
                    return;
                }
                Event newEvent = new Event();
                boolean update = false;

                try {
                    int eventIdCopy = getArguments().getInt("ID");
                    newEvent = db.eventDAO().getEventById(eventIdCopy);
                    update = true;

                } catch (Exception e) {

                }

                newEvent.setEventName(event_name_input.getText().toString());
                newEvent.setCatergory(catergory_spinner.getSelectedItem().toString());
                newEvent.setLocation(event_location_input.getText().toString());
                newEvent.setYear(eventYear);
                newEvent.setMonth(eventMonth);
                newEvent.setDay(eventDay);
                newEvent.setHour(eventHour);
                newEvent.setMinute(eventMinute);

                if(update) {
                    db.eventDAO().updateEvent(newEvent);
                    Toast.makeText(requireContext(), "Event modified", Toast.LENGTH_SHORT).show();
                    Bundle fragmentBundle = new Bundle();
                    fragmentBundle.putInt("ID", newEvent.id);
                    NavController navController = Navigation.findNavController(view);
                    navController.navigate(R.id.view_event_fragment, fragmentBundle);
                }
                else {
                    db.eventDAO().createEvent(newEvent);
                    Toast.makeText(requireContext(), "Event created", Toast.LENGTH_SHORT).show();
                }
            }
        });

        if(eventId != -1) {
            complete_button.setText("Update Event");
            back_button.setVisibility(View.VISIBLE);

        }

        return view;
    }

    private void openDateDialog() {
        DatePickerDialog dialog = new DatePickerDialog(requireContext(), new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int day) {
                eventYear = year;
                eventMonth = month;
                eventDay = day;
                Log.d("aaaa", String.valueOf(eventDay));
                openTimeDialog();

            }
        }, 2026, 2, 19);

        dialog.show();
    }

    private void openTimeDialog() {
        TimePickerDialog dialog = new TimePickerDialog(requireContext(), new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hour, int minute) {
                eventHour = hour;
                eventMinute = minute;
            }
        }, 0, 0, true);
        dialog.show();
    }

}