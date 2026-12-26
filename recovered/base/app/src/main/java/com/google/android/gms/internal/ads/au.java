package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class au implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6324a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6325b;

    public /* synthetic */ au(xd0 xd0Var) {
        this.f6325b = xd0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6324a) {
            case 0:
                ((cu) this.f6325b).B(true);
                break;
            default:
                ((xd0) this.f6325b).j.f33281b = true;
                break;
        }
    }

    public au(cu cuVar) {
        Objects.requireNonNull(cuVar);
        this.f6325b = cuVar;
    }
}
