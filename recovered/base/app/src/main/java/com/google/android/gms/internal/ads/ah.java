package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hg f6225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6227c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class[] f6229e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Method f6228d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CountDownLatch f6230f = new CountDownLatch(1);

    public ah(hg hgVar, String str, String str2, Class... clsArr) {
        this.f6225a = hgVar;
        this.f6226b = str;
        this.f6227c = str2;
        this.f6229e = clsArr;
        hgVar.f8637b.submit(new g(this, 8));
    }
}
