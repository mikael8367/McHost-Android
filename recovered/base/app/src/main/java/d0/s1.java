package d0;

import android.graphics.Typeface;
import android.text.Spannable;
import bf.e3;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19204c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1(int i4, Object obj, Object obj2) {
        super(3);
        this.f19202a = i4;
        this.f19203b = obj;
        this.f19204c = obj2;
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        switch (this.f19202a) {
            case 0:
                l0.o oVar = (l0.o) obj2;
                ((Number) obj3).intValue();
                w.k kVar = (w.k) this.f19204c;
                oVar.W(-102778667);
                oVar.W(773894976);
                oVar.W(-492369756);
                Object objM = oVar.M();
                l0.o0 o0Var = l0.k.f26310a;
                if (objM == o0Var) {
                    objM = s.f0.s(l0.p.A(oVar), oVar);
                }
                oVar.s(false);
                zg.d dVar = ((l0.w) objM).f26446a;
                Object objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar, false);
                if (objH == o0Var) {
                    objH = l0.p.M(null, l0.o0.f26392e);
                    oVar.i0(objH);
                }
                oVar.s(false);
                l0.t0 t0Var = (l0.t0) objH;
                l0.t0 t0VarR = l0.p.R((x) this.f19203b, oVar);
                oVar.W(-585649902);
                boolean zG = oVar.g(t0Var) | oVar.g(kVar);
                Object objM2 = oVar.M();
                if (zG || objM2 == o0Var) {
                    objM2 = new af.x1(10, t0Var, kVar);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                l0.p.e(kVar, (kg.c) objM2, oVar);
                w.k kVar2 = (w.k) this.f19204c;
                x0.o oVarA = n1.x.a(x0.l.f35300a, kVar2, new af.u1(dVar, t0Var, kVar2, t0VarR, (ag.c) null));
                oVar.s(false);
                return oVarA;
            case 1:
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar2.W(759876635);
                ?? r10 = (kotlin.jvm.internal.n) this.f19203b;
                Object objC = t.f.c(-1589795249, -492369756, oVar2);
                l0.o0 o0Var2 = l0.k.f26310a;
                if (objC == o0Var2) {
                    objC = l0.p.D(r10);
                    oVar2.i0(objC);
                }
                oVar2.s(false);
                h2 h2Var = (h2) objC;
                oVar2.W(-492369756);
                Object objM3 = oVar2.M();
                if (objM3 == o0Var2) {
                    objM3 = new t.b(new c1.c(((c1.c) h2Var.getValue()).f2940a), f0.s0.f21443b, new c1.c(f0.s0.f21444c), 8);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                t.b bVar = (t.b) objM3;
                l0.p.h(vf.r.f34459a, new a0.j(h2Var, bVar, (ag.c) null, 23), oVar2);
                t.i iVar = bVar.f32329c;
                oVar2.s(false);
                kg.c cVar = (kg.c) this.f19204c;
                oVar2.W(1714568984);
                boolean zG2 = oVar2.g(iVar);
                Object objM4 = oVar2.M();
                if (zG2 || objM4 == o0Var2) {
                    objM4 = new f0.q0(iVar, 0);
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                x0.o oVar3 = (x0.o) cVar.invoke((kg.a) objM4);
                oVar2.s(false);
                return oVar3;
            case 2:
                a2.v vVar = (a2.v) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                Spannable spannable = (Spannable) this.f19203b;
                e3 e3Var = (e3) this.f19204c;
                f2.i iVar2 = vVar.f131f;
                f2.s sVar = vVar.f128c;
                if (sVar == null) {
                    sVar = f2.s.f21564e;
                }
                f2.o oVar4 = vVar.f129d;
                int i4 = oVar4 != null ? oVar4.f21558a : 0;
                f2.p pVar = vVar.f130e;
                int i10 = pVar != null ? pVar.f21559a : 1;
                i2.c cVar2 = (i2.c) e3Var.f2426b;
                f2.e0 e0VarB = ((f2.j) cVar2.f23606e).b(iVar2, sVar, i4, i10);
                if (e0VarB instanceof f2.d0) {
                    Object obj4 = ((f2.d0) e0VarB).f21538a;
                    kotlin.jvm.internal.m.d(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    bf.x0 x0Var = new bf.x0(e0VarB, cVar2.F);
                    cVar2.F = x0Var;
                    Object obj5 = x0Var.f2797d;
                    kotlin.jvm.internal.m.d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                spannable.setSpan(new d2.b(typeface, 1), iIntValue, iIntValue2, 33);
                return vf.r.f34459a;
            default:
                l0.o oVar5 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar5.W(-353972293);
                u.q0 q0Var = (u.q0) this.f19203b;
                if (q0Var == null) {
                    q0Var = u.y.f33186c;
                }
                u.r0 r0VarA = q0Var.a((w.k) this.f19204c, oVar5);
                oVar5.W(1157296644);
                boolean zG3 = oVar5.g(r0VarA);
                Object objM5 = oVar5.M();
                if (zG3 || objM5 == l0.k.f26310a) {
                    objM5 = new u.t0(r0VarA);
                    oVar5.i0(objM5);
                }
                oVar5.s(false);
                u.t0 t0Var2 = (u.t0) objM5;
                oVar5.s(false);
                return t0Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s1(kg.a aVar, kg.c cVar) {
        super(3);
        this.f19202a = 1;
        this.f19203b = (kotlin.jvm.internal.n) aVar;
        this.f19204c = cVar;
    }
}
