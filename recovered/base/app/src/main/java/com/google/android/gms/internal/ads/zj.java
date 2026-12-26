package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum zj implements hp1 {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15685a;

    zj(int i4) {
        this.f15685a = i4;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f15685a);
    }

    @Override // com.google.android.gms.internal.ads.hp1
    public final int zza() {
        return this.f15685a;
    }
}
