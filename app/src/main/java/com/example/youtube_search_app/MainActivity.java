package com.example.youtube_search_app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY"; // ضع مفتاحك هنا إن أردت
    private EditText etQuery;
    private Button btnSearch;
    private ProgressBar progressBar;
    private RecyclerView rvVideos;
    private TextView tvMessage;
    private VideoAdapter adapter;
    private YouTubeApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etQuery = findViewById(R.id.etQuery);
        btnSearch = findViewById(R.id.btnSearch);
        progressBar = findViewById(R.id.progressBar);
        rvVideos = findViewById(R.id.rvVideos);
        tvMessage = findViewById(R.id.tvMessage);

        rvVideos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VideoAdapter(new ArrayList<>());
        rvVideos.setAdapter(adapter);

        apiService = ApiClient.create();

        btnSearch.setOnClickListener(v -> performSearch());

        etQuery.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch();
                return true;
            }
            return false;
        });
    }

    private void performSearch() {
        String q = etQuery.getText().toString().trim();
        if (TextUtils.isEmpty(q)) {
            tvMessage.setText("الرجاء إدخال كلمة بحث.");
            tvMessage.setVisibility(android.view.View.VISIBLE);
            adapter.setItems(new ArrayList<>());
            return;
        }

        tvMessage.setVisibility(android.view.View.GONE);
        progressBar.setVisibility(android.view.View.VISIBLE);

        Call<YouTubeSearchResponse> call = apiService.search("snippet", "video", q, 25, API_KEY);
        call.enqueue(new Callback<YouTubeSearchResponse>() {
            @Override
            public void onResponse(@NonNull Call<YouTubeSearchResponse> call, @NonNull Response<YouTubeSearchResponse> response) {
                progressBar.setVisibility(android.view.View.GONE);
                if (!response.isSuccessful()) {
                    int code = response.code();
                    if (code == 403 || code == 401) {
                        tvMessage.setText("مفتاح API غير صالح أو تم تجاوز الحصة (HTTP " + code + ").");
                    } else {
                        tvMessage.setText("خطأ في الخادم (HTTP " + code + ").");
                    }
                    tvMessage.setVisibility(android.view.View.VISIBLE);
                    adapter.setItems(new ArrayList<>());
                    return;
                }

                YouTubeSearchResponse body = response.body();
                if (body == null || body.items == null || body.items.isEmpty()) {
                    tvMessage.setText("لا توجد نتائج لكلمة البحث: \"" + q + "\"");
                    tvMessage.setVisibility(android.view.View.VISIBLE);
                    adapter.setItems(new ArrayList<>());
                }
                else {
                    adapter.setItems(body.items);
                    tvMessage.setVisibility(android.view.View.GONE);
                }
            }

            @Override
            public void onFailure(@NonNull Call<YouTubeSearchResponse> call, @NonNull Throwable t) {
                progressBar.setVisibility(android.view.View.GONE);
                tvMessage.setText("خطأ في الشبكة: " + t.getMessage());
                tvMessage.setVisibility(android.view.View.VISIBLE);
                adapter.setItems(new ArrayList<>());
            }
        });
    }
}
