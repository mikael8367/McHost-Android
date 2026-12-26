package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bv implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f6676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dv f6677c;

    public /* synthetic */ bv(dv dvVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i4) {
        this.f6675a = i4;
        this.f6676b = uncaughtExceptionHandler;
        this.f6677c = dvVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        switch (this.f6675a) {
            case 0:
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f6676b;
                try {
                    try {
                        this.f6677c.g(th2);
                    } finally {
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, th2);
                        }
                    }
                } catch (Throwable unused) {
                    a8.m.c("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler != null) {
                    return;
                } else {
                    return;
                }
            default:
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f6676b;
                try {
                    try {
                        this.f6677c.g(th2);
                    } finally {
                        if (uncaughtExceptionHandler2 != null) {
                            uncaughtExceptionHandler2.uncaughtException(thread, th2);
                        }
                    }
                } catch (Throwable unused2) {
                    a8.m.c("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler2 != null) {
                    return;
                } else {
                    return;
                }
        }
    }
}
