package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gc extends l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17251c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc(String str, int i4) {
        super(str);
        this.f17251c = i4;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final x5 c(w7 w7Var, List list) {
        switch (this.f17251c) {
            case 0:
                return x5.f17787p;
            case 1:
            case 2:
                return this;
            case 3:
                return new k3(Double.valueOf(0.0d));
            default:
                return x5.f17787p;
        }
    }
}
