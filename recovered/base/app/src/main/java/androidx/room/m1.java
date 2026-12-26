package androidx.room;

import cf.hj;
import cf.n5;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f1690l = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f1691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f1695e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f1697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f1698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f1699i;
    public final AtomicBoolean j = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public kg.a f1700k = new af.w0(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f1696f = new LinkedHashMap();

    public m1(m0 m0Var, HashMap map, HashMap map2, String[] strArr, boolean z2, h hVar) {
        String lowerCase;
        this.f1691a = m0Var;
        this.f1692b = map;
        this.f1693c = map2;
        this.f1694d = z2;
        this.f1695e = hVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i4 = 0; i4 < length; i4++) {
            String str = strArr[i4];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
            this.f1696f.put(lowerCase2, Integer.valueOf(i4));
            String str2 = (String) this.f1692b.get(strArr[i4]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i4] = lowerCase2;
        }
        this.f1697g = strArr2;
        for (Map.Entry entry : this.f1692b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            kotlin.jvm.internal.m.e(lowerCase3, "toLowerCase(...)");
            if (this.f1696f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                kotlin.jvm.internal.m.e(lowerCase4, "toLowerCase(...)");
                LinkedHashMap linkedHashMap = this.f1696f;
                linkedHashMap.put(lowerCase4, wf.z.m0(lowerCase3, linkedHashMap));
            }
        }
        this.f1698h = new t(this.f1697g.length);
        this.f1699i = new v(this.f1697g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(m1 m1Var, x xVar, cg.c cVar) {
        d1 d1Var;
        if (cVar instanceof d1) {
            d1Var = (d1) cVar;
            int i4 = d1Var.f1600d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d1Var.f1600d = i4 - Integer.MIN_VALUE;
            } else {
                d1Var = new d1(m1Var, cVar);
            }
        } else {
            d1Var = new d1(m1Var, cVar);
        }
        Object objD = d1Var.f1598b;
        bg.a aVar = bg.a.f2840a;
        int i10 = d1Var.f1600d;
        if (i10 == 0) {
            n5.y(objD);
            af.l lVar = new af.l(12);
            d1Var.f1597a = xVar;
            d1Var.f1600d = 1;
            objD = xVar.d("SELECT * FROM room_table_modification_log WHERE invalidated = 1", lVar, d1Var);
            if (objD != aVar) {
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) d1Var.f1597a;
            n5.y(objD);
            return set;
        }
        xVar = (x) d1Var.f1597a;
        n5.y(objD);
        Set set2 = (Set) objD;
        if (!set2.isEmpty()) {
            d1Var.f1597a = set2;
            d1Var.f1600d = 2;
            if (v6.a.f(xVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", d1Var) == aVar) {
                return aVar;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object b(m1 m1Var, cg.c cVar) throws Throwable {
        g1 g1Var;
        a5.a aVar;
        m0 m0Var = m1Var.f1691a;
        if (cVar instanceof g1) {
            g1Var = (g1) cVar;
            int i4 = g1Var.f1622d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g1Var.f1622d = i4 - Integer.MIN_VALUE;
            } else {
                g1Var = new g1(m1Var, cVar);
            }
        } else {
            g1Var = new g1(m1Var, cVar);
        }
        Object obj = g1Var.f1620b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = g1Var.f1622d;
        if (i10 == 0) {
            n5.y(obj);
            a5.a closeBarrier$room_runtime = m0Var.getCloseBarrier$room_runtime();
            boolean zA = closeBarrier$room_runtime.a();
            wf.v vVar = wf.v.f35062a;
            if (!zA) {
                return vVar;
            }
            try {
                if (!m1Var.j.compareAndSet(true, false)) {
                    closeBarrier$room_runtime.b();
                    return vVar;
                }
                if (!((Boolean) m1Var.f1700k.invoke()).booleanValue()) {
                    closeBarrier$room_runtime.b();
                    return vVar;
                }
                h1 h1Var = new h1(m1Var, null, 1);
                g1Var.f1619a = closeBarrier$room_runtime;
                g1Var.f1622d = 1;
                Object objUseConnection = m0Var.useConnection(false, h1Var, g1Var);
                if (objUseConnection == aVar2) {
                    return aVar2;
                }
                aVar = closeBarrier$room_runtime;
                obj = objUseConnection;
            } catch (Throwable th2) {
                th = th2;
                aVar = closeBarrier$room_runtime;
                aVar.b();
                throw th;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = g1Var.f1619a;
            try {
                n5.y(obj);
            } catch (Throwable th3) {
                th = th3;
                aVar.b();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            m1Var.f1699i.c(set);
            m1Var.f1695e.invoke(set);
        }
        aVar.b();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (v6.a.f(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d9, code lost:
    
        if (v6.a.f(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d9 -> B:28:0x00dc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(androidx.room.m1 r17, androidx.room.c1 r18, int r19, cg.c r20) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.m1.c(androidx.room.m1, androidx.room.c1, int, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:19:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(androidx.room.m1 r8, androidx.room.c1 r9, int r10, cg.c r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.j1
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.j1 r0 = (androidx.room.j1) r0
            int r1 = r0.D
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.D = r1
            goto L1b
        L16:
            androidx.room.j1 r0 = new androidx.room.j1
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f1659f
            bg.a r1 = bg.a.f2840a
            int r2 = r0.D
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.f1658e
            int r9 = r0.f1657d
            java.lang.String[] r10 = r0.f1656c
            java.lang.String r2 = r0.f1655b
            androidx.room.x r4 = r0.f1654a
            cf.n5.y(r11)
            r11 = r10
            r10 = r4
            goto L85
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            cf.n5.y(r11)
            java.lang.String[] r8 = r8.f1697g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.m1.f1690l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L50:
            if (r9 >= r8) goto L87
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = a4.a.f(r6, r5, r4)
            r0.f1654a = r10
            r0.f1655b = r2
            r0.f1656c = r11
            r0.f1657d = r9
            r0.f1658e = r8
            r0.D = r3
            java.lang.Object r4 = v6.a.f(r10, r4, r0)
            if (r4 != r1) goto L85
            return r1
        L85:
            int r9 = r9 + r3
            goto L50
        L87:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.m1.d(androidx.room.m1, androidx.room.c1, int, cg.c):java.lang.Object");
    }

    public final void e(kg.a onRefreshScheduled, kg.a onRefreshCompleted) {
        kotlin.jvm.internal.m.f(onRefreshScheduled, "onRefreshScheduled");
        kotlin.jvm.internal.m.f(onRefreshCompleted, "onRefreshCompleted");
        if (this.j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            ug.e0.D(this.f1691a.getCoroutineScope(), new ug.b0("Room Invalidation Tracker Refresh"), null, new a0.k(this, onRefreshCompleted, null, 7), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(cg.c cVar) throws Throwable {
        k1 k1Var;
        a5.a aVar;
        if (cVar instanceof k1) {
            k1Var = (k1) cVar;
            int i4 = k1Var.f1672d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k1Var.f1672d = i4 - Integer.MIN_VALUE;
            } else {
                k1Var = new k1(this, cVar);
            }
        } else {
            k1Var = new k1(this, cVar);
        }
        Object obj = k1Var.f1670b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = k1Var.f1672d;
        if (i10 == 0) {
            n5.y(obj);
            m0 m0Var = this.f1691a;
            a5.a closeBarrier$room_runtime = m0Var.getCloseBarrier$room_runtime();
            if (closeBarrier$room_runtime.a()) {
                try {
                    a0.j jVar = new a0.j(this, (ag.c) null, 4);
                    k1Var.f1669a = closeBarrier$room_runtime;
                    k1Var.f1672d = 1;
                    if (m0Var.useConnection(false, jVar, k1Var) == aVar2) {
                        return aVar2;
                    }
                    aVar = closeBarrier$room_runtime;
                    aVar.b();
                } catch (Throwable th2) {
                    th = th2;
                    aVar = closeBarrier$room_runtime;
                    aVar.b();
                    throw th;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = k1Var.f1669a;
            try {
                n5.y(obj);
                aVar.b();
            } catch (Throwable th3) {
                th = th3;
                aVar.b();
                throw th;
            }
        }
        return vf.r.f34459a;
    }

    public final vf.g g(String[] strArr) {
        xf.g gVar = new xf.g();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f1693c.get(lowerCase);
            if (set != null) {
                gVar.addAll(set);
            } else {
                gVar.add(str);
            }
        }
        String[] strArr2 = (String[]) hj.c(gVar).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            String str2 = strArr2[i4];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) this.f1696f.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            iArr[i4] = num.intValue();
        }
        return new vf.g(strArr2, iArr);
    }
}
