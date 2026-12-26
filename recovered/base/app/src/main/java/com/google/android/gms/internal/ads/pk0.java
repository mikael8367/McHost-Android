package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pk0 implements bj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f11673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b30 f11674d;

    public /* synthetic */ pk0(Context context, Executor executor, b30 b30Var, int i4) {
        this.f11671a = i4;
        this.f11672b = context;
        this.f11673c = executor;
        this.f11674d = b30Var;
    }

    public static final void c(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) {
        try {
            ar0 ar0Var = (ar0) yi0Var.f14877b;
            v7.b3 b3Var = ((rq0) nq0Var.f10970a.f8039b).f12490d;
            try {
                ar0Var.f6316a.w1(hq0Var.f8768v.toString(), b3Var);
            } catch (Throwable th2) {
                throw new uq0(th2);
            }
        } catch (Exception e10) {
            String str = yi0Var.f14876a;
            int i4 = z7.z.f37050b;
            a8.m.g("Fail to load ad from adapter ".concat(String.valueOf(str)), e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final Object a(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) {
        switch (this.f11671a) {
            case 0:
                zq0 zq0Var = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                rd0 rd0Var = new rd0(new gj0(this, yi0Var, hq0Var, 1), null, 0);
                b30 b30Var = this.f11674d;
                a30 a30Var = new a30(b30Var.f6424c, b30Var.f6426d, zq0Var, rd0Var);
                ((w70) a30Var.f6121s0.zzb()).r1(new v30((ar0) yi0Var.f14877b, 0), this.f11673c);
                ((sj0) yi0Var.f14878c).j4((rk0) a30Var.N0.zzb());
                return a30Var.T();
            default:
                zq0 zq0Var2 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                rd0 rd0Var2 = new rd0(new bc0(this, yi0Var, hq0Var), null, 0);
                b30 b30Var2 = this.f11674d;
                a30 a30Var2 = new a30(b30Var2.f6424c, b30Var2.f6426d, zq0Var2, rd0Var2);
                ((w70) a30Var2.f6121s0.zzb()).r1(new v30((ar0) yi0Var.f14877b, 0), this.f11673c);
                y70 y70Var = (y70) a30Var2.f6128z0.zzb();
                i70 i70Var = (i70) a30Var2.A0.zzb();
                i80 i80Var = (i80) a30Var2.F0.zzb();
                y90 y90Var = (y90) a30Var2.L0.zzb();
                tj0 tj0Var = (tj0) yi0Var.f14878c;
                vk0 vk0Var = new vk0(this, i80Var, i70Var, y70Var, y90Var);
                synchronized (tj0Var) {
                    tj0Var.f13266a = vk0Var;
                }
                return a30Var2.T();
        }
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final void b(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws uq0 {
        switch (this.f11671a) {
            case 0:
                JSONObject jSONObject = hq0Var.f8768v;
                IInterface iInterface = yi0Var.f14878c;
                Object obj = yi0Var.f14877b;
                Context context = this.f11672b;
                try {
                    rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
                    r9 r9Var = rq0Var.f12501p;
                    v7.b3 b3Var = rq0Var.f12490d;
                    if (r9Var.f12355b == 3) {
                        ar0 ar0Var = (ar0) obj;
                        try {
                            ar0Var.f6316a.l1(new e9.b(context), b3Var, jSONObject.toString(), (ps) iInterface);
                            return;
                        } catch (Throwable th2) {
                            throw new uq0(th2);
                        }
                    }
                    ar0 ar0Var2 = (ar0) obj;
                    try {
                        ar0Var2.f6316a.e4(new e9.b(context), b3Var, jSONObject.toString(), (ps) iInterface);
                        return;
                    } catch (Throwable th3) {
                        throw new uq0(th3);
                    }
                } catch (Exception e10) {
                    String str = yi0Var.f14876a;
                    int i4 = z7.z.f37050b;
                    a8.m.g("Fail to load ad from adapter ".concat(String.valueOf(str)), e10);
                    return;
                }
                String str2 = yi0Var.f14876a;
                int i10 = z7.z.f37050b;
                a8.m.g("Fail to load ad from adapter ".concat(String.valueOf(str2)), e10);
                return;
            default:
                ar0 ar0Var3 = (ar0) yi0Var.f14877b;
                if (ar0Var3.a()) {
                    c(nq0Var, hq0Var, yi0Var);
                    return;
                }
                hx hxVar = new hx(18, this, nq0Var, hq0Var, yi0Var, false);
                IInterface iInterface2 = yi0Var.f14878c;
                tj0 tj0Var = (tj0) iInterface2;
                synchronized (tj0Var) {
                    tj0Var.f13268c = hxVar;
                }
                Context context2 = this.f11672b;
                rq0 rq0Var2 = (rq0) nq0Var.f10970a.f8039b;
                dw dwVar = (dw) iInterface2;
                String string = hq0Var.f8768v.toString();
                try {
                    ar0Var3.f6316a.q1(new e9.b(context2), rq0Var2.f12490d, dwVar, string);
                    return;
                } catch (Throwable th4) {
                    throw new uq0(th4);
                }
        }
    }
}
