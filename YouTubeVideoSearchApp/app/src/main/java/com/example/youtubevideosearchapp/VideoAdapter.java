package com.example.youtubevideosearchapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {
    private ArrayList<Video> videoList;
    public VideoAdapter(ArrayList<Video> videoList) {
        this.videoList = videoList;
    }
    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_video, parent, false);

        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {

        Video video = videoList.get(position);

        holder.titleText.setText(video.getTitle());
        holder.descriptionText.setText(video.getDescription());
        holder.channelText.setText(video.getChannelTitle());
        holder.publishTimeText.setText(video.getPublishTime());

        Glide.with(holder.itemView.getContext())
                .load(video.getThumbnailUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.thumbnailImage);
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class VideoViewHolder extends RecyclerView.ViewHolder {

        ImageView thumbnailImage;
        TextView titleText, descriptionText;
        TextView channelText, publishTimeText;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);

            thumbnailImage = itemView.findViewById(R.id.thumbnailImage);
            titleText = itemView.findViewById(R.id.titleText);
            descriptionText = itemView.findViewById(R.id.descriptionText);
            channelText = itemView.findViewById(R.id.channelText);
            publishTimeText = itemView.findViewById(R.id.publishTimeText);
        }
    }
}
