package androidx.room;

import cf.cc;
import cf.ck;
import cf.n5;
import cf.u8;
import d0.z1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1615e;

    public /* synthetic */ f1(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f1611a = i4;
        this.f1612b = obj;
        this.f1613c = obj2;
        this.f1614d = obj3;
        this.f1615e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (r1.emit(r15, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if (r1.emit(r15, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(int[] r14, ag.c r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f1614d
            java.lang.String[] r0 = (java.lang.String[]) r0
            java.lang.Object r1 = r13.f1613c
            xg.h r1 = (xg.h) r1
            java.lang.Object r2 = r13.f1612b
            kotlin.jvm.internal.c0 r2 = (kotlin.jvm.internal.c0) r2
            boolean r3 = r15 instanceof androidx.room.e1
            if (r3 == 0) goto L1f
            r3 = r15
            androidx.room.e1 r3 = (androidx.room.e1) r3
            int r4 = r3.f1605d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1f
            int r4 = r4 - r5
            r3.f1605d = r4
            goto L24
        L1f:
            androidx.room.e1 r3 = new androidx.room.e1
            r3.<init>(r13, r15)
        L24:
            java.lang.Object r15 = r3.f1603b
            bg.a r4 = bg.a.f2840a
            int r5 = r3.f1605d
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L41
            if (r5 == r7) goto L3b
            if (r5 != r6) goto L33
            goto L3b
        L33:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3b:
            int[] r14 = r3.f1602a
            cf.n5.y(r15)
            goto L9b
        L41:
            cf.n5.y(r15)
            java.lang.Object r15 = r2.f26126a
            if (r15 != 0) goto L57
            java.util.Set r15 = wf.l.W(r0)
            r3.f1602a = r14
            r3.f1605d = r7
            java.lang.Object r15 = r1.emit(r15, r3)
            if (r15 != r4) goto L9b
            goto L9a
        L57:
            java.lang.Object r15 = r13.f1615e
            int[] r15 = (int[]) r15
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r7 = r0.length
            r8 = 0
            r9 = r8
        L63:
            if (r8 >= r7) goto L86
            r10 = r0[r8]
            int r11 = r9 + 1
            java.lang.Object r12 = r2.f26126a
            if (r12 == 0) goto L7e
            int[] r12 = (int[]) r12
            r9 = r15[r9]
            r12 = r12[r9]
            r9 = r14[r9]
            if (r12 == r9) goto L7a
            r5.add(r10)
        L7a:
            int r8 = r8 + 1
            r9 = r11
            goto L63
        L7e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Required value was null."
            r14.<init>(r15)
            throw r14
        L86:
            boolean r15 = r5.isEmpty()
            if (r15 != 0) goto L9b
            java.util.Set r15 = wf.m.S0(r5)
            r3.f1602a = r14
            r3.f1605d = r6
            java.lang.Object r15 = r1.emit(r15, r3)
            if (r15 != r4) goto L9b
        L9a:
            return r4
        L9b:
            r2.f26126a = r14
            vf.r r14 = vf.r.f34459a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.f1.a(int[], ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        List list;
        boolean z2;
        Object objI;
        yg.i iVar;
        f1 f1Var;
        Object obj2 = obj;
        switch (this.f1611a) {
            case 0:
                return a((int[]) obj2, cVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                f0.k1 k1Var = (f0.k1) this.f1614d;
                z1 z1Var = (z1) this.f1612b;
                if (zBooleanValue && z1Var.b()) {
                    d0.z0.l((g2.v) this.f1613c, z1Var, k1Var.i(), (g2.m) this.f1615e, k1Var.f21362b);
                } else {
                    d0.z0.i(z1Var);
                }
                return vf.r.f34459a;
            case 2:
                ck ckVar = (ck) obj2;
                cf.c0 c0Var = (cf.c0) this.f1612b;
                if (c0Var.f3342e == null && c0Var.f3343f == null) {
                    gf.l lVar = (gf.l) this.f1613c;
                    List<cc> list2 = ckVar.f3449a;
                    ArrayList arrayList = new ArrayList(wf.n.T(list2, 10));
                    for (cc ccVar : list2) {
                        arrayList.add(new vf.g(ccVar.f3397a, ccVar.f3403g));
                    }
                    gf.l.a(lVar, arrayList);
                }
                boolean z8 = !ckVar.f3452d.isEmpty() && ckVar.f3449a.isEmpty();
                xg.h1 h1Var = ((gf.l) this.f1613c).f22540g;
                gf.j jVar = (gf.j) h1Var.getValue();
                if (z8) {
                    list = ((gf.j) ((gf.l) this.f1613c).f22540g.getValue()).f22491c;
                } else {
                    ArrayList arrayListA0 = wf.m.A0(ckVar.f3449a, (List) this.f1614d);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayListA0.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj3 = arrayListA0.get(i4);
                        i4++;
                        if (hashSet.add(((cc) obj3).f3397a)) {
                            arrayList2.add(obj3);
                        }
                    }
                    list = arrayList2;
                }
                boolean z10 = !ckVar.f3452d.isEmpty();
                String strS0 = wf.m.s0(ckVar.f3451c.values(), "\n", null, null, null, 62);
                String str = sg.k.s0(strS0) ? null : strS0;
                Collection collectionValues = ckVar.f3450b.values();
                kotlin.jvm.internal.m.f(collectionValues, "<this>");
                Iterator it = collectionValues.iterator();
                int iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += ((Number) it.next()).intValue();
                }
                LinkedHashMap linkedHashMap = ckVar.f3450b;
                cf.c0 c0Var2 = (cf.c0) this.f1612b;
                if (linkedHashMap.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                        } else if (c0Var2.f3339b + c0Var2.f3340c < ((Number) ((Map.Entry) it2.next()).getValue()).intValue()) {
                            z2 = true;
                        }
                    }
                }
                h1Var.k(null, gf.j.a(jVar, null, null, list, z10, str, z2, iIntValue, null, null, null, false, null, null, false, null, 65411));
                if (ckVar.f3452d.isEmpty() && !ckVar.f3449a.isEmpty()) {
                    gf.a aVar = gf.a.f22287a;
                    cf.c0 c0Var3 = (cf.c0) this.f1612b;
                    u8 u8Var = (u8) this.f1615e;
                    List list3 = ckVar.f3449a;
                    synchronized (aVar) {
                        String strA = gf.a.a(c0Var3, u8Var);
                        LinkedHashMap linkedHashMap2 = gf.a.f22288b;
                        linkedHashMap2.remove(strA);
                        linkedHashMap2.put(strA, list3);
                        while (true) {
                            LinkedHashMap linkedHashMap3 = gf.a.f22288b;
                            if (linkedHashMap3.size() > 8) {
                                Set setKeySet = linkedHashMap3.keySet();
                                kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                                linkedHashMap3.remove(wf.m.j0(setKeySet));
                            }
                        }
                    }
                }
                return vf.r.f34459a;
            case 3:
                g.k kVar = (g.k) obj2;
                Object obj4 = vf.r.f34459a;
                if (kVar != null) {
                    ((l0.t0) this.f1613c).setValue(null);
                    try {
                        ((e.h) this.f1614d).a(kVar);
                        objI = obj4;
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        ((l0.t0) this.f1615e).setValue((String) this.f1612b);
                    }
                }
                return obj4;
            default:
                if (cVar instanceof yg.i) {
                    iVar = (yg.i) cVar;
                    int i10 = iVar.f36635e;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        iVar.f36635e = i10 - Integer.MIN_VALUE;
                    } else {
                        iVar = new yg.i(this, cVar);
                    }
                } else {
                    iVar = new yg.i(this, cVar);
                }
                Object obj5 = iVar.f36633c;
                bg.a aVar2 = bg.a.f2840a;
                int i11 = iVar.f36635e;
                if (i11 == 0) {
                    n5.y(obj5);
                    ug.i1 i1Var = (ug.i1) ((kotlin.jvm.internal.c0) this.f1612b).f26126a;
                    if (i1Var != null) {
                        i1Var.cancel(new yg.k("Child of the scoped flow was cancelled"));
                        iVar.f36631a = this;
                        iVar.f36632b = obj2;
                        iVar.f36635e = 1;
                        if (i1Var.join(iVar) == aVar2) {
                            return aVar2;
                        }
                    }
                    f1Var = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = iVar.f36632b;
                    f1Var = iVar.f36631a;
                    n5.y(obj5);
                }
                ((kotlin.jvm.internal.c0) f1Var.f1612b).f26126a = ug.e0.D((ug.c0) f1Var.f1614d, null, ug.d0.f33525d, new yg.h((yg.j) f1Var.f1615e, (xg.h) f1Var.f1613c, obj2, null), 1);
                return vf.r.f34459a;
        }
    }

    public f1(kotlin.jvm.internal.c0 c0Var, ug.c0 c0Var2, yg.j jVar, xg.h hVar) {
        this.f1611a = 4;
        this.f1612b = c0Var;
        this.f1614d = c0Var2;
        this.f1615e = jVar;
        this.f1613c = hVar;
    }

    public f1(ug.c0 c0Var, String str, l0.t0 t0Var, e.h hVar, l0.t0 t0Var2) {
        this.f1611a = 3;
        this.f1612b = str;
        this.f1613c = t0Var;
        this.f1614d = hVar;
        this.f1615e = t0Var2;
    }
}
