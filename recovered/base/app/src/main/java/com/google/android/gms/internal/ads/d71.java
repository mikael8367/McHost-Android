package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class d71 extends d61 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient w71 f7178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f7179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient c71 f7180f;

    public d71(w71 w71Var, int i4) {
        this.f7178d = w71Var;
        this.f7179e = i4;
        Object[] objArr = x71.E;
    }

    @Override // com.google.android.gms.internal.ads.c61
    public final /* synthetic */ Collection a() {
        return new z61(this);
    }

    @Override // com.google.android.gms.internal.ads.c61
    public final Map b() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.android.gms.internal.ads.c61
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // com.google.android.gms.internal.ads.c61
    public /* synthetic */ Map d() {
        return this.f7178d;
    }
}
