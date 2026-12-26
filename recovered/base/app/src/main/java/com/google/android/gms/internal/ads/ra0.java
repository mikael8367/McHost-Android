package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ra0 implements tp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f12359b;

    public /* synthetic */ ra0(ta0 ta0Var, int i4) {
        this.f12358a = i4;
        switch (i4) {
            case 1:
                this.f12359b = new WeakReference(ta0Var);
                break;
            default:
                this.f12359b = new WeakReference(ta0Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.tp
    public final void e(Object obj, Map map) {
        switch (this.f12358a) {
            case 0:
                ta0 ta0Var = (ta0) this.f12359b.get();
                if (ta0Var != null) {
                    u90 u90Var = ta0Var.E;
                    if ("_ac".equals((String) map.get("eventName"))) {
                        ta0Var.D.u();
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue()) {
                            u90Var.w();
                            if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                                u90Var.r();
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                ta0 ta0Var2 = (ta0) this.f12359b.get();
                if (ta0Var2 != null) {
                    u90 u90Var2 = ta0Var2.E;
                    ta0Var2.D.u();
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15302yc)).booleanValue()) {
                        u90Var2.w();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            u90Var2.r();
                        }
                    }
                    break;
                }
                break;
        }
    }
}
