package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o01 implements i01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f11075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jt1 f11076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jt1 f11077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p31 f11078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jt1 f11079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dz0 f11080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bz0 f11081g;

    public o01(ExecutorService executorService, jt1 jt1Var, jt1 jt1Var2, p31 p31Var, jt1 jt1Var3, dz0 dz0Var, bz0 bz0Var) {
        this.f11075a = executorService;
        this.f11076b = jt1Var;
        this.f11077c = jt1Var2;
        this.f11078d = p31Var;
        this.f11079e = jt1Var3;
        this.f11080f = dz0Var;
        this.f11081g = bz0Var;
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture a(Context context, View view, Activity activity) {
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f11080f.zzb();
        context.getClass();
        dVar.f15909c = context;
        dVar.f15910d = view;
        dVar.f15911e = activity;
        dVar.f15912f = true != this.f11081g.X() ? "" : null;
        dVar.f15913g = this.f11078d.b(context, view);
        zd zdVarH0 = ne.H0();
        zdVarH0.getClass();
        dVar.f15914h = zdVarH0;
        dVar.f15915i = jz0.f9577b;
        return ((t01) ((mt1) dVar.e().f13270b).zzb()).a();
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture b(Context context) {
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f11080f.zzb();
        dVar.f15909c = context;
        dVar.f15913g = this.f11078d.a();
        zd zdVarH0 = ne.H0();
        zdVarH0.getClass();
        dVar.f15914h = zdVarH0;
        dVar.f15915i = jz0.f9576a;
        return ((t01) ((mt1) dVar.e().f13270b).zzb()).a();
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final void c(InputEvent inputEvent) {
        r01 r01Var = (r01) this.f11079e.zzb();
        synchronized (r01Var) {
            try {
                r01Var.f12216b = inputEvent;
                if (inputEvent instanceof MotionEvent) {
                    MotionEvent motionEvent = (MotionEvent) inputEvent;
                    if (motionEvent.getAction() == 1) {
                        r01Var.f12217c = MotionEvent.obtain(motionEvent);
                    }
                    r01Var.f12218d.a(motionEvent);
                    ArrayDeque arrayDeque = r01Var.f12215a;
                    if (arrayDeque.size() >= 6) {
                        arrayDeque.remove();
                    }
                    arrayDeque.add(new q01(motionEvent));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture d(Context context, String str, View view) {
        jt1 jt1Var = this.f11079e;
        HashMap mapC = this.f11078d.c();
        r01 r01Var = (r01) jt1Var.zzb();
        synchronized (r01Var) {
            try {
                InputEvent inputEvent = r01Var.f12216b;
                if (inputEvent != null) {
                    mapC.put("evt", inputEvent);
                }
                MotionEvent motionEvent = r01Var.f12217c;
                if (motionEvent != null) {
                    mapC.put("nv", motionEvent);
                }
                mapC.put("oe", r01Var.f12218d);
                ArrayDeque arrayDeque = r01Var.f12215a;
                mapC.put("ro", arrayDeque.toArray(new q01[arrayDeque.size()]));
                r01Var.f12218d = new p01();
                arrayDeque.clear();
                MotionEvent motionEvent2 = r01Var.f12217c;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                    r01Var.f12217c = null;
                }
                r01Var.f12216b = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f11080f.zzb();
        context.getClass();
        dVar.f15909c = context;
        dVar.f15910d = view;
        dVar.f15911e = null;
        dVar.f15912f = str;
        dVar.f15913g = mapC;
        dVar.f15915i = jz0.f9578c;
        zd zdVarH0 = ne.H0();
        zdVarH0.getClass();
        dVar.f15914h = zdVarH0;
        return ((t01) ((mt1) dVar.e().f13270b).zzb()).a();
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final String zza() {
        return "1.960507516";
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture zzb() {
        return r41.F(this.f11075a, new to0(this, 5));
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final int zzg() {
        return 2;
    }
}
