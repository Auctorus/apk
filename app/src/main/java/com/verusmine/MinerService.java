package com.verusmine;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class MinerService extends Service {

    private VerusMiner miner;

    @Override
    public void onCreate() {
        super.onCreate();
        miner = new VerusMiner();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Use final variables for lambda
        final int threads = intent.getIntExtra("threads", 0);
        final String worker = (intent.getStringExtra("worker") == null || intent.getStringExtra("worker").isEmpty())
                ? "worker002"
                : intent.getStringExtra("worker");

        // Start miner in a background thread
        new Thread(() -> miner.startMiner(threads, worker)).start();

        // Keep the service alive if killed
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        miner.stopMiner();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null; // not a bound service
    }
}
