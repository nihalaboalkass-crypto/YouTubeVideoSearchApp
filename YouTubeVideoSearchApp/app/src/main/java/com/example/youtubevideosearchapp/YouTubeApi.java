
package com.example.youtubevideosearchapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface YouTubeApi {

    @GET("search")
    Call<SearchResponse> searchVideos(
            @Query("part") String part,
            @Query("type") String type,
            @Query("q") String query,
            @Query("maxResults") int maxResults,
            @Query("order") String order,
            @Query("key") String apiKey
    );

}
