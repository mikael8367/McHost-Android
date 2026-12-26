package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.unity3d.services.core.device.MimeTypes;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hv0 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f8801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f8803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f8804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f8806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rv0 f8807g;

    public hv0(Handler handler, Context context, rv0 rv0Var) {
        super(handler);
        this.f8804d = new AtomicReference(Float.valueOf(-1.0f));
        this.f8805e = new AtomicBoolean(false);
        this.f8806f = Executors.newSingleThreadExecutor();
        this.f8801a = handler;
        this.f8802b = context;
        this.f8803c = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.f8807g = rv0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        if (this.f8805e.getAndSet(true)) {
            return;
        }
        this.f8806f.submit(new wr0(this, 2));
    }
}
