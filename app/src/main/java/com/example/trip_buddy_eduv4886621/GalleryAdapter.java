package com.example.trip_buddy_eduv4886621;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

public class GalleryAdapter extends BaseAdapter {
    
    private Context context;
    private List<Memory> memories;
    private LayoutInflater inflater;
    
    public GalleryAdapter(Context context, List<Memory> memories) {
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
            convertView = inflater.inflate(R.layout.item_gallery, parent, false);
            holder = new ViewHolder();
            holder.imageView = convertView.findViewById(R.id.gallery_image);
            holder.titleTextView = convertView.findViewById(R.id.gallery_title);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        
        Memory memory = memories.get(position);
        
        holder.titleTextView.setText(memory.getTitle());
        
        // Load image
        if (memory.getImagePath() != null && !memory.getImagePath().isEmpty()) {
            Glide.with(context)
                .load(memory.getImagePath())
                .placeholder(R.drawable.ic_gallery)
                .centerCrop()
                .into(holder.imageView);
        } else {
            holder.imageView.setImageResource(R.drawable.ic_gallery);
        }
        
        return convertView;
    }
    
    private static class ViewHolder {
        ImageView imageView;
        TextView titleTextView;
    }
}
