package cf;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fd extends cg.i implements kg.e {
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3701a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3706f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(Context context, String str, xg.f1 f1Var, kg.c cVar, kg.c cVar2, String str2, ag.c cVar3) {
        super(2, cVar3);
        this.f3706f = context;
        this.C = str;
        this.D = f1Var;
        this.E = cVar;
        this.F = cVar2;
        this.G = str2;
    }

    public static final Object j(wg.u uVar, dk dkVar, c0 c0Var, List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, Set set, cg.i iVar) {
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a0 a0Var = (a0) linkedHashMap.get(((m6) it.next()).f());
            ArrayList arrayList2 = a0Var != null ? a0Var.f3178a : null;
            if (arrayList2 != null) {
                arrayList.add(arrayList2);
            }
        }
        dkVar.getClass();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            numValueOf = Integer.valueOf(((List) it2.next()).size());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it2.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        for (int i4 = 0; i4 < iIntValue; i4++) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                cc ccVar = (cc) wf.m.n0(i4, (List) obj);
                if (ccVar != null) {
                    List list2 = ccVar.f3402f;
                    Iterator it3 = dkVar.f3554b.iterator();
                    while (it3.hasNext()) {
                        if (it3.next() != null) {
                            throw new ClassCastException();
                        }
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            if (it4.hasNext()) {
                                throw null;
                            }
                        }
                    }
                    String str = ccVar.f3397a;
                    cc ccVar2 = (cc) linkedHashMap3.get(str);
                    linkedHashMap3.put(str, ccVar2 == null ? cc.a(ccVar, str, null, null, null, null, false, 16382) : cc.a(ccVar2, null, wf.m.f0(wf.m.A0(list2, ccVar2.f3402f)), null, null, wf.z.t0(ccVar2.f3405i, ccVar.f3405i), false, 16095));
                }
            }
        }
        Collection collectionValues = linkedHashMap3.values();
        kotlin.jvm.internal.m.e(collectionValues, "<get-values>(...)");
        List listN0 = wf.m.N0(collectionValues);
        if (c0Var.f3341d == d0.f3465a && sg.k.s0(c0Var.f3338a)) {
            listN0 = wf.m.H0(listN0, new b(28));
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(wf.a0.j0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap4.put(entry.getKey(), new Integer(((a0) entry.getValue()).f3179b));
        }
        Object objG = ((wg.t) uVar).f35115d.g(iVar, new ck(listN0, linkedHashMap4, wf.z.y0(linkedHashMap2), wf.m.S0(set)));
        return objG == bg.a.f2840a ? objG : vf.r.f34459a;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3701a) {
            case 0:
                fd fdVar = new fd((xc) this.C, (File) this.D, (a0.j) this.F, (od) this.G, (File) this.E, cVar);
                fdVar.f3703c = obj;
                return fdVar;
            case 1:
                fd fdVar2 = new fd((dk) this.E, (u8) this.F, (c0) this.G, cVar);
                fdVar2.f3703c = obj;
                return fdVar2;
            case 2:
                fd fdVar3 = new fd((Context) this.f3706f, (String) this.C, (xg.f1) this.D, (kg.c) this.E, (kg.c) this.F, (String) this.G, cVar);
                fdVar3.f3703c = obj;
                return fdVar3;
            case 3:
                fd fdVar4 = new fd((xg.s0) this.C, (xg.s0) this.D, (xg.h1) this.E, (xg.h1) this.F, (xg.s0) this.G, cVar);
                fdVar4.f3703c = obj;
                return fdVar4;
            default:
                fd fdVar5 = new fd((u.x0) this.D, (u.z0) this.E, (cg.i) this.F, this.G, cVar);
                fdVar5.C = obj;
                return fdVar5;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3701a) {
            case 0:
                return ((fd) create((Response) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((fd) create((wg.u) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((fd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((fd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((fd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0272  */
    /* JADX WARN: Code duplicated, block: B:117:0x0285 A[LOOP:4: B:114:0x0270->B:117:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:387:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v41, types: [int, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v29, types: [kg.e] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:228:0x057d -> B:229:0x057f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
            Method dump skipped, instruction units count: 2332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.fd.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(xc xcVar, File file, a0.j jVar, od odVar, File file2, ag.c cVar) {
        super(2, cVar);
        this.C = xcVar;
        this.D = file;
        this.F = jVar;
        this.G = odVar;
        this.E = file2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(dk dkVar, u8 u8Var, c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.E = dkVar;
        this.F = u8Var;
        this.G = c0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fd(u.x0 x0Var, u.z0 z0Var, kg.e eVar, Object obj, ag.c cVar) {
        super(2, cVar);
        this.D = x0Var;
        this.E = z0Var;
        this.F = (cg.i) eVar;
        this.G = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(xg.s0 s0Var, xg.s0 s0Var2, xg.h1 h1Var, xg.h1 h1Var2, xg.s0 s0Var3, ag.c cVar) {
        super(2, cVar);
        this.C = s0Var;
        this.D = s0Var2;
        this.E = h1Var;
        this.F = h1Var2;
        this.G = s0Var3;
    }
}
