package com.example.p7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.app.AlertDialog;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class SimpleAdapter extends RecyclerView.Adapter<SimpleAdapter.ViewHolder> {
    ArrayList<String> list;
    DBHelper db;
    public SimpleAdapter(ArrayList<String> list, DBHelper db) {
        this.list = list;
        this.db = db;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv;
        Button btnUpdate, btnDelete;

        public ViewHolder(View v) {
            super(v);
            tv = v.findViewById(R.id.tvData);
            btnUpdate = v.findViewById(R.id.btnUpdate);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        String data = list.get(position);

        // Split correctly
        String[] parts = data.split(":");
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];

        holder.tv.setText(name);

        // DELETE
        holder.btnDelete.setOnClickListener(v -> {
            db.delete(id);
            list.remove(position);
            notifyDataSetChanged();
        });

        // UPDATE
        holder.btnUpdate.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
            builder.setTitle("Update Name");

            final EditText input = new EditText(v.getContext());
            input.setText(name); // correct existing name
            builder.setView(input);

            builder.setPositiveButton("Update", (dialog, which) -> {
                String newName = input.getText().toString();

                if (!newName.isEmpty()) {
                    db.update(id, newName);

                    list.set(position, id + ":" + newName);
                    notifyDataSetChanged();
                }
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();
        });
    }
    @Override
    public int getItemCount() {
        return list.size();
    }
}