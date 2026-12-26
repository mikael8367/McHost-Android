package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w2 implements b51 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ w2 f14036b = new w2(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ w2 f14037c = new w2(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w2 f14038d = new w2(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ w2 f14039e = new w2(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w2 f14040f = new w2(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14041a;

    public /* synthetic */ w2(int i4) {
        this.f14041a = i4;
    }

    @Override // com.google.android.gms.internal.ads.b51
    public final /* synthetic */ boolean zza(Object obj) {
        switch (this.f14041a) {
            case 0:
                c5 c5Var = (c5) obj;
                return c5Var.f6785b.equals("com.apple.iTunes") && c5Var.f6786c.equals("iTunSMPB");
            case 1:
                return ((y4) obj).f14759c.equals("iTunSMPB");
            case 2:
                int i4 = s6.G;
                return !(((m7) obj) instanceof m4);
            case 3:
                return ((Map.Entry) obj).getKey() != null;
            default:
                return ((String) obj) != null;
        }
    }
}
