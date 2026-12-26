package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class le0 implements fs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10112a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10114c;

    public le0(pj pjVar, Map map) {
        this.f10113b = map;
        this.f10114c = pjVar;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0073 */
    @Override // com.google.android.gms.internal.ads.fs0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(com.google.android.gms.internal.ads.cs0 r3, java.lang.String r4) {
        /*
            r2 = this;
            int r4 = r2.f10112a
            switch(r4) {
                case 0: goto L76;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.ads.ul r4 = com.google.android.gms.internal.ads.yl.f15231u7
            v7.r r0 = v7.r.f34166e
            com.google.android.gms.internal.ads.wl r0 = r0.f34169c
            java.lang.Object r4 = r0.a(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L18
            goto L6f
        L18:
            com.google.android.gms.internal.ads.cs0 r4 = com.google.android.gms.internal.ads.cs0.RENDERER
            if (r4 != r3) goto L3b
            java.lang.Object r3 = r2.f10113b
            r4 = r3
            com.google.android.gms.internal.ads.di0 r4 = (com.google.android.gms.internal.ads.di0) r4
            u7.k r3 = u7.k.C
            b9.a r3 = r3.f33316k
            r3.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r4)
            java.lang.Object r3 = r4.f7294i     // Catch: java.lang.Throwable -> L38
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L38
            r4.f7289d = r0     // Catch: java.lang.Throwable -> L35
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)
            goto L6f
        L35:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r0     // Catch: java.lang.Throwable -> L38
        L38:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r3
        L3b:
            com.google.android.gms.internal.ads.cs0 r4 = com.google.android.gms.internal.ads.cs0.PRELOADED_LOADER
            if (r4 == r3) goto L43
            com.google.android.gms.internal.ads.cs0 r4 = com.google.android.gms.internal.ads.cs0.SERVER_TRANSACTION
            if (r4 != r3) goto L6f
        L43:
            java.lang.Object r3 = r2.f10113b
            r4 = r3
            com.google.android.gms.internal.ads.di0 r4 = (com.google.android.gms.internal.ads.di0) r4
            u7.k r3 = u7.k.C
            b9.a r3 = r3.f33316k
            r3.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            monitor-enter(r4)
            java.lang.Object r3 = r4.f7291f     // Catch: java.lang.Throwable -> L73
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L73
            r4.f7286a = r0     // Catch: java.lang.Throwable -> L70
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r4)
            java.lang.Object r3 = r2.f10114c
            com.google.android.gms.internal.ads.ei0 r3 = (com.google.android.gms.internal.ads.ei0) r3
            long r0 = r4.a()
            com.google.android.gms.internal.ads.h3 r4 = new com.google.android.gms.internal.ads.h3
            r4.<init>(r3, r0)
            java.lang.Object r3 = r3.f12058c
            com.google.android.gms.internal.ads.bc0 r3 = (com.google.android.gms.internal.ads.bc0) r3
            r3.n(r4)
        L6f:
            return
        L70:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L73
        L73:
            r3 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L73
            throw r3
        L76:
            java.lang.Object r4 = r2.f10113b
            java.util.Map r4 = (java.util.Map) r4
            boolean r0 = r4.containsKey(r3)
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r2.f10114c
            com.google.android.gms.internal.ads.pj r0 = (com.google.android.gms.internal.ads.pj) r0
            java.lang.Object r3 = r4.get(r3)
            com.google.android.gms.internal.ads.ke0 r3 = (com.google.android.gms.internal.ads.ke0) r3
            int r3 = r3.f9805a
            r0.b(r3)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.le0.f(com.google.android.gms.internal.ads.cs0, java.lang.String):void");
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void l(String str) {
        int i4 = this.f10112a;
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void n(cs0 cs0Var, String str) {
        switch (this.f10112a) {
            case 0:
                Map map = (Map) this.f10113b;
                if (map.containsKey(cs0Var)) {
                    ((pj) this.f10114c).b(((ke0) map.get(cs0Var)).f9806b);
                    return;
                }
                return;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15231u7)).booleanValue() && cs0.RENDERER == cs0Var) {
                    di0 di0Var = (di0) this.f10113b;
                    if (di0Var.b() != 0) {
                        u7.k.C.f33316k.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - di0Var.b();
                        synchronized (di0Var) {
                            try {
                                synchronized (di0Var.j) {
                                    try {
                                        di0Var.f7290e = jElapsedRealtime;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void p(cs0 cs0Var, String str, Throwable th2) {
        switch (this.f10112a) {
            case 0:
                Map map = (Map) this.f10113b;
                if (map.containsKey(cs0Var)) {
                    ((pj) this.f10114c).b(((ke0) map.get(cs0Var)).f9807c);
                    return;
                }
                return;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15231u7)).booleanValue() && cs0.RENDERER == cs0Var) {
                    di0 di0Var = (di0) this.f10113b;
                    if (di0Var.b() != 0) {
                        u7.k.C.f33316k.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - di0Var.b();
                        synchronized (di0Var) {
                            try {
                                synchronized (di0Var.j) {
                                    try {
                                        di0Var.f7290e = jElapsedRealtime;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public le0(di0 di0Var, ei0 ei0Var) {
        this.f10113b = di0Var;
        this.f10114c = ei0Var;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }
}
