package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum f4 implements e2 {
    BROADCAST_ACTION_UNSPECIFIED(0),
    PURCHASES_UPDATED_ACTION(1),
    LOCAL_PURCHASES_UPDATED_ACTION(2),
    ALTERNATIVE_BILLING_ACTION(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17997a;

    f4(int i4) {
        this.f17997a = i4;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17997a);
    }

    @Override // com.google.android.gms.internal.play_billing.e2
    public final int zza() {
        return this.f17997a;
    }
}
