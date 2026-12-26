package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.IBinder;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class lw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f10361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UUID f10362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final UUID f10363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final UUID f10364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final UUID f10365e;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            IBinder.getSuggestedMaxIpcSizeBytes();
        }
        f10361a = new UUID(0L, 0L);
        f10362b = new UUID(1186680826959645954L, -5988876978535335093L);
        f10363c = new UUID(-2129748144642739255L, 8654423357094679310L);
        f10364d = new UUID(-1301668207276963122L, -6645017420763422227L);
        f10365e = new UUID(-7348484286925749626L, -6083546864340672619L);
    }
}
