package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17679a;

    public abstract Object a();

    public abstract void b(Object obj, long j, byte b10);

    public Object c(bh bhVar, h hVar) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f17679a;
        Object obj = concurrentHashMap.get(bhVar);
        if (obj != null) {
            return obj;
        }
        Object objA = a();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bhVar, objA);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iA = hVar.a();
        for (int i4 = 0; i4 < iA; i4++) {
            if (wg.f17772f.equals(hVar.h(i4))) {
                hVar.i(i4);
            }
        }
        return objA;
    }

    public abstract boolean d(long j, Object obj);

    public abstract boolean e(Level level);

    public abstract void f(tg tgVar);

    public abstract void g(Object obj, long j, boolean z2);

    public abstract float h(long j, Object obj);

    public void i(RuntimeException runtimeException, tg tgVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public abstract void j(Object obj, long j, float f10);

    public abstract double k(long j, Object obj);

    public abstract void l(Object obj, long j, double d10);

    public u2() {
        this.f17679a = new ConcurrentHashMap();
    }
}
