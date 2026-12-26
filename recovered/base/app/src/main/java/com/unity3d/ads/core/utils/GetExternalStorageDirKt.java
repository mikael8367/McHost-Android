package com.unity3d.ads.core.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import java.io.File;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class GetExternalStorageDirKt {
    public static final File getExternalStorageDir(Context context) {
        m.f(context, "context");
        return Build.VERSION.SDK_INT >= 30 ? primaryStorageVolumeDir(context) : legacyExternalStorageDir();
    }

    public static final File legacyExternalStorageDir() {
        String externalStorageState = Environment.getExternalStorageState();
        if (m.a(externalStorageState, "mounted") || m.a(externalStorageState, "mounted_ro")) {
            return Environment.getExternalStorageDirectory();
        }
        return null;
    }

    public static final File primaryStorageVolumeDir(Context context) {
        StorageVolume primaryStorageVolume;
        m.f(context, "context");
        StorageManager storageManager = (StorageManager) context.getSystemService(StorageManager.class);
        if (storageManager == null || (primaryStorageVolume = storageManager.getPrimaryStorageVolume()) == null) {
            return null;
        }
        return primaryStorageVolume.getDirectory();
    }
}
