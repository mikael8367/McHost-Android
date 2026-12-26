package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f17509a;

    static {
        f17509a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
