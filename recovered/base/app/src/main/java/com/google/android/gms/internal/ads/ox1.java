package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ox1 extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ju0 f11424a;

    public ox1(ju0 ju0Var) {
        this.f11424a = ju0Var;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i4) {
        zg0 zg0Var = ((px1) this.f11424a.f9496d).f11776i;
        zg0Var.c(-1, hw1.f8817f);
        zg0Var.d();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        zg0 zg0Var = ((px1) this.f11424a.f9496d).f11776i;
        zg0Var.c(-1, hw1.f8815d);
        zg0Var.d();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        zg0 zg0Var = ((px1) this.f11424a.f9496d).f11776i;
        zg0Var.c(-1, hw1.f8816e);
        zg0Var.d();
    }
}
