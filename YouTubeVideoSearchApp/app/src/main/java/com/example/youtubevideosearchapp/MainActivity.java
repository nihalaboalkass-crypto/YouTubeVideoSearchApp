
package com.example.youtubevideosearchapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.youtubevideosearchapp.databinding.ActivityMainBinding;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private ArrayList<Video> videoList;
    private VideoAdapter adapter;

    private YouTubeApi youTubeApi;

    private final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        videoList = new ArrayList<>();

        adapter = new VideoAdapter(videoList);

        binding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        binding.recyclerView.setAdapter(adapter);

        // Default sorting option
        binding.sortSpinner.setSelection(0);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://www.googleapis.com/youtube/v3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        youTubeApi = retrofit.create(YouTubeApi.class);

        binding.searchButton.setOnClickListener(v -> {

            String query = binding.searchEditText.getText()
                    .toString().trim();

            if (query.isEmpty()) {
                binding.searchEditText.setError("Enter a search word");
                return;
            }

            searchVideos(query);
        });
    }

    private void searchVideos(String query) {

        binding.progressBar.setVisibility(View.VISIBLE);
        binding.emptyText.setVisibility(View.GONE);

        videoList.clear();
        adapter.notifyDataSetChanged();

        // Get selected sorting option
        String selectedSort = binding.sortSpinner
                .getSelectedItem().toString();

        String order = "relevance";

        switch (selectedSort) {
            case "View Count":
                order = "viewCount";
                break;

            case "Rating":
                order = "rating";
                break;

            case "Date":
                order = "date";
                break;
        }

        Call<SearchResponse> call = youTubeApi.searchVideos(
                "snippet",
                "video",
                query,
                10,
                order,
                API_KEY
        );

        call.enqueue(new Callback<SearchResponse>() {

            @Override
            public void onResponse(Call<SearchResponse> call,
                                   Response<SearchResponse> response) {

                binding.progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {

                    SearchResponse result = response.body();

                    if (result.items == null || result.items.isEmpty()) {
                        binding.emptyText.setVisibility(View.VISIBLE);
                        return;
                    }

                    for (SearchResponse.Item item : result.items) {

                        if (item.id == null || item.snippet == null) {
                            continue;
                        }

                        SearchResponse.Snippet snippet = item.snippet;

                        String imageUrl = "";

                        if (snippet.thumbnails != null
                                && snippet.thumbnails.medium != null) {
                            imageUrl = snippet.thumbnails.medium.url;
                        }

                        Video video = new Video(
                                snippet.title,
                                snippet.description,
                                snippet.channelTitle,
                                snippet.publishedAt,
                                imageUrl
                        );

                        videoList.add(video);
                    }

                    if (videoList.isEmpty()) {
                        binding.emptyText.setVisibility(View.VISIBLE);
                    }

                    adapter.notifyDataSetChanged();

                } else {

                    Toast.makeText(MainActivity.this,
                            "Search failed: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SearchResponse> call, Throwable t) {

                binding.progressBar.setVisibility(View.GONE);

                Toast.makeText(MainActivity.this,
                        "Network error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}

