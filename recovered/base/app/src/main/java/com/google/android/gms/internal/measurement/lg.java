package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class lg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17431a = 0;

    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final d6 a(pa.y asyncCallable) {
        kotlin.jvm.internal.m.f(asyncCallable, "asyncCallable");
        return new d6(10, wf.a(), asyncCallable);
    }
}
