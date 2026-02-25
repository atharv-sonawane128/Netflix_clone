package com.studentanger.movies.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.studentanger.movies.R;

public class VideoPlayerActivity extends AppCompatActivity {

    private PlayerView playerView;
    private WebView webView;
    private FrameLayout webViewContainer;
    private ExoPlayer player;
    private String movieTitle;
    private boolean isYouTubeVideo = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        // Set landscape orientation
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);

        // Get data from intent
        String videoUrl = getIntent().getStringExtra("video_url");
        movieTitle = getIntent().getStringExtra("movie_title");

        // Initialize views
        playerView = findViewById(R.id.player_view);
        webViewContainer = findViewById(R.id.webview_container);
        ImageView backButton = findViewById(R.id.back_button);
        TextView titleView = findViewById(R.id.movie_title);

        // Set movie title
        if (movieTitle != null) {
            titleView.setText(movieTitle);
        }

        // Back button listener
        backButton.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                onBackPressed();
            } else {
                onBackPressed();
            }
        });

        // Check if it's a YouTube URL
        if (videoUrl != null && (videoUrl.contains("youtube.com") || videoUrl.contains("youtu.be"))) {
            isYouTubeVideo = true;
            initializeYouTubePlayer(videoUrl);
        } else {
            // Initialize ExoPlayer for direct video URLs
            initializePlayer(videoUrl);
        }
    }

    private void initializeYouTubePlayer(String youtubeUrl) {
        android.util.Log.d("VideoPlayer", "Loading YouTube video: " + youtubeUrl);

        // Extract video ID from YouTube URL
        String videoId = extractYouTubeVideoId(youtubeUrl);

        if (videoId == null) {
            showErrorMessage("Invalid YouTube URL");
            return;
        }

        // Hide ExoPlayer, show WebView
        playerView.setVisibility(View.GONE);
        webViewContainer.setVisibility(View.VISIBLE);

        // Initialize WebView
        webView = new WebView(this);
        webViewContainer.addView(webView);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        webSettings.setDomStorageEnabled(true);

        webView.setWebChromeClient(new WebChromeClient());

        // Load YouTube embed
        String embedHtml = "<!DOCTYPE html><html><body style='margin:0;padding:0;background:#000;'>" +
                "<iframe width='100%' height='100%' src='https://www.youtube.com/embed/" + videoId +
                "?autoplay=1&controls=1&showinfo=0&modestbranding=1&rel=0' " +
                "frameborder='0' allow='accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture' " +
                "allowfullscreen style='position:absolute;top:0;left:0;width:100%;height:100%;'></iframe>" +
                "</body></html>";

        webView.loadData(embedHtml, "text/html", "utf-8");
    }

    private String extractYouTubeVideoId(String youtubeUrl) {
        // Handle youtube.com/watch?v=VIDEO_ID
        if (youtubeUrl.contains("youtube.com/watch")) {
            Uri uri = Uri.parse(youtubeUrl);
            return uri.getQueryParameter("v");
        }
        // Handle youtu.be/VIDEO_ID
        else if (youtubeUrl.contains("youtu.be/")) {
            int startIndex = youtubeUrl.lastIndexOf("/") + 1;
            int endIndex = youtubeUrl.contains("?") ? youtubeUrl.indexOf("?") : youtubeUrl.length();
            return youtubeUrl.substring(startIndex, endIndex);
        }
        return null;
    }

    private void initializePlayer(String videoUrl) {
        // Create ExoPlayer instance
        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        // Set video source
        if (videoUrl != null && !videoUrl.isEmpty()) {
            try {
                android.util.Log.d("VideoPlayer", "Loading video URL: " + videoUrl);

                MediaItem mediaItem = MediaItem.fromUri(videoUrl);
                player.setMediaItem(mediaItem);
                player.prepare();
                player.play();

                android.util.Log.d("VideoPlayer", "Video prepared and started playing");
            } catch (Exception e) {
                android.util.Log.e("VideoPlayer", "Error playing video: " + e.getMessage(), e);
                e.printStackTrace();
                showErrorMessage("Failed to load video: " + e.getMessage());
            }
        } else {
            android.util.Log.e("VideoPlayer", "Video URL is null or empty");
            showErrorMessage();
        }
    }

    private void showErrorMessage() {
        showErrorMessage("Video not available");
    }

    private void showErrorMessage(String message) {
        playerView.setVisibility(View.GONE);
        TextView errorText = new TextView(this);
        errorText.setText(message);
        errorText.setTextSize(16);
        errorText.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
        errorText.setPadding(16, 16, 16, 16);
        addContentView(errorText, new android.widget.FrameLayout.LayoutParams(
                android.widget.FrameLayout.LayoutParams.MATCH_PARENT,
                android.widget.FrameLayout.LayoutParams.MATCH_PARENT
        ));
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (player != null) {
            player.pause();
        }
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (player != null) {
            player.play();
        }
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
            player = null;
        }
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
    }
}

