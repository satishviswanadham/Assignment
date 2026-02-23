package com.satish.assignment.activities;

import static android.view.View.GONE;
import static com.satish.assignment.models.VideoFeedListKt.getVideosList;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.satish.assignment.databinding.ActivityVideoFeedScreenBinding;
import com.satish.assignment.recycler_view.VideoFeedAdapter;

public class VideoFeedScreen extends AppCompatActivity {
    ActivityVideoFeedScreenBinding binding;
    private VideoFeedAdapter adapter;
    private LinearLayoutManager layoutManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityVideoFeedScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setRecyclerView();
    }
    private void setRecyclerView() {
        PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
        adapter = new VideoFeedAdapter(getVideosList(),this);
        layoutManager = new LinearLayoutManager(this);
        binding.recyclerView.setHasFixedSize(true);
        binding.recyclerView.setLayoutManager(layoutManager);
        binding.recyclerView.setAdapter(adapter);

        pagerSnapHelper.attachToRecyclerView(binding.recyclerView);

        binding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView rv, int newState) {
                super.onScrollStateChanged(rv, newState);

                if (newState == RecyclerView.SCROLL_STATE_IDLE) {

                    View centerView = pagerSnapHelper.findSnapView(layoutManager);

                    if (centerView != null) {
                        int position = layoutManager.getPosition(centerView);
                        adapter.playVideo(position);
                    }
                }
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                if (dy > 0) {
                    binding.scrollIndicator.setVisibility(GONE);
                }
            }
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        adapter.releasePlayer();
    }
}