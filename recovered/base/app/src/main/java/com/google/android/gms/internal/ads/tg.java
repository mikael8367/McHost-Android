package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tg extends bh {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile Long f13237i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile String f13238k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile Long f13240m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile String f13242o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile Long f13244q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f13246h;
    public static final Object j = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f13239l = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Object f13241n = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f13243p = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f13245r = new Object();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tg(hg hgVar, String str, String str2, zd zdVar, int i4, int i10, int i11) {
        super(hgVar, str, str2, zdVar, i4, i10);
        this.f13246h = i11;
    }

    private final void b() {
        zd zdVar = this.f6569d;
        zdVar.c();
        ((ne) zdVar.f6964b).M0(-1L);
        zdVar.c();
        ((ne) zdVar.f6964b).N0(-1L);
        int[] iArr = (int[]) this.f6570e.invoke(null, this.f6566a.f8636a);
        synchronized (zdVar) {
            long j10 = iArr[0];
            zdVar.c();
            ((ne) zdVar.f6964b).M0(j10);
            long j11 = iArr[1];
            zdVar.c();
            ((ne) zdVar.f6964b).N0(j11);
            int i4 = iArr[2];
            if (i4 != Integer.MIN_VALUE) {
                zdVar.c();
                ((ne) zdVar.f6964b).d0(i4);
            }
        }
    }

    private final void c() {
        if (f13238k == null) {
            synchronized (f13239l) {
                try {
                    if (f13238k == null) {
                        f13238k = (String) this.f6570e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            String str = f13238k;
            zdVar.c();
            ((ne) zdVar.f6964b).m0(str);
        }
    }

    private final void d() {
        if (f13240m == null) {
            synchronized (f13241n) {
                try {
                    if (f13240m == null) {
                        f13240m = (Long) this.f6570e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            long jLongValue = f13240m.longValue();
            zdVar.c();
            ((ne) zdVar.f6964b).V0(jLongValue);
        }
    }

    private final void e() {
        zd zdVar = this.f6569d;
        zdVar.c();
        ((ne) zdVar.f6964b).J0("E");
        if (f13242o == null) {
            synchronized (f13243p) {
                try {
                    if (f13242o == null) {
                        f13242o = (String) this.f6570e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zd zdVar2 = this.f6569d;
        synchronized (zdVar2) {
            String str = f13242o;
            zdVar2.c();
            ((ne) zdVar2.f6964b).J0(str);
        }
    }

    private final void f() {
        Boolean bool = (Boolean) v7.r.f34166e.f34169c.a(yl.Z3);
        bool.getClass();
        String str = (String) this.f6570e.invoke(null, this.f6566a.f8636a, bool);
        yf yfVar = new yf(17);
        yfVar.f14857o0 = -1L;
        yfVar.f14858p0 = -1L;
        HashMap mapV = yv0.v(str);
        if (mapV != null) {
            yfVar.f14857o0 = ((Long) mapV.get(0)).longValue();
            yfVar.f14858p0 = ((Long) mapV.get(1)).longValue();
        }
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            long j10 = yfVar.f14857o0;
            zdVar.c();
            ((ne) zdVar.f6964b).L0(j10);
            long j11 = yfVar.f14858p0;
            zdVar.c();
            ((ne) zdVar.f6964b).e0(j11);
        }
    }

    private final void g() {
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            String str = (String) this.f6570e.invoke(null, null);
            eg egVar = new eg(17);
            HashMap mapV = yv0.v(str);
            if (mapV != null) {
                egVar.f7643o0 = (Long) mapV.get(0);
                egVar.f7644p0 = (Long) mapV.get(1);
            }
            long jLongValue = egVar.f7643o0.longValue();
            zdVar.c();
            ((ne) zdVar.f6964b).T(jLongValue);
            long jLongValue2 = egVar.f7644p0.longValue();
            zdVar.c();
            ((ne) zdVar.f6964b).U(jLongValue2);
        }
    }

    private final void h() {
        if (f13244q == null) {
            synchronized (f13245r) {
                try {
                    if (f13244q == null) {
                        f13244q = (Long) this.f6570e.invoke(null, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            long jLongValue = f13244q.longValue();
            zdVar.c();
            ((ne) zdVar.f6964b).E(jLongValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() throws InvocationTargetException {
        switch (this.f13246h) {
            case 0:
                if (f13237i == null) {
                    synchronized (j) {
                        try {
                            if (f13237i == null) {
                                f13237i = (Long) this.f6570e.invoke(null, null);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                zd zdVar = this.f6569d;
                synchronized (zdVar) {
                    long jLongValue = f13237i.longValue();
                    zdVar.c();
                    ((ne) zdVar.f6964b).N(jLongValue);
                    break;
                }
                return;
            case 1:
                c();
                return;
            case 2:
                d();
                return;
            case 3:
                e();
                return;
            case 4:
                h();
                return;
            case 5:
                String str = (String) this.f6570e.invoke(null, null);
                zd zdVar2 = this.f6569d;
                synchronized (zdVar2) {
                    zdVar2.c();
                    ((ne) zdVar2.f6964b).r0(str);
                    break;
                }
                return;
            case 6:
                zd zdVar3 = this.f6569d;
                zdVar3.c();
                ((ne) zdVar3.f6964b).S(3);
                try {
                    int i4 = ((Boolean) this.f6570e.invoke(null, this.f6566a.f8636a)).booleanValue() ? 2 : 1;
                    zdVar3.c();
                    ((ne) zdVar3.f6964b).S(i4);
                    return;
                } catch (InvocationTargetException e10) {
                    if (!(e10.getTargetException() instanceof Settings.SettingNotFoundException)) {
                        throw e10;
                    }
                    return;
                }
            case 7:
                b();
                return;
            case 8:
                int i10 = ((Boolean) this.f6570e.invoke(null, this.f6566a.f8636a)).booleanValue() ? 2 : 1;
                zd zdVar4 = this.f6569d;
                zdVar4.c();
                ((ne) zdVar4.f6964b).l0(i10);
                return;
            case 9:
                zd zdVar5 = this.f6569d;
                zdVar5.c();
                ((ne) zdVar5.f6964b).P0(-1L);
                long jLongValue2 = ((Long) this.f6570e.invoke(null, this.f6566a.f8636a)).longValue();
                zdVar5.c();
                ((ne) zdVar5.f6964b).P0(jLongValue2);
                return;
            case 10:
                f();
                return;
            case 11:
                zd zdVar6 = this.f6569d;
                try {
                    int i11 = ((Boolean) this.f6570e.invoke(null, this.f6566a.f8636a)).booleanValue() ? 2 : 1;
                    zdVar6.c();
                    ((ne) zdVar6.f6964b).k0(i11);
                    return;
                } catch (InvocationTargetException unused) {
                    zdVar6.c();
                    ((ne) zdVar6.f6964b).k0(3);
                    return;
                }
            case 12:
                g();
                return;
            default:
                zd zdVar7 = this.f6569d;
                zdVar7.h(3);
                boolean zBooleanValue = ((Boolean) this.f6570e.invoke(null, this.f6566a.f8636a)).booleanValue();
                synchronized (zdVar7) {
                    try {
                        if (zBooleanValue) {
                            zdVar7.h(2);
                        } else {
                            zdVar7.h(1);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(hg hgVar, zd zdVar, int i4, int i10) {
        super(hgVar, "eyBYeoGjEgfxCFt0zBq150mjeuYBZZfRFjwfGjyxK5zsnU3NgxYxzLWRWzJttpW0", "PgfPBTz/xAC8BcaE7LzXUISk9rXlu5fG+DY0yfrGG7A=", zdVar, i4, 44);
        this.f13246h = i10;
        switch (i10) {
            case 2:
                super(hgVar, "/JTivgRoct9ikgssPIiQVzCI0kNPYiayO78jO5/dem1ZrF7Yt5UwETss7pIj1ois", "vigwgBhnlQhzvrsrA0nJteS1TlzLnPhKS3FDHvdvPUw=", zdVar, i4, 22);
                break;
            case 3:
                super(hgVar, "2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", zdVar, i4, 1);
                break;
            case 4:
                super(hgVar, "a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", zdVar, i4, 33);
                break;
            case 5:
                super(hgVar, "3AhSPry/E1fYNbnF2O83WMVkZBW0B8/z3oPj99Oii/90cvunh/rZO+lax0shEYak", "OKFACVZrXxQ1sI0SAr7pfIH1wzltllJwYiKIbizZ+ng=", zdVar, i4, 89);
                break;
            case 6:
                super(hgVar, "FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", zdVar, i4, 49);
                break;
            case 7:
                super(hgVar, "fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", zdVar, i4, 5);
                break;
            case 8:
            default:
                break;
            case 9:
                super(hgVar, "iRn9mXRBQFygYtwSEOdoYDhrSS0taZLlsRBLj4dS5mtUOXsnmQdi372xgnOVvbyG", "y6ljlrSa0fq6gt6x8YEbpSYBGVIsTMQBTIn4PX93OQU=", zdVar, i4, 12);
                break;
            case 10:
                super(hgVar, "oV5C//Ksoskol477gFUb2RWueLgQXI+NjeJFuX7QNxfQYH3xMswhWcYG8FvnmINo", "Gm5Esq6QJvfaQzK+JcnYzv9G4I8+p+Ggtol6TUc2QQc=", zdVar, i4, 3);
                break;
            case 11:
                super(hgVar, "jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", zdVar, i4, 73);
                break;
            case 12:
                super(hgVar, "yqbsjshUWeXWCmXix2S4X8f061MbNeryT6W/PbupOEHLPKjx/EpzXhDLNyWloRp7", "cftsF+P0KaORnSr1rqTMLuenqLHeL16vZ1HXshLqxJc=", zdVar, i4, 51);
                break;
            case 13:
                super(hgVar, "O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", zdVar, i4, 48);
                break;
        }
    }
}
