package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f12157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rs0 f12158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public pr f12159f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12154a = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12160g = 1;

    public qr(Context context, a8.a aVar, String str, rs0 rs0Var) {
        this.f12156c = str;
        this.f12155b = context.getApplicationContext();
        this.f12157d = aVar;
        this.f12158e = rs0Var;
    }

    public final pr a() {
        ms0 ms0VarC = ms0.c(this.f12155b, 6);
        ms0VarC.zza();
        pr prVar = new pr();
        z7.z.k("loadJavascriptEngine > Before UI_THREAD_EXECUTOR");
        ky.f9968f.execute(new pa.k0(8, this, prVar));
        z7.z.k("loadNewJavascriptEngine: Promise created");
        prVar.p(new lr(this, prVar, ms0VarC), new lr(this, prVar, ms0VarC));
        return prVar;
    }

    public final or b() {
        z7.z.k("getEngine: Trying to acquire lock");
        Object obj = this.f12154a;
        synchronized (obj) {
            try {
                z7.z.k("getEngine: Lock acquired");
                z7.z.k("refreshIfDestroyed: Trying to acquire lock");
                synchronized (obj) {
                    try {
                        z7.z.k("refreshIfDestroyed: Lock acquired");
                        pr prVar = this.f12159f;
                        if (prVar != null && this.f12160g == 0) {
                            prVar.p(new vf(this, 10), mr.f10679b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        z7.z.k("refreshIfDestroyed: Lock released");
        pr prVar2 = this.f12159f;
        if (prVar2 != null && ((AtomicInteger) prVar2.f12058c).get() != -1) {
            int i4 = this.f12160g;
            if (i4 == 0) {
                z7.z.k("getEngine (NO_UPDATE): Lock released");
                return this.f12159f.s();
            }
            if (i4 != 1) {
                z7.z.k("getEngine (UPDATING): Lock released");
                return this.f12159f.s();
            }
            this.f12160g = 2;
            a();
            z7.z.k("getEngine (PENDING_UPDATE): Lock released");
            return this.f12159f.s();
        }
        this.f12160g = 2;
        this.f12159f = a();
        z7.z.k("getEngine (NULL or REJECTED): Lock released");
        return this.f12159f.s();
    }
}
