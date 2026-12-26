package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g60 implements v7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j60 f8193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rq0 f8194b;

    public g60(j60 j60Var, rq0 rq0Var) {
        this.f8193a = j60Var;
        this.f8194b = rq0Var;
    }

    @Override // v7.a
    public final void u() {
        rq0 rq0Var = this.f8194b;
        j60 j60Var = this.f8193a;
        String str = rq0Var.f12493g;
        synchronized (j60Var.f9288a) {
            try {
                ConcurrentHashMap concurrentHashMap = j60Var.f9289b;
                Integer num = (Integer) concurrentHashMap.get(str);
                concurrentHashMap.put(str, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
