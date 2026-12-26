package cf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class vj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vj f5120a = new vj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zg.d f5121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f5122c;

    static {
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        f5121b = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
        f5122c = new ConcurrentHashMap();
    }

    public static ug.b2 b(String serverId, String str, kg.c cVar) {
        Object objPutIfAbsent;
        kotlin.jvm.internal.m.f(serverId, "serverId");
        ug.b2 b2VarD = ug.e0.D(f5121b, null, null, new df.v1(str, cVar, null), 3);
        ConcurrentHashMap concurrentHashMap = f5122c;
        Object objNewKeySet = concurrentHashMap.get(serverId);
        if (objNewKeySet == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(serverId, (objNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
            objNewKeySet = objPutIfAbsent;
        }
        Set set = (Set) objNewKeySet;
        vf.g gVar = new vf.g(str, b2VarD);
        kotlin.jvm.internal.m.c(set);
        set.add(gVar);
        b2VarD.invokeOnCompletion(new af.h0(3, set, gVar, serverId));
        return b2VarD;
    }

    public static boolean c(vj vjVar, String serverId, int i4) {
        Object obj = (i4 & 2) != 0 ? null : "Bedrock plugins";
        String str = (i4 & 4) != 0 ? null : "Bedrock plugins";
        vjVar.getClass();
        kotlin.jvm.internal.m.f(serverId, "serverId");
        Set set = (Set) f5122c.get(serverId);
        if (set == null) {
            return false;
        }
        Set<vf.g> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        for (vf.g gVar : set2) {
            String str2 = (String) gVar.f34445a;
            if (((ug.i1) gVar.f34446b).isActive() && (obj == null || kotlin.jvm.internal.m.a(str2, obj))) {
                if (!kotlin.jvm.internal.m.a(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [wf.t] */
    public final Object a(String str, long j, String str2, String str3, cg.c cVar) {
        tj tjVar;
        List arrayList;
        if (cVar instanceof tj) {
            tjVar = (tj) cVar;
            int i4 = tjVar.f4952c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tjVar.f4952c = i4 - Integer.MIN_VALUE;
            } else {
                tjVar = new tj(this, cVar);
            }
        } else {
            tjVar = new tj(this, cVar);
        }
        Object objR = tjVar.f4950a;
        bg.a aVar = bg.a.f2840a;
        int i10 = tjVar.f4952c;
        if (i10 == 0) {
            n5.y(objR);
            Set set = (Set) f5122c.get(str);
            if (set != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : set) {
                    vf.g gVar = (vf.g) obj;
                    if (str2 == null || kotlin.jvm.internal.m.a(gVar.f34445a, str2)) {
                        if (!kotlin.jvm.internal.m.a(gVar.f34445a, str3)) {
                            arrayList2.add(obj);
                        }
                    }
                }
                arrayList = new ArrayList(wf.n.T(arrayList2, 10));
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    arrayList.add((ug.i1) ((vf.g) obj2).f34446b);
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = wf.t.f35060a;
            }
            if (arrayList.isEmpty()) {
                return Boolean.TRUE;
            }
            uj ujVar = new uj((List) arrayList, (ag.c) null);
            tjVar.f4952c = 1;
            objR = ug.e0.R(j, ujVar, tjVar);
            if (objR == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
        }
        Boolean bool = (Boolean) objR;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
