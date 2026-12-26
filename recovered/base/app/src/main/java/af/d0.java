package af;

import cf.ae;
import cf.m7;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import j0.a7;
import j0.y5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f497b;

    public /* synthetic */ d0(Object obj, int i4) {
        this.f496a = i4;
        this.f497b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f496a) {
            case 0:
                c3 c3Var = (c3) this.f497b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.g(n3.b(c3Var.f488e), c3Var.f487d + ", X " + ((int) Math.floor(c3Var.f489f)) + ", Z " + ((int) Math.floor(c3Var.f490g)), androidx.compose.foundation.layout.c.l(x0.l.f35300a, 30), of.k.f28729f, oVar, 3456, 0);
                }
                return vf.r.f34459a;
            case 1:
                ((Integer) obj2).getClass();
                c.a((n2) this.f497b, (l0.o) obj, l0.p.X(1));
                break;
            case 2:
                bf.e eVar = (bf.e) this.f497b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{eVar.f2405b}, R.string.hr_leave_title, "Remove %1$s?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 3:
                ((ServerProcess) this.f497b).u0("The earlier server process did not stop in " + (((Long) obj2).longValue() / ((long) 1000)) + "s; forcing it to stop (" + wf.m.s0((List) obj, null, null, null, null, 63) + ").");
                break;
            case 4:
                ((Integer) obj2).getClass();
                ef.a.a((ef.h) this.f497b, (l0.o) obj, l0.p.X(1));
                break;
            case 5:
                ef.q1 q1Var = (ef.q1) this.f497b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    a7.b("." + q1Var.f21097k, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                }
                return vf.r.f34459a;
            case 6:
                kg.e eVar2 = (kg.e) this.f497b;
                File f10 = (File) obj;
                IOException e10 = (IOException) obj2;
                kotlin.jvm.internal.m.f(f10, "f");
                kotlin.jvm.internal.m.f(e10, "e");
                if (eVar2.invoke(f10, e10) != hg.o.f23462a) {
                    return vf.r.f34459a;
                }
                throw new hg.p(f10, null, null);
            case 7:
                t1.r0 r0Var = (t1.r0) this.f497b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(5004770);
                    boolean zI = oVar4.i(r0Var);
                    Object objM = oVar4.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new kf.j0(r0Var, 0);
                        oVar4.i0(objM);
                    }
                    oVar4.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, kf.i0.f25996z, oVar4, 805306368, 510);
                }
                return vf.r.f34459a;
            case 8:
                y5 y5Var = (y5) this.f497b;
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    j0.t1.p(y5Var, null, null, oVar5, 6);
                }
                return vf.r.f34459a;
            case 9:
                gf.i iVar = (gf.i) this.f497b;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    oVar6.W(5004770);
                    boolean zI2 = oVar6.i(iVar);
                    Object objM2 = oVar6.M();
                    if (zI2 || objM2 == l0.k.f26310a) {
                        objM2 = new lf.g0(iVar, 0);
                        oVar6.i0(objM2);
                    }
                    oVar6.s(false);
                    j0.t1.i((kg.a) objM2, null, false, null, null, lf.q.f27411t, oVar6, 196608, 30);
                }
                return vf.r.f34459a;
            case 10:
                ((Integer) obj2).getClass();
                lf.x.Z((m7) this.f497b, x0.l.f35300a, (l0.o) obj, l0.p.X(1));
                break;
            case 11:
                gf.u uVar = (gf.u) this.f497b;
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    oVar7.W(5004770);
                    boolean zI3 = oVar7.i(uVar);
                    Object objM3 = oVar7.M();
                    if (zI3 || objM3 == l0.k.f26310a) {
                        objM3 = new androidx.room.h0(0, uVar, gf.u.class, "closeDetail", "closeDetail()V", 0, 13);
                        oVar7.i0(objM3);
                    }
                    oVar7.s(false);
                    of.f0.o((kg.a) ((qg.e) objM3), null, false, null, null, null, null, lf.q.P0, oVar7, 805306368, 510);
                }
                return vf.r.f34459a;
            case 12:
                ae aeVar = (ae) this.f497b;
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    a7.b(aeVar.f3231a.f3801c, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar8, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 13:
                cf.l0 l0Var = (cf.l0) this.f497b;
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    a7.b(l0Var.f4186a.f4096c, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 14:
                cf.i0 i0Var = (cf.i0) this.f497b;
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{i0Var.f3948c}, R.string.t_436e1a0422, "Remove %1$s?"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 15:
                ((Integer) obj2).getClass();
                lf.x.K0((ArrayList) this.f497b, (l0.o) obj, l0.p.X(1));
                break;
            case 16:
                char[] cArr = (char[]) this.f497b;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.m.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iR0 = sg.k.r0(DelimitedRangesSequence, cArr, iIntValue, false);
                if (iR0 < 0) {
                    return null;
                }
                return new vf.g(Integer.valueOf(iR0), 1);
            default:
                yg.s sVar = (yg.s) this.f497b;
                int iIntValue2 = ((Integer) obj).intValue();
                ag.f fVar = (ag.f) obj2;
                ag.g key = fVar.getKey();
                ag.f fVar2 = sVar.f36647b.get(key);
                if (key == ug.h1.f33558a) {
                    ug.i1 i1Var = (ug.i1) fVar2;
                    ug.i1 parent = (ug.i1) fVar;
                    while (true) {
                        if (parent == null) {
                            parent = null;
                        } else if (parent != i1Var && (parent instanceof zg.q)) {
                            ug.p pVar = (ug.p) ug.t1.f33602b.get((zg.q) parent);
                            parent = pVar != null ? pVar.getParent() : null;
                        }
                    }
                    if (parent != i1Var) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + i1Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (i1Var != null) {
                        iIntValue2++;
                    }
                } else if (fVar != fVar2) {
                    iIntValue2 = Integer.MIN_VALUE;
                } else {
                    iIntValue2++;
                }
                return Integer.valueOf(iIntValue2);
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ d0(Object obj, int i4, int i10) {
        this.f496a = i10;
        this.f497b = obj;
    }
}
