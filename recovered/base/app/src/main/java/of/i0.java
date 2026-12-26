package of;

import android.content.res.Configuration;
import android.view.View;
import ef.c1;
import j0.a5;
import j0.i1;
import j0.k1;
import j0.t1;
import java.util.Locale;
import l0.i2;
import t1.n0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f28711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a5 f28712b;

    static {
        long j = k.f28729f;
        long j10 = k.f28731h;
        long j11 = k.f28732i;
        long j12 = k.j;
        long j13 = k.f28737o;
        long j14 = k.f28724a;
        long j15 = k.f28738p;
        long j16 = k.f28735m;
        long j17 = k.f28736n;
        long j18 = k.f28742t;
        long j19 = k.f28725b;
        long j20 = k.f28726c;
        long j21 = k.f28743u;
        long j22 = k.f28727d;
        long j23 = k.f28739q;
        long j24 = k.f28741s;
        i2 i2Var = k1.f24278a;
        f28711a = new i1(j, j10, j11, j12, k0.b.f25177b, j13, j14, j15, j13, j16, j14, j17, j16, j14, j18, j19, j18, j20, j21, j, k0.b.f25178c, k0.b.f25176a, j23, j14, j24, j23, j22, j22, k0.b.f25179d, k0.b.f25180e, k0.b.f25181f, j19, j20, j20, j19, j14);
        c0.d dVarA = c0.e.a(0);
        f28712b = new a5(dVarA, dVarA, dVarA, dVarA, dVarA);
    }

    public static final void a(boolean z2, t0.a aVar, l0.o oVar, int i4) {
        t0.a aVar2;
        l0.o oVar2;
        oVar.X(637785767);
        if ((i4 & 17) == 16 && oVar.E()) {
            oVar.Q();
            aVar2 = aVar;
            oVar2 = oVar;
        } else {
            View view = (View) oVar.l(n0.f32621f);
            if (view.isInEditMode()) {
                oVar.W(-659051685);
                oVar.s(false);
            } else {
                oVar.W(-659349595);
                oVar.W(5004770);
                boolean zI = oVar.i(view);
                Object objM = oVar.M();
                if (zI || objM == l0.k.f26310a) {
                    objM = new jf.g(view, 1);
                    oVar.i0(objM);
                }
                oVar.s(false);
                l0.p.j((kg.a) objM, oVar);
                oVar.s(false);
            }
            Locale locale = ((Configuration) oVar.l(n0.f32616a)).getLocales().get(0);
            kotlin.jvm.internal.m.e(locale, "get(...)");
            aVar2 = aVar;
            oVar2 = oVar;
            t1.j(f28711a, f28712b, !j0.f28720b.contains(locale.getLanguage()) ? j0.f28721c : j0.f28723e, aVar2, oVar2, 3126);
            z2 = true;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new c1(z2, aVar2, i4);
        }
    }
}
