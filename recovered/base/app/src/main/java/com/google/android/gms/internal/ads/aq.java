package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aq implements y7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v7.a f6310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f6311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f6312e;

    public aq(bq bqVar, boolean z2, v7.a aVar, HashMap map, Map map2) {
        this.f6309b = z2;
        this.f6310c = aVar;
        this.f6311d = map;
        this.f6312e = map2;
        Objects.requireNonNull(bqVar);
        this.f6308a = false;
    }

    @Override // y7.a
    public final void M(boolean z2) {
        if (this.f6308a) {
            return;
        }
        v7.a aVar = this.f6310c;
        if (z2 && this.f6309b) {
            ((v90) aVar).w();
        }
        this.f6308a = true;
        String str = (String) this.f6312e.get("event_id");
        Boolean boolValueOf = Boolean.valueOf(z2);
        HashMap map = this.f6311d;
        map.put(str, boolValueOf);
        ((ar) aVar).c("openIntentAsync", map);
    }

    @Override // y7.a
    public final void f(int i4) {
    }
}
