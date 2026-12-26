package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p7 implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ p7 f17543b = new p7(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ p7 f17544c = new p7(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17545a;

    public /* synthetic */ p7(int i4) {
        this.f17545a = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f17545a) {
            case 0:
                gc gcVar = new gc("internal.platform", 4);
                gcVar.f17405b.put("getVersion", new gc("getVersion", 3));
                return gcVar;
            default:
                return null;
        }
    }
}
