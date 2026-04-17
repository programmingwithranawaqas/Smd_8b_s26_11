package com.example.smd_8b_s26_11;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;

import java.util.HashMap;
import java.util.Objects;

public class TeacherAdapter extends FirebaseRecyclerAdapter<Teacher, TeacherAdapter.TeacherViewHolder> {

    Context context;

    /**
     * Initialize a {@link RecyclerView.Adapter} that listens to a Firebase query. See
     * {@link FirebaseRecyclerOptions} for configuration options.
     *
     * @param options
     */
    public TeacherAdapter(@NonNull FirebaseRecyclerOptions<Teacher> options, Context context) {
        super(options);
        this.context = context;
    }

    @Override
    protected void onBindViewHolder(@NonNull TeacherViewHolder holder, int position, @NonNull Teacher model) {
        holder.tvTeacherName.setText(model.getName());
        holder.tvTeacherId.setText(String.valueOf(model.getId()));
        holder.tvCourseName.setText(model.getCourse());



        holder.btnDelete.setOnClickListener((v)->{

            int pos = holder.getBindingAdapterPosition();
            getRef(pos).removeValue().addOnSuccessListener(
                    new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                        }
                    }
            );
            Toast.makeText(context, "Record deleted", Toast.LENGTH_SHORT).show();
        });
        holder.btnEdit.setOnClickListener((v)->{
            model.setCourse("Nothing");
            HashMap<String, Object> data = new HashMap<>();
            data.put("course", model.getCourse());
            getRef(position).updateChildren(data)
                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
        });

    }

    @NonNull
    @Override
    public TeacherViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.single_teacher_item_design, parent, false);

        return new TeacherViewHolder(view);
    }

    public class TeacherViewHolder extends RecyclerView.ViewHolder
    {
        ImageButton btnEdit, btnDelete;
        TextView tvTeacherId, tvCourseName, tvTeacherName;
        public TeacherViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTeacherId = itemView.findViewById(R.id.tvTeacherId);
            tvCourseName = itemView.findViewById(R.id.tvCourseName);
            tvTeacherName = itemView.findViewById(R.id.tvTeacherName);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
