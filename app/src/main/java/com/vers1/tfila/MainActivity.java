package com.vers1.tfila;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

    public class MainActivity extends AppCompatActivity {
        MediaPlayer player;
        int i = 0;

        static List<Integer> audio_id_list = new ArrayList<Integer>();;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

        }

        public void play(final View v) {

            player = MediaPlayer.create(this, audio_id_list.get(i));
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopPlayer();
                    if(i < audio_id_list.size()) {
                        i++;
                        play(v);
                    }
                }
            });
            player.start();
        }
        public void pause(View v) {
            if (player != null) {
                player.pause();
            }
        }
        public void stop(View v) {
            stopPlayer();
        }
        private void stopPlayer() {
            if (player != null) {
                player.release();
                player = null;
                Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
            }
        }
        @Override
        protected void onStop() {
            super.onStop();
            stopPlayer();
        }
    }