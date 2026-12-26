package af;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import cf.he;
import cf.n5;
import cf.ne;
import cf.wa;
import cf.yc;
import com.fatfrog.mchost.R;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f817a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f822f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(n2 n2Var, p3 p3Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar) {
        super(2, cVar);
        this.f818b = n2Var;
        this.f819c = p3Var;
        this.f820d = t0Var;
        this.f821e = t0Var2;
        this.f822f = t0Var3;
        this.C = t0Var4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f817a) {
            case 0:
                return new s1((n2) this.f818b, (p3) this.f819c, (l0.t0) this.f820d, (l0.t0) this.f821e, (l0.t0) this.f822f, (l0.t0) this.C, cVar);
            case 1:
                s1 s1Var = new s1((ne) this.f819c, (we.b) this.f820d, (he) this.f821e, (wa) this.f822f, (xe.g) this.C, cVar);
                s1Var.f818b = obj;
                return s1Var;
            default:
                return new s1((l0.t0) this.f820d, (l0.t0) this.f821e, (l0.t0) this.f822f, (l0.t0) this.C, (l0.t0) this.f818b, (l0.t0) this.f819c, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f817a) {
            case 0:
                s1 s1Var = (s1) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                s1Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                return ((s1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                s1 s1Var2 = (s1) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                s1Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Double dN;
        Double dN2;
        JSONObject jSONObject;
        String str;
        String str2;
        String str3;
        Object obj2;
        Object objI;
        JSONArray jSONArrayOptJSONArray;
        String str4;
        Object objI2;
        String str5;
        Object objI3;
        switch (this.f817a) {
            case 0:
                n2 n2Var = (n2) this.f818b;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                ug.i1 i1Var = (ug.i1) ((l0.t0) this.f820d).getValue();
                if (i1Var != null) {
                    i1Var.cancel(null);
                }
                ((l0.t0) this.f821e).setValue(wf.t.f35060a);
                ((l0.t0) this.f822f).setValue(null);
                n2Var.f712d.evictAll();
                n2Var.f713e = "";
                p3 p3Var = (p3) this.f819c;
                if (p3Var != null) {
                    l0.t0 t0Var = (l0.t0) this.C;
                    x xVar = n2Var.f709a;
                    xVar.getClass();
                    StringBuilder sb2 = new StringBuilder("camera:");
                    sb2.append(p3Var.f756a);
                    sb2.append(':');
                    String strM = l.c.m(sb2, p3Var.f759d, ':');
                    SharedPreferences sharedPreferences = xVar.f913e;
                    String string = sharedPreferences.getString(strM + 'x', null);
                    double dDoubleValue = (string == null || (dN2 = sg.q.N(string)) == null) ? p3Var.f762g : dN2.doubleValue();
                    String string2 = sharedPreferences.getString(strM + 'z', null);
                    double dDoubleValue2 = (string2 == null || (dN = sg.q.N(string2)) == null) ? p3Var.f763h : dN.doubleValue();
                    t0Var.setValue(new o2(dDoubleValue, dDoubleValue2, cf.l3.m(sharedPreferences.getFloat(strM + "zoom", 6.0f), 1.0f, 32.0f), sharedPreferences.getBoolean(strM + "biomes", false)));
                }
                return vf.r.f34459a;
            case 1:
                wa waVar = (wa) this.f822f;
                we.b bVar = (we.b) this.f820d;
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                ne neVar = (ne) this.f819c;
                if (neVar != null && ((bVar == null || ((he) this.f821e) != null) && (jSONObject = (JSONObject) waVar.j.getValue()) != null)) {
                    xe.g gVar = (xe.g) this.C;
                    if (bVar == null || (str = bVar.f34972b) == null) {
                        str = neVar.f4434a;
                    }
                    if (bVar == null || (str2 = bVar.f34973c) == null) {
                        str2 = neVar.f4435b;
                    }
                    if (bVar == null || (str3 = bVar.f34976f) == null) {
                        str3 = neVar.f4442i;
                    }
                    String str6 = gVar.f35973u;
                    kotlin.jvm.internal.m.c(str6);
                    Integer num = gVar.A;
                    if (gVar.f35958e == xe.k.f35995a && gVar.E == null) {
                        String str7 = gVar.L;
                        if (str7 == null || !str7.equals("purpur")) {
                            str7 = null;
                        }
                        if (kotlin.jvm.internal.m.a(str7, "purpur")) {
                            num = null;
                        }
                    }
                    yc ycVar = yc.f5358a;
                    String str8 = gVar.f35973u;
                    kotlin.jvm.internal.m.c(str8);
                    int iE = yc.e(str8, gVar.C);
                    Map nativeHashes = (Map) waVar.f5185k.getValue();
                    if (Process.is64Bit()) {
                        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
                        kotlin.jvm.internal.m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                        if (kotlin.jvm.internal.m.a(wf.l.J(SUPPORTED_ABIS), "arm64-v8a")) {
                            obj2 = "arm64-v8a";
                        } else {
                            obj2 = "unknown";
                        }
                    } else {
                        obj2 = "unknown";
                    }
                    try {
                        objI = new Long(Os.sysconf(OsConstants._SC_PAGESIZE));
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    Object l10 = new Long(0L);
                    if (objI instanceof vf.h) {
                        objI = l10;
                    }
                    ((Number) objI).longValue();
                    kotlin.jvm.internal.m.f(nativeHashes, "nativeHashes");
                    if (wf.l.W(new Integer[]{1, 2}).contains(Integer.valueOf(jSONObject.optInt("schema"))) && obj2.equals("arm64-v8a") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("records")) != null && jSONArrayOptJSONArray.length() <= 10000) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                            if (jSONObjectOptJSONObject != null && kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("project"), str) && kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("version"), str2) && sg.r.R(jSONObjectOptJSONObject.optString("sha512"), str3) && kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("minecraft"), str6) && jSONObjectOptJSONObject.optInt("java") == iE && jSONObjectOptJSONObject.optBoolean("loadedAndRestarted") && kotlin.jvm.internal.m.a(jSONObjectOptJSONObject.optString("abi"), "arm64-v8a")) {
                                String strOptString = jSONObjectOptJSONObject.optString("device");
                                kotlin.jvm.internal.m.c(strOptString);
                                Pattern patternCompile = Pattern.compile("[A-Za-z0-9_. -]{1,60}");
                                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                if (!patternCompile.matcher(strOptString).matches()) {
                                    strOptString = null;
                                }
                                if (strOptString != null) {
                                    int iOptInt = jSONObjectOptJSONObject.optInt("paperBuild");
                                    Integer numValueOf = Integer.valueOf(iOptInt);
                                    if (iOptInt <= 0) {
                                        numValueOf = null;
                                    }
                                    long jOptLong = jSONObjectOptJSONObject.optLong("pageSize");
                                    Long lValueOf = Long.valueOf(jOptLong);
                                    if (!wf.l.W(new Long[]{4096L, 16384L}).contains(Long.valueOf(jOptLong))) {
                                        lValueOf = null;
                                    }
                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("androidApi");
                                    Integer numValueOf2 = iOptInt2 > 0 ? Integer.valueOf(iOptInt2) : null;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("Load & restart tested: ".concat(strOptString));
                                    if (numValueOf2 != null) {
                                        sb3.append(" (Android API " + numValueOf2.intValue() + ')');
                                    }
                                    sb3.append(" · Paper ".concat(str6));
                                    if (numValueOf != null) {
                                        sb3.append(" build " + numValueOf.intValue());
                                    }
                                    sb3.append(" · Java " + iE);
                                    if (lValueOf != null) {
                                        sb3.append(" · " + (lValueOf.longValue() / ((long) 1024)) + " KB pages");
                                    }
                                    sb3.append(". Gameplay not verified.");
                                    if (num != null && numValueOf != null && !num.equals(numValueOf)) {
                                        sb3.append(" Your server uses Paper build " + num.intValue() + '.');
                                    }
                                    return sb3.toString();
                                }
                            }
                        }
                    }
                    break;
                }
                return null;
            default:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                l0.t0 t0Var2 = (l0.t0) this.f820d;
                u0.m mVar = lf.u2.f27580a;
                String str9 = (String) t0Var2.getValue();
                if (str9 != null) {
                    int iHashCode = str9.hashCode();
                    if (iHashCode != -928665798) {
                        if (iHashCode != -157789289) {
                            if (iHashCode == -54703415 && str9.equals("T_SURVIVAL")) {
                                l0.t0 t0Var3 = (l0.t0) this.f821e;
                                Context context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI3 = context.getString(R.string.name_sug1);
                                    } catch (Throwable th3) {
                                        objI3 = n5.i(th3);
                                    }
                                    str5 = (String) (objI3 instanceof vf.h ? null : objI3);
                                    if (str5 == null) {
                                        str5 = "Survival with friends";
                                    }
                                } else {
                                    str5 = "Survival with friends";
                                }
                                t0Var3.setValue(str5);
                                lf.u2.h((l0.t0) this.f822f);
                            }
                        } else if (str9.equals("T_SKYBLOCK")) {
                            ((l0.t0) this.f819c).setValue("SKYBLOCK");
                            ((l0.t0) this.f821e).setValue("Skyblock");
                            lf.u2.h((l0.t0) this.f822f);
                        }
                    } else if (str9.equals("T_CREATIVE")) {
                        ((l0.t0) this.C).setValue("Creative");
                        ((l0.t0) this.f818b).setValue("Peaceful");
                        l0.t0 t0Var4 = (l0.t0) this.f821e;
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI2 = context2.getString(R.string.tpl_creative);
                            } catch (Throwable th4) {
                                objI2 = n5.i(th4);
                            }
                            str4 = (String) (objI2 instanceof vf.h ? null : objI2);
                            if (str4 == null) {
                                str4 = "Creative building";
                            }
                        } else {
                            str4 = "Creative building";
                        }
                        t0Var4.setValue(str4);
                        lf.u2.h((l0.t0) this.f822f);
                    }
                    break;
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ne neVar, we.b bVar, he heVar, wa waVar, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.f819c = neVar;
        this.f820d = bVar;
        this.f821e = heVar;
        this.f822f = waVar;
        this.C = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, ag.c cVar) {
        super(2, cVar);
        this.f820d = t0Var;
        this.f821e = t0Var2;
        this.f822f = t0Var3;
        this.C = t0Var4;
        this.f818b = t0Var5;
        this.f819c = t0Var6;
    }
}
