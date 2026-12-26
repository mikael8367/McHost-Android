package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hw1 implements ve0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ hw1 f8813b = new hw1(25);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ hw1 f8814c = new hw1(26);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ hw1 f8815d = new hw1(27);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ hw1 f8816e = new hw1(28);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ hw1 f8817f = new hw1(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8818a;

    public /* synthetic */ hw1(int i4) {
        this.f8818a = i4;
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public void mo33zza(Object obj) {
        long jV;
        switch (this.f8818a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
            default:
                ((ux1) obj).a();
                break;
            case 25:
                ux1 ux1Var = (ux1) obj;
                fl0 fl0Var = ux1Var.f13708b.f15838l;
                if (fl0Var != null) {
                    int i4 = ux1Var.f13707a.f7449a;
                    hw1 hw1Var = new hw1(24);
                    bc0 bc0Var = ((by1) fl0Var.f8039b).X0;
                    Handler handler = (Handler) bc0Var.f6535b;
                    if (handler != null) {
                        handler.post(new ex1(bc0Var, hw1Var, 1));
                    }
                }
                break;
            case 26:
                ux1 ux1Var2 = (ux1) obj;
                zx1 zx1Var = ux1Var2.f13708b;
                if (ux1Var2.equals(zx1Var.f15835h) && zx1Var.f15838l != null) {
                    wx1 wx1Var = zx1Var.f15840n;
                    int i10 = wx1Var.f14345b;
                    if (i10 != -1) {
                        long j = ((dx1) wx1Var.f14348e).f7452d / i10;
                        px1 px1Var = zx1Var.f15844r;
                        px1Var.getClass();
                        jV = zr0.v(px1Var.f11768a.getSampleRate(), j);
                    } else {
                        jV = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - zx1Var.V;
                    fl0 fl0Var2 = zx1Var.f15838l;
                    int i11 = ((dx1) zx1Var.f15840n.f14348e).f7452d;
                    bc0 bc0Var2 = ((by1) fl0Var2.f8039b).X0;
                    long jT = zr0.t(jV);
                    Handler handler2 = (Handler) bc0Var2.f6535b;
                    if (handler2 != null) {
                        handler2.post(new ex1(bc0Var2, i11, jT, jElapsedRealtime));
                    }
                }
                break;
            case 27:
                ux1 ux1Var3 = (ux1) obj;
                zx1 zx1Var2 = ux1Var3.f13708b;
                if (ux1Var3.equals(zx1Var2.f15835h) && zx1Var2.N) {
                    zx1Var2.O = true;
                }
                break;
            case 28:
                ((ux1) obj).a();
                break;
        }
    }
}
