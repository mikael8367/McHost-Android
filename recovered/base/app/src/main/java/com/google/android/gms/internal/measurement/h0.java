package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum h0 implements h1 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17270a;

    h0(int i4) {
        this.f17270a = i4;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17270a);
    }

    @Override // com.google.android.gms.internal.measurement.h1
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.f17270a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
