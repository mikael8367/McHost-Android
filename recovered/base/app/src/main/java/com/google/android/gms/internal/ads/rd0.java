package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rd0 extends oa0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12397e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd0(ja0 ja0Var, u00 u00Var, int i4) {
        super(28, ja0Var, u00Var);
        this.f12397e = i4;
    }

    @Override // com.google.android.gms.internal.ads.oa0
    public Set A(s60 s60Var) {
        switch (this.f12397e) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.A(s60Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.oa0
    public Set B(s60 s60Var) {
        switch (this.f12397e) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.B(s60Var);
        }
    }
}
