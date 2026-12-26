package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface i01 {
    ListenableFuture a(Context context, View view, Activity activity);

    ListenableFuture b(Context context);

    void c(InputEvent inputEvent);

    ListenableFuture d(Context context, String str, View view);

    String zza();

    ListenableFuture zzb();

    int zzg();
}
