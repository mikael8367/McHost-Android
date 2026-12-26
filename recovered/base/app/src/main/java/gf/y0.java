package gf;

import com.unity3d.ads.metadata.MediationMetaData;
import io.github.ladysnake.pal.AbilitySource;
import java.util.ArrayList;
import java.util.Set;
import lf.g4;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22852b;

    public /* synthetic */ y0(l2 l2Var, int i4) {
        this.f22851a = i4;
        this.f22852b = l2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        int i4 = this.f22851a;
        String str2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        l0.o0 o0Var = l0.k.f26310a;
        int i10 = 0;
        vf.r rVar = vf.r.f34459a;
        l2 l2Var = this.f22852b;
        switch (i4) {
            case 0:
                String route = (String) obj;
                JSONObject body = (JSONObject) obj2;
                Set set = l2.Q1;
                kotlin.jvm.internal.m.f(route, "route");
                kotlin.jvm.internal.m.f(body, "body");
                xg.h1 h1Var = l2Var.P;
                switch (route) {
                    case "cmd":
                        String strOptString = body.optString("cmd");
                        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                        String strT0 = sg.k.T0(256, sg.k.V0(strOptString).toString());
                        if (strT0.length() > 0) {
                            while (i10 < strT0.length()) {
                                if (!Character.isISOControl(strT0.charAt(i10))) {
                                    i10++;
                                }
                            }
                            n4.a aVarJ = androidx.lifecycle.t0.j(l2Var);
                            bh.e eVar = ug.p0.f33590a;
                            ug.e0.D(aVarJ, zg.n.f37547a, null, new af.w((Object) l2Var, (Object) strT0, (ag.c) (objArr == true ? 1 : 0), 16), 2);
                        }
                        return new JSONObject().put("ok", true);
                    case "stop":
                        n4.a aVarJ2 = androidx.lifecycle.t0.j(l2Var);
                        bh.e eVar2 = ug.p0.f33590a;
                        ug.e0.D(aVarJ2, zg.n.f37547a, null, new j2(l2Var, objArr2 == true ? 1 : 0, i10), 2);
                        return new JSONObject().put("ok", true);
                    case "start":
                        String str3 = (String) l2Var.N.getValue();
                        if (str3 == null) {
                            xe.g gVar = (xe.g) h1Var.getValue();
                            if (gVar != null) {
                                str2 = gVar.f35954a;
                            }
                        } else {
                            str2 = str3;
                        }
                        if (str2 != null) {
                            l2Var.b0(str2, false);
                        }
                        return new JSONObject().put("ok", true);
                    case "state":
                        long jOptLong = body.optLong("after", 0L);
                        xe.j jVar = (xe.j) l2Var.E.getValue();
                        xe.i iVar = (xe.i) l2Var.C.getValue();
                        JSONArray jSONArray = new JSONArray();
                        Iterable iterable = (Iterable) l2Var.G.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : iterable) {
                            if (((xe.b) obj3).f35940d > jOptLong) {
                                arrayList.add(obj3);
                            }
                        }
                        for (xe.b bVar : wf.m.J0(300, arrayList)) {
                            jSONArray.put(new JSONObject().put("id", bVar.f35940d).put("t", sg.k.T0(AbilitySource.FREE, bVar.f35937a)));
                        }
                        JSONObject jSONObject = new JSONObject();
                        xe.g gVar2 = (xe.g) h1Var.getValue();
                        if (gVar2 == null || (str = gVar2.f35955b) == null) {
                            str = "McHost";
                        }
                        return jSONObject.put(MediationMetaData.KEY_NAME, str).put("state", iVar.name()).put("running", iVar == xe.i.f35982c).put("players", jVar.f35989e).put("ram", (int) jVar.f35986b).put("lines", jSONArray);
                    default:
                        return null;
                }
            case 1:
                ((Integer) obj2).getClass();
                c3.h(l2Var, (l0.o) obj, l0.p.X(1));
                return rVar;
            case 2:
                ((Integer) obj2).getClass();
                c3.h(l2Var, (l0.o) obj, l0.p.X(1));
                return rVar;
            case 3:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    ef.p1.A(l2Var, null, oVar, 0);
                }
                return rVar;
            case 4:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(5004770);
                    boolean zI = oVar2.i(l2Var);
                    Object objM = oVar2.M();
                    if (zI || objM == o0Var) {
                        objM = new s2(l2Var, 20);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM, null, false, null, null, null, null, kf.i0.f25985o, oVar2, 805306368, 510);
                }
                return rVar;
            case 5:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(5004770);
                    boolean zI2 = oVar3.i(l2Var);
                    Object objM2 = oVar3.M();
                    if (zI2 || objM2 == o0Var) {
                        objM2 = new s2(l2Var, 8);
                        oVar3.i0(objM2);
                    }
                    oVar3.s(false);
                    of.f0.o((kg.a) objM2, null, false, null, null, null, null, kf.i0.j, oVar3, 805306368, 510);
                }
                return rVar;
            case 6:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(5004770);
                    boolean zI3 = oVar4.i(l2Var);
                    Object objM3 = oVar4.M();
                    if (zI3 || objM3 == o0Var) {
                        objM3 = new s2(l2Var, 10);
                        oVar4.i0(objM3);
                    }
                    oVar4.s(false);
                    x.u0 u0Var = j0.n0.f24398a;
                    of.f0.a((kg.a) objM3, null, false, null, j0.n0.a(of.k.f28729f, 0L, 0L, 0L, oVar4, 14), null, null, kf.i0.f25990t, oVar4, 805306368, 494);
                }
                return rVar;
            case 7:
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    oVar5.W(5004770);
                    boolean zI4 = oVar5.i(l2Var);
                    Object objM4 = oVar5.M();
                    if (zI4 || objM4 == o0Var) {
                        objM4 = new s2(l2Var, 15);
                        oVar5.i0(objM4);
                    }
                    oVar5.s(false);
                    of.f0.o((kg.a) objM4, null, false, null, null, null, null, kf.i0.f25991u, oVar5, 805306368, 510);
                }
                return rVar;
            case 8:
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    oVar6.W(5004770);
                    boolean zI5 = oVar6.i(l2Var);
                    Object objM5 = oVar6.M();
                    if (zI5 || objM5 == o0Var) {
                        objM5 = new s2(l2Var, 18);
                        oVar6.i0(objM5);
                    }
                    oVar6.s(false);
                    of.f0.o((kg.a) objM5, null, false, null, null, null, null, kf.i0.f25982l, oVar6, 805306368, 510);
                }
                return rVar;
            case 9:
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    g4.b(l2Var, oVar7, 0);
                }
                return rVar;
            case 10:
                ((Integer) obj2).getClass();
                kf.h0.a(l2Var, (l0.o) obj, l0.p.X(1));
                return rVar;
            default:
                ((Integer) obj2).getClass();
                g4.b(l2Var, (l0.o) obj, l0.p.X(1));
                return rVar;
        }
    }

    public /* synthetic */ y0(l2 l2Var, int i4, int i10) {
        this.f22851a = i10;
        this.f22852b = l2Var;
    }
}
