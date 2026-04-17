package com.example.smd_8b_s26_11;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth auth;
    FirebaseUser user;

    FirebaseDatabase fbDatabase;
    DatabaseReference dbReference;

    FloatingActionButton fabSignout, fabAdd;
//    TextView tvTeachers;
    RecyclerView rvTeachers;
    TeacherAdapter teacherAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        // loadDBWithoutRefresh();
        //loadDBWithRefresh();

        fabSignout.setOnClickListener((v)->{
            auth.signOut();
            startActivity(new Intent(MainActivity.this, Login.class));
            finish();
        });

        fabAdd.setOnClickListener((v)->{
            dummData();
        });

    }

//    private void loadDBWithoutRefresh()
//    {
//        dbReference.child("Teachers")
//                .addValueEventListener(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        StringBuilder sb = new StringBuilder();
//                        for (DataSnapshot ds : snapshot.getChildren())
//                        {
//                            sb.append("ID     : ").append(ds.child("id").getValue().toString()).append("\n");
//                            sb.append("NAME   : ").append(ds.child("name").getValue().toString()).append("\n");
//                            sb.append("COURSE : ").append(ds.child("course").getValue().toString()).append("\n\n");
//                        }
//                        tvTeachers.setText(sb.toString());
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });
//    }
//
//    private void loadDBWithRefresh()
//    {
//        dbReference.child("Teachers")
//                .addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        StringBuilder sb = new StringBuilder();
//                        for (DataSnapshot ds : snapshot.getChildren())
//                        {
//                            sb.append("ID     : ").append(ds.child("id").getValue().toString()).append("\n");
//                            sb.append("NAME   : ").append(ds.child("name").getValue().toString()).append("\n");
//                            sb.append("COURSE : ").append(ds.child("course").getValue().toString()).append("\n\n");
//                        }
//                        tvTeachers.setText(sb.toString());
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });
//
//    }

    private void dummData()
    {
        HashMap<String, Object> data = new HashMap<>();
        data.put("id", 121);
        data.put("name", "Hamza");
        data.put("course", "Nothing");

        dbReference.child("Teachers").push().setValue(data)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(MainActivity.this, "record added", Toast.LENGTH_SHORT).show();
                    }
                }).addOnFailureListener((e)->{
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void init()
    {
        auth = FirebaseAuth.getInstance();
        user = auth.getCurrentUser();

        fbDatabase = FirebaseDatabase.getInstance();
        dbReference = fbDatabase.getReference();

        fabAdd = findViewById(R.id.fabAdd);
        fabSignout = findViewById(R.id.fabLogout);
        rvTeachers = findViewById(R.id.rvTeachers);
        rvTeachers.setHasFixedSize(true);
        rvTeachers.setLayoutManager(new LinearLayoutManager(this));
        FirebaseRecyclerOptions<Teacher> options =
                new FirebaseRecyclerOptions.Builder<Teacher>()
                        .setQuery(dbReference.child("Teachers"), Teacher.class)
                        .build();
        teacherAdapter = new TeacherAdapter(options,this);
        rvTeachers.setAdapter(teacherAdapter);

        //tvTeachers = findViewById(R.id.tvTeachers);

        if(user == null)
        {
            startActivity(new Intent(MainActivity.this, Login.class));
            finish();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        teacherAdapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        teacherAdapter.stopListening();
    }
}