package com.satish.assignment.cache_manager;

import android.content.Context;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.database.StandaloneDatabaseProvider;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.datasource.cache.SimpleCache;

import java.io.File;

@UnstableApi
public class VideoCacheManager {

    private static SimpleCache simpleCache;

    public static synchronized Cache getCache(Context context) {

        if (simpleCache == null) {

            File cacheDir = new File(context.getCacheDir(), "video_cache");

            LeastRecentlyUsedCacheEvictor evictor =
                    new LeastRecentlyUsedCacheEvictor(200 * 1024 * 1024); // 200MB

            simpleCache = new SimpleCache(
                    cacheDir,
                    evictor,
                    new StandaloneDatabaseProvider(context)
            );
        }

        return simpleCache;
    }
}