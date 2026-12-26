package cf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ib f3981a = new ib();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f3982b = new sg.i("https://cdn\\.modrinth\\.com/data/([A-Za-z0-9]{8})/versions/([A-Za-z0-9]{8})/[^/]+");

    public static boolean a(jb jbVar) {
        boolean zB = b(jbVar);
        String str = jbVar.f4056a;
        return zB || (sg.r.Y(str, "mods/", false) && sg.r.P(str, ".jar.disabled", true));
    }

    public static boolean b(jb jbVar) {
        return sg.r.Y(jbVar.f4056a, "mods/", false) && sg.r.P(jbVar.f4056a, ".jar", true);
    }

    public static final String d(String str) throws IOException {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sbP = l.c.p(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = lowerCase.charAt(i4);
            if (Character.isLetterOrDigit(cCharAt)) {
                sbP.append(cCharAt);
            }
        }
        return sbP.toString();
    }

    public static final Object e(kotlin.jvm.internal.x xVar, Map map, q7 q7Var, kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.a0 a0Var2, long j, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, ag.c cVar) {
        return g(map, q7Var, a0Var, a0Var2, j, b0Var, eVar, jbVar, xVar.f26132a, cVar, 512);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static final Object f(Map map, q7 q7Var, kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.a0 a0Var2, long j, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, boolean z2, boolean z8, ag.c cVar) {
        fb fbVar;
        String str;
        Object objInvoke;
        Map map2 = map;
        if (cVar instanceof fb) {
            fbVar = (fb) cVar;
            int i4 = fbVar.f3695d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fbVar.f3695d = i4 - Integer.MIN_VALUE;
            } else {
                fbVar = new fb(cVar);
            }
        } else {
            fbVar = new fb(cVar);
        }
        Object obj = fbVar.f3694c;
        Object obj2 = bg.a.f2840a;
        int i10 = fbVar.f3695d;
        if (i10 == 0) {
            n5.y(obj);
            str = jbVar.f4056a + ':' + jbVar.f4058c;
            if (map2.containsKey(str)) {
                return map2.get(str);
            }
            int i11 = z2 ? 256 : 16;
            long j10 = z2 ? 536870912L : 268435456L;
            boolean z10 = z8 && q7Var == q7.f4674c;
            if ((z10 ? a0Var.f26120a : a0Var2.f26120a - a0Var.f26120a) >= i11) {
                return null;
            }
            long j11 = jbVar.f4057b;
            if (1 > j11 || j11 > j) {
                return null;
            }
            long j12 = j10;
            long j13 = b0Var.f26124a;
            if (j13 + j11 + 65536 > j12) {
                return null;
            }
            a0Var2.f26120a++;
            if (z10) {
                a0Var.f26120a++;
            }
            b0Var.f26124a = j11 + 65536 + j13;
            fbVar.f3692a = map2;
            fbVar.f3693b = str;
            fbVar.f3695d = 1;
            objInvoke = eVar.invoke(jbVar, fbVar);
            if (objInvoke == obj2) {
                return obj2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = fbVar.f3693b;
            Map map3 = fbVar.f3692a;
            n5.y(obj);
            str = str2;
            map2 = map3;
            objInvoke = obj;
        }
        map2.put(str, (hk) objInvoke);
        return objInvoke;
    }

    public static /* synthetic */ Object g(Map map, q7 q7Var, kotlin.jvm.internal.a0 a0Var, kotlin.jvm.internal.a0 a0Var2, long j, kotlin.jvm.internal.b0 b0Var, kg.e eVar, jb jbVar, boolean z2, ag.c cVar, int i4) {
        if ((i4 & 256) != 0) {
            z2 = false;
        }
        return f(map, q7Var, a0Var, a0Var2, j, b0Var, eVar, jbVar, z2, (i4 & 512) == 0, cVar);
    }

    public static final boolean h(Map map, LinkedHashMap linkedHashMap, jb jbVar) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject = (JSONObject) map.get(jbVar.f4056a);
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("dependencies")) != null) {
            Iterable iterableL = l3.L(0, jSONArrayOptJSONArray.length());
            if ((iterableL instanceof Collection) && ((Collection) iterableL).isEmpty()) {
                return false;
            }
            Iterator it = iterableL.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(((wf.x) it).nextInt());
                if (kotlin.jvm.internal.m.a(jSONObject2.optString("dependency_type"), "required")) {
                    Collection collectionValues = linkedHashMap.values();
                    kotlin.jvm.internal.m.e(collectionValues, "<get-values>(...)");
                    Collection<cb> collection = collectionValues;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        for (cb cbVar : collection) {
                            String str = cbVar.f3394c;
                            if (str != null && kotlin.jvm.internal.m.a(str, jSONObject2.optString("project_id"))) {
                                return true;
                            }
                            String str2 = cbVar.f3395d;
                            if (str2 != null && kotlin.jvm.internal.m.a(str2, jSONObject2.optString("version_id"))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Set i(boolean z2, kotlin.jvm.internal.c0 c0Var, hk hkVar) {
        Set set = hkVar.f3920d;
        if (set == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String str = (String) obj;
            if (!z2 || (!hkVar.f3936u.contains(str) && (!hkVar.f3925i.contains(str) || !wf.d0.H((Set) c0Var.f26126a, hkVar.f3924h).contains(str)))) {
                arrayList.add(obj);
            }
        }
        return wf.m.S0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x1e08  */
    /* JADX WARN: Code duplicated, block: B:104:0x1e28  */
    /* JADX WARN: Code duplicated, block: B:106:0x1e44  */
    /* JADX WARN: Code duplicated, block: B:108:0x1e4c  */
    /* JADX WARN: Code duplicated, block: B:110:0x1e5b  */
    /* JADX WARN: Code duplicated, block: B:113:0x1e61  */
    /* JADX WARN: Code duplicated, block: B:117:0x1e91  */
    /* JADX WARN: Code duplicated, block: B:121:0x1e9d  */
    /* JADX WARN: Code duplicated, block: B:123:0x1ebd  */
    /* JADX WARN: Code duplicated, block: B:125:0x1ec9  */
    /* JADX WARN: Code duplicated, block: B:127:0x1ed7  */
    /* JADX WARN: Code duplicated, block: B:132:0x1f1e  */
    /* JADX WARN: Code duplicated, block: B:134:0x1f2a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x1f96  */
    /* JADX WARN: Code duplicated, block: B:2680:0x1e64 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2681:0x1ef9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2683:0x1fcf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2684:0x1fbc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2685:0x1fa1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2686:0x1eec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:2699:0x1bfc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x1bca  */
    /* JADX WARN: Code duplicated, block: B:70:0x1bf0  */
    /* JADX WARN: Code duplicated, block: B:72:0x1bf9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:91:0x1d06  */
    /* JADX WARN: Code duplicated, block: B:93:0x1d99  */
    /* JADX WARN: Code duplicated, block: B:94:0x1d9c  */
    /* JADX WARN: Code duplicated, block: B:97:0x1dd0  */
    /* JADX WARN: Code duplicated, block: B:99:0x1de2  */
    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 15878 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1245, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r19v161 */
    /* JADX WARN: Type inference failed for: r19v68, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r19v74 */
    /* JADX WARN: Type inference failed for: r19v77 */
    /* JADX WARN: Type inference failed for: r1v512, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v122 */
    /* JADX WARN: Type inference failed for: r27v100 */
    /* JADX WARN: Type inference failed for: r27v103 */
    /* JADX WARN: Type inference failed for: r27v107 */
    /* JADX WARN: Type inference failed for: r27v108 */
    /* JADX WARN: Type inference failed for: r27v110 */
    /* JADX WARN: Type inference failed for: r27v187 */
    /* JADX WARN: Type inference failed for: r40v117 */
    /* JADX WARN: Type inference failed for: r40v119, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r40v121 */
    /* JADX WARN: Type inference failed for: r40v122 */
    /* JADX WARN: Type inference failed for: r40v145 */
    /* JADX WARN: Type inference failed for: r40v146 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1036:0x48fa -> B:1037:0x4914). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1164:0x4db9 -> B:1165:0x4e06). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1247:0x51d9 -> B:1233:0x50b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1285:0x5320 -> B:1310:0x54b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1301:0x537c -> B:1165:0x4e06). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1306:0x5480 -> B:1307:0x549f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1323:0x553f -> B:1165:0x4e06). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1324:0x5562 -> B:1318:0x5510). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1327:0x55dd -> B:1122:0x4bd4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1417:0x599d -> B:1409:0x58d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1418:0x59ae -> B:1419:0x59cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1424:0x5a66 -> B:1425:0x5a83). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1491:0x5db3 -> B:1492:0x5dcc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1557:0x6046 -> B:1558:0x6064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1606:0x62e2 -> B:1607:0x6308). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1703:0x6605 -> B:1704:0x661b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1749:0x68c7 -> B:1750:0x68d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x2203 -> B:56:0x1ac9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1792:0x6a46 -> B:1793:0x6a81). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1798:0x6b32 -> B:1799:0x6b49). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1856:0x6d83 -> B:1857:0x6d97). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1980:0x7126 -> B:1981:0x7166). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2219:0x7e62 -> B:2220:0x7e7c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2224:0x7ec5 -> B:2228:0x7f33). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2227:0x7f11 -> B:2228:0x7f33). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:2231:0x7f8f -> B:2230:0x7f8b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:342:0x2b29 -> B:343:0x2b48). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:481:0x3097 -> B:482:0x30b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:559:0x33a5 -> B:560:0x33c2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:614:0x364a -> B:615:0x3667). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:684:0x38f0 -> B:685:0x3913). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:821:0x405b -> B:822:0x4076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x1d9c -> B:95:0x1dbe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:959:0x463c -> B:39:0x0fb9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.util.ArrayList r182, boolean r183, kg.e r184, cf.q7 r185, af.k2 r186, java.lang.String r187, java.util.ArrayList r188, java.lang.String r189, kg.e r190, cg.c r191) {
        /*
            Method dump skipped, instruction units count: 32940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.ib.c(java.util.ArrayList, boolean, kg.e, cf.q7, af.k2, java.lang.String, java.util.ArrayList, java.lang.String, kg.e, cg.c):java.lang.Object");
    }
}
