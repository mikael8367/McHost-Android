package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class og extends u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17526b;

    public /* synthetic */ og(int i4) {
        this.f17526b = i4;
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final /* synthetic */ Object a() {
        switch (this.f17526b) {
            case 0:
                return new pg();
            case 1:
                return new rg();
            case 2:
                return new hh();
            default:
                return new jh();
        }
    }
}
