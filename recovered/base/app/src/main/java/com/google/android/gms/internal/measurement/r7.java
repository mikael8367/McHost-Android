package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v7 f17604d;

    public r7(v7 v7Var, boolean z2) {
        Objects.requireNonNull(v7Var);
        this.f17604d = v7Var;
        this.f17601a = System.currentTimeMillis();
        this.f17602b = SystemClock.elapsedRealtime();
        this.f17603c = z2;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        v7 v7Var = this.f17604d;
        if (v7Var.f17717e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            v7Var.d(e10, false, this.f17603c);
            b();
        }
    }

    public void b() {
    }
}
