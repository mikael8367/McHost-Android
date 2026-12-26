package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qx1 implements ve0, j51, cz1, nc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ qx1 f12187b = new qx1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ qx1 f12188c = new qx1(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ qx1 f12189d = new qx1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ qx1 f12190e = new qx1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ qx1 f12191f = new qx1(4);
    public static final /* synthetic */ qx1 C = new qx1(7);

    public /* synthetic */ qx1(int i4) {
        this.f12192a = i4;
    }

    @Override // com.google.android.gms.internal.ads.cz1
    public /* synthetic */ int zza(Object obj) {
        HashMap map = dz1.f7480a;
        String str = ((uy1) obj).f13711a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public Object mo48zza() {
        switch (this.f12192a) {
            case 1:
                int i4 = rx1.j;
                boolean z2 = false;
                if (Build.VERSION.SDK_INT > 37 && Objects.equals(zr0.m("persist.audio.compressed_offload_implicit_aac"), "false")) {
                    z2 = true;
                }
                return new Boolean(z2);
            default:
                j51 j51Var = uy1.f13710m;
                String strM = zr0.m("ro.vendor.api_level");
                if (strM == null) {
                    strM = "";
                }
                return bp1.W(strM);
        }
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public void mo33zza(Object obj) {
        q qVar;
        switch (this.f12192a) {
            case 0:
                fl0 fl0Var = ((xx1) obj).f14661a.f15838l;
                if (fl0Var != null) {
                    by1 by1Var = (by1) fl0Var.f8039b;
                    synchronized (by1Var.f15439a) {
                        qVar = by1Var.O;
                        break;
                    }
                    if (qVar != null) {
                        qVar.f11809e.getClass();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((q02) obj).getClass();
                return;
        }
    }
}
