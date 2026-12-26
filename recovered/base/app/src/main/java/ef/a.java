package ef;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f20880a = new t0.a(1353401789, new bf.b(10), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f20881b = new t0.a(1991523302, new bf.b(11), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f20882c = new t0.a(1083107312, new bf.c(10), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f20883d = new t0.a(479550463, new bf.c(11), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f20884e = new t0.a(-1608927613, new bf.b(12), false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0.a f20885f = new t0.a(-115015164, new bf.b(13), false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0.a f20886g = new t0.a(-1029518483, new bf.c(12), false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t0.a f20887h = new t0.a(1395567253, new bf.c(13), false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t0.a f20888i = new t0.a(731386548, new bf.c(14), false);
    public static final t0.a j = new t0.a(105829984, new bf.c(15), false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t0.a f20889k = new t0.a(291257752, new bf.c(17), false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t0.a f20890l = new t0.a(43788469, new bf.c(18), false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t0.a f20891m = new t0.a(1587712666, new bf.c(19), false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t0.a f20892n = new t0.a(-1850220420, new bf.c(20), false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final t0.a f20893o = new t0.a(1988470840, new bf.c(21), false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t0.a f20894p = new t0.a(-1286937155, new bf.c(22), false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t0.a f20895q = new t0.a(750169626, new bf.c(23), false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t0.a f20896r = new t0.a(-1814923918, new bf.c(24), false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t0.a f20897s = new t0.a(564459410, new bf.b(14), false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t0.a f20898t = new t0.a(-1297597953, new bf.c(16), false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f20899u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f20900v = 0;

    public static final void a(h hVar, l0.o oVar, int i4) {
        oVar.X(462212922);
        int i10 = (oVar.g(hVar) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            t1.y0 y0Var = (t1.y0) oVar.l(t1.c1.f32533d);
            oVar.W(-1633490746);
            int i11 = i10 & 14;
            boolean zI = oVar.i(y0Var) | (i11 == 4);
            Object objM = oVar.M();
            Object obj = l0.k.f26310a;
            if (zI || objM == obj) {
                objM = new e(y0Var, hVar, 1);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.t1.i((kg.a) objM, null, false, null, null, f20880a, oVar, 196608, 30);
            oVar.W(-1633490746);
            boolean zI2 = oVar.i(context) | (i11 == 4);
            Object objM2 = oVar.M();
            if (zI2 || objM2 == obj) {
                objM2 = new f(context, hVar, 1);
                oVar.i0(objM2);
            }
            oVar.s(false);
            j0.t1.i((kg.a) objM2, null, false, null, null, f20881b, oVar, 196608, 30);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.d0(hVar, i4, 4);
        }
    }

    public static final void b(q1 s3, kg.c onBuy, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(s3, "s");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        oVar.X(463486242);
        if ((((oVar.i(s3) ? 4 : 2) | i4 | (oVar.i(onBuy) ? 32 : 16)) & 19) == 18 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            p1.x(0L, t0.f.b(oVar, 841034918, new b(s3, onBuy, 0)), oVar2, 48, 1);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c(s3, onBuy, i4, 0);
        }
    }

    public static final void c(h gift, kg.a onClose, l0.o oVar, int i4) {
        kotlin.jvm.internal.m.f(gift, "gift");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        oVar.X(581724600);
        int i10 = i4 | (oVar.g(gift) ? 4 : 2) | (oVar.i(onClose) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            Context context = (Context) oVar.l(t1.n0.f32617b);
            t1.y0 y0Var = (t1.y0) oVar.l(t1.c1.f32533d);
            j0.w.a(onClose, t0.f.b(oVar, -1795697664, new af.a1(6, context, gift)), null, t0.f.b(oVar, 1192127234, new af.y0(4, onClose)), f20884e, f20885f, t0.f.b(oVar, 1378897285, new af.a1(7, gift, y0Var)), of.h0.a(20), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i10 >> 3) & 14) | 102460464, 0, 15876);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.a1(gift, onClose, i4, 8);
        }
    }

    public static final void d(List gifts, l0.o oVar, int i4) {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(gifts, "gifts");
        oVar.X(-238169631);
        if ((((oVar.i(gifts) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            p1.x(0L, t0.f.b(oVar, 1143364061, new af.d1(1, gifts)), oVar2, 48, 1);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new g(i4, gifts);
        }
    }

    public static final String e(String productId) {
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(productId, "productId");
        if (productId.equals("gift_month")) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.gift_month);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                String str = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str != null) {
                    return str;
                }
            }
            return "30 days of Premium";
        }
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI = context2.getString(R.string.gift_week);
            } catch (Throwable th3) {
                objI = n5.i(th3);
            }
            String str2 = (String) (objI instanceof vf.h ? null : objI);
            if (str2 != null) {
                return str2;
            }
        }
        return "7 days of Premium";
    }

    public static final void f(Context context, h gift) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            List list = i.f20983a;
            kotlin.jvm.internal.m.f(gift, "gift");
            Integer numValueOf = Integer.valueOf(gift.f20973c);
            String str = gift.f20971a;
            sg.i iVar = qf.k0.f30762a;
            intent.putExtra("android.intent.extra.TEXT", qf.c.b(new Object[]{numValueOf, str, "https://play.google.com/store/apps/details?id=com.fatfrog.mchost&referrer=" + Uri.encode("mchost_ref=".concat(sg.r.V(str, "-", "")))}, R.string.gift_share, "I got you %1$s days of McHost Premium! Open McHost › Profile › Redeem code and enter %2$s (valid for 12 months): %3$s"));
            context.startActivity(Intent.createChooser(intent, null));
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }
}
