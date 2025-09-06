package com.example.trip_buddy_eduv4886621;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MemoryAdapter extends BaseAdapter {
    
    private Context context;
    private List<Memory> memories;
    private LayoutInflater inflater;
    
    public MemoryAdapter(Context context, List<Memory> memories) {
        this.context = context;
        this.memories = memories;
        this.inflater = LayoutInflater.from(context);
    }
    
    @Override
    public int getCount() {
        return memories.size();
    }
    
    @Override
    public Object getItem(int position) {
        return memories.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return memories.get(position).getId();
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_memory, parent, false);
            holder = new ViewHolder();
            holder.titleTextView = convertView.findViewById(R.id.memory_title);
            holder.descriptionTextView = convertView.findViewById(R.id.memory_description);
            holder.locationTextView = convertView.findViewById(R.id.memory_location);
            holder.dateTextView = convertView.findViewById(R.id.memory_date);
            holder.moodTextView = convertView.findViewById(R.id.memory_mood);
            holder.imageView = convertView.findViewById(R.id.memory_image);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        
        Memory memory = memories.get(position);
        
        holder.titleTextView.setText(memory.getTitle());
        holder.descriptionTextView.setText(memory.getDescription());
        holder.locationTextView.setText(memory.getLocation());
        holder.moodTextView.setText(memory.getMood());
        
        // Format date
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        holder.dateTextView.setText(sdf.format(new Date(memory.getDate())));
        
        // Load image if available
        if (memory.getImagePath() != null && !memory.getImagePath().isEmpty()) {
            Glide.with(context)
                .load(memory.getImagePath())
                .placeholder(R.drawable.ic_gallery)
                .into(holder.imageView);
        } else {
            holder.imageView.setImageResource(R.drawable.ic_gallery);
        }
        
        return convertView;
    }
    
    private static class ViewHolder {
        TextView titleTextView;
        TextView descriptionTextView;
        TextView locationTextView;
        TextView dateTextView;
        TextView moodTextView;
        ImageView imageView;
    }
}
