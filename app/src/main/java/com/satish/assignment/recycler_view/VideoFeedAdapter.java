package com.satish.assignment.recycler_view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.OptIn;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.satish.assignment.R;
import com.satish.assignment.cache_manager.VideoCacheManager;
import com.satish.assignment.models.VideoFeedList;

import java.util.ArrayList;

public class VideoFeedAdapter extends RecyclerView.Adapter<VideoFeedAdapter.MyViewHolder> {
    ArrayList<VideoFeedList> videoFeedList;
    private final ExoPlayer player;
    private int currentPosition = -1;
    private final Context context;
    public VideoFeedAdapter(ArrayList<VideoFeedList> videoFeedList,Context context) {
        this.videoFeedList = videoFeedList;
        player = new ExoPlayer.Builder(context).build();
        this.context = context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.video_card, parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        if (!videoFeedList.get(position).getImageLink().isEmpty()) {
            holder.imageView.setVisibility(View.VISIBLE);
            holder.playerView.setVisibility(View.GONE);
            loadPicaso(position,holder);
        }else {
            holder.imageView.setVisibility(View.GONE);
            holder.playerView.setVisibility(View.VISIBLE);
            if (position == currentPosition) {
                holder.playerView.setPlayer(player);
            } else {
                holder.playerView.setPlayer(null);
            }
        }
    }


    @Override
    public int getItemCount() {
        return videoFeedList.size();
    }


    private void loadPicaso(int position,MyViewHolder holder) {
        Glide.with(context)
                .load(videoFeedList.get(position).getImageLink())
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(holder.imageView);
    }

    @OptIn(markerClass = UnstableApi.class)
    public void playVideo(int position) {
        if (position == currentPosition) return;
        int previousPosition = currentPosition;
        currentPosition = position;
        String videoUrl = videoFeedList.get(position).getVideoLink();

        Cache cache = VideoCacheManager.getCache(context);

        DataSource.Factory httpDataSourceFactory =
                new DefaultHttpDataSource.Factory();

        CacheDataSource.Factory cacheDataSourceFactory =
                new CacheDataSource.Factory()
                        .setCache(cache)
                        .setUpstreamDataSourceFactory(httpDataSourceFactory)
                        .setFlags(CacheDataSource.FLAG_IGNORE_CACHE_ON_ERROR);

        MediaItem mediaItem = MediaItem.fromUri(videoUrl);

        MediaSource mediaSource =
                new ProgressiveMediaSource.Factory(cacheDataSourceFactory)
                        .createMediaSource(mediaItem);

        player.setMediaSource(mediaSource);
        player.prepare();
        player.setPlayWhenReady(true);


        notifyChanged(previousPosition, currentPosition);
    }

    private void notifyChanged(int previousPosition, int currentPosition) {
        notifyItemChanged(previousPosition);
        notifyItemChanged(currentPosition);
    }

    public void releasePlayer() {
        if (player != null) {
            player.release();
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        PlayerView playerView;
        ImageView imageView;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            playerView = itemView.findViewById(R.id.player_view);
            imageView = itemView.findViewById(R.id.image_view);
        }
    }
}
