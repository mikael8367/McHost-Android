package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f33660a = new u(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f33661b = new u(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f33662c = new u(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f33663d = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[LOOP:0: B:23:0x006f->B:27:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0087 A[EDGE_INSN: B:54:0x0087->B:29:0x0087 BREAK  A[LOOP:0: B:23:0x006f->B:27:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0060 -> B:22:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(n1.z r17, long r18, cg.c r20) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.a0.a(n1.z, long, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    public static final Object b(n1.z zVar, long j, cg.c cVar) {
        w wVar;
        Object obj;
        n1.q qVar;
        kotlin.jvm.internal.c0 c0Var;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i4 = wVar.f33855d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wVar.f33855d = i4 - Integer.MIN_VALUE;
            } else {
                wVar = new w(cVar);
            }
        } else {
            wVar = new w(cVar);
        }
        Object obj2 = wVar.f33854c;
        Object obj3 = bg.a.f2840a;
        int i10 = wVar.f33855d;
        if (i10 == 0) {
            n5.y(obj2);
            if (!d(zVar.f28360e.L, j)) {
                ?? r12 = zVar.f28360e.L.f28305a;
                int size = r12.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        obj = null;
                        break;
                    }
                    obj = r12.get(i11);
                    if (n1.p.a(((n1.q) obj).f28317a, j)) {
                        break;
                    }
                    i11++;
                }
                qVar = (n1.q) obj;
                if (qVar != null) {
                    kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
                    kotlin.jvm.internal.c0 c0Var3 = new kotlin.jvm.internal.c0();
                    c0Var3.f26126a = qVar;
                    long jB = zVar.g().b();
                    try {
                        kg.e xVar = new x(c0Var3, c0Var2, null);
                        wVar.f33852a = qVar;
                        wVar.f33853b = c0Var2;
                        wVar.f33855d = 1;
                        if (zVar.k(jB, xVar, wVar) == obj3) {
                            return obj3;
                        }
                    } catch (n1.j unused) {
                        c0Var = c0Var2;
                    }
                }
            }
            return null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0Var = wVar.f33853b;
        qVar = wVar.f33852a;
        try {
            n5.y(obj2);
            return null;
        } catch (n1.j unused2) {
        }
        n1.q qVar2 = (n1.q) c0Var.f26126a;
        return qVar2 == null ? qVar : qVar2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(n1.z r4, long r5, kg.c r7, cg.a r8) {
        /*
            boolean r0 = r8 instanceof v.z
            if (r0 == 0) goto L13
            r0 = r8
            v.z r0 = (v.z) r0
            int r1 = r0.f33887d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33887d = r1
            goto L18
        L13:
            v.z r0 = new v.z
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f33886c
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33887d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kg.c r4 = r0.f33885b
            n1.z r5 = r0.f33884a
            cf.n5.y(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            cf.n5.y(r8)
        L38:
            r0.f33884a = r4
            r0.f33885b = r7
            r0.f33887d = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            n1.q r8 = (n1.q) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = n1.o.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f28317a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: v.a0.c(n1.z, long, kg.c, cg.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    public static final boolean d(n1.h hVar, long j) {
        Object obj;
        ?? r7 = hVar.f28305a;
        int size = r7.size();
        boolean z2 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = r7.get(i4);
            if (n1.p.a(((n1.q) obj).f28317a, j)) {
                break;
            }
            i4++;
        }
        n1.q qVar = (n1.q) obj;
        if (qVar != null && qVar.f28320d) {
            z2 = true;
        }
        return true ^ z2;
    }
}
