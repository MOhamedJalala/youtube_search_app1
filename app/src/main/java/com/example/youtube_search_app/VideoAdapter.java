package com.example.youtube_search_app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoVH> {

    private List<Item> items;

    public VideoAdapter(List<Item> items) {
        this.items = items;
    }

    public void setItems(List<Item> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @Override
    public VideoVH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video, parent, false);
        return new VideoVH(v);
    }

    @Override
    public void onBindViewHolder(VideoVH holder, int position) {
        Item item = items.get(position);
        Snippet s = item.snippet;
        holder.tvTitle.setText(s.title);
        holder.tvChannel.setText(s.channelTitle);
        holder.tvPublished.setText(s.publishedAt);
        holder.tvDescription.setText(s.description);

        String thumbUrl = null;
        if (s.thumbnails != null) {
            if (s.thumbnails.medium != null) thumbUrl = s.thumbnails.medium.url;
            else if (s.thumbnails.high != null) thumbUrl = s.thumbnails.high.url;
            else if (s.thumbnails.defaultThumbnail != null) thumbUrl = s.thumbnails.defaultThumbnail.url;
        }

        if (thumbUrl != null) {
            Glide.with(holder.ivThumbnail.getContext())
                    .load(thumbUrl)
                    .centerCrop()
                    .into(holder.ivThumbnail);
        } else {
            holder.ivThumbnail.setImageResource(android.R.color.darker_gray);
        }

        holder.itemView.setOnClickListener(v -> {
            String videoId = item.id != null ? item.id.videoId : null;
            if (videoId != null) {
                String url = "https://www.youtube.com/watch?v=" + videoId;
                android.content.Intent intent = new android.content.Intent(android.content.Intent.ACTION_VIEW,
                        android.net.Uri.parse(url));
                holder.itemView.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items == null ? 0 : items.size();
    }

    static class VideoVH extends RecyclerView.ViewHolder {
        ImageView ivThumbnail;
        TextView tvTitle, tvChannel, tvPublished, tvDescription;

        public VideoVH(View itemView) {
            super(itemView);
            ivThumbnail = itemView.findViewById(R.id.ivThumbnail);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvChannel = itemView.findViewById(R.id.tvChannel);
            tvPublished = itemView.findViewById(R.id.tvPublished);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }
    }
}
