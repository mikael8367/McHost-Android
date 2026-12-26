package v;

import cf.h2;
import j0.p5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f33873a = new h2(3, null, 9);

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[LOOP:1: B:22:0x005f->B:26:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(n1.z r8, cg.a r9) {
        /*
            boolean r0 = r9 instanceof v.q1
            if (r0 == 0) goto L13
            r0 = r9
            v.q1 r0 = (v.q1) r0
            int r1 = r0.f33809c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33809c = r1
            goto L18
        L13:
            v.q1 r0 = new v.q1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f33808b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33809c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            n1.z r8 = r0.f33807a
            cf.n5.y(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            cf.n5.y(r9)
        L34:
            r0.f33807a = r8
            r0.f33809c = r3
            n1.i r9 = n1.i.f28310b
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            return r1
        L41:
            n1.h r9 = (n1.h) r9
            java.lang.Object r2 = r9.f28305a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            n1.q r7 = (n1.q) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.lang.Object r9 = r9.f28305a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            n1.q r4 = (n1.q) r4
            boolean r4 = r4.f28320d
            if (r4 == 0) goto L6c
            goto L34
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x1.a(n1.z, cg.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079 A[LOOP:0: B:19:0x0055->B:33:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(n1.z r10, boolean r11, n1.i r12, cg.a r13) {
        /*
            boolean r0 = r13 instanceof v.p1
            if (r0 == 0) goto L13
            r0 = r13
            v.p1 r0 = (v.p1) r0
            int r1 = r0.f33805e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33805e = r1
            goto L18
        L13:
            v.p1 r0 = new v.p1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f33804d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33805e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.f33803c
            n1.i r11 = r0.f33802b
            n1.z r12 = r0.f33801a
            cf.n5.y(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            cf.n5.y(r13)
        L3c:
            r0.f33801a = r10
            r0.f33802b = r12
            r0.f33803c = r11
            r0.f33805e = r3
            java.lang.Object r13 = r10.a(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            n1.h r13 = (n1.h) r13
            java.lang.Object r2 = r13.f28305a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L55:
            if (r6 >= r4) goto L7c
            java.lang.Object r7 = r2.get(r6)
            n1.q r7 = (n1.q) r7
            if (r11 == 0) goto L71
            boolean r8 = r7.b()
            if (r8 != 0) goto L6f
            boolean r8 = r7.f28324h
            if (r8 != 0) goto L6f
            boolean r7 = r7.f28320d
            if (r7 == 0) goto L6f
            r7 = r3
            goto L75
        L6f:
            r7 = r5
            goto L75
        L71:
            boolean r7 = n1.o.a(r7)
        L75:
            if (r7 != 0) goto L79
            r2 = r5
            goto L7d
        L79:
            int r6 = r6 + 1
            goto L55
        L7c:
            r2 = r3
        L7d:
            if (r2 == 0) goto L3c
            java.lang.Object r10 = r13.f28305a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x1.b(n1.z, boolean, n1.i, cg.a):java.lang.Object");
    }

    public static Object d(n1.a0 a0Var, af.e1 e1Var, p5 p5Var, kg.c cVar, cg.i iVar, int i4) {
        af.e1 e1Var2 = (i4 & 2) != 0 ? null : e1Var;
        Object obj = p5Var;
        if ((i4 & 4) != 0) {
            obj = f33873a;
        }
        Object objM = ug.e0.m(new af.u1(a0Var, obj, e1Var2, (i4 & 8) != 0 ? null : cVar, (ag.c) null, 23), iVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd A[LOOP:1: B:23:0x005f->B:44:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009e -> B:13:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(n1.z r13, n1.i r14, cg.a r15) {
        /*
            boolean r0 = r15 instanceof v.w1
            if (r0 == 0) goto L13
            r0 = r15
            v.w1 r0 = (v.w1) r0
            int r1 = r0.f33862d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33862d = r1
            goto L18
        L13:
            v.w1 r0 = new v.w1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f33861c
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33862d
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3b
            if (r2 != r3) goto L33
            n1.i r13 = r0.f33860b
            n1.z r14 = r0.f33859a
            cf.n5.y(r15)
        L2e:
            r12 = r14
            r14 = r13
            r13 = r12
            goto La1
        L33:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3b:
            n1.i r13 = r0.f33860b
            n1.z r14 = r0.f33859a
            cf.n5.y(r15)
            goto L56
        L43:
            cf.n5.y(r15)
        L46:
            r0.f33859a = r13
            r0.f33860b = r14
            r0.f33862d = r5
            java.lang.Object r15 = r13.a(r14, r0)
            if (r15 != r1) goto L53
            goto La0
        L53:
            r12 = r14
            r14 = r13
            r13 = r12
        L56:
            n1.h r15 = (n1.h) r15
            java.lang.Object r15 = r15.f28305a
            int r2 = r15.size()
            r6 = r4
        L5f:
            if (r6 >= r2) goto Lc0
            java.lang.Object r7 = r15.get(r6)
            n1.q r7 = (n1.q) r7
            boolean r7 = n1.o.b(r7)
            if (r7 != 0) goto Lbd
            int r2 = r15.size()
            r6 = r4
        L72:
            if (r6 >= r2) goto L92
            java.lang.Object r7 = r15.get(r6)
            n1.q r7 = (n1.q) r7
            boolean r8 = r7.b()
            if (r8 != 0) goto Lb8
            n1.a0 r8 = r14.f28360e
            long r8 = r8.P
            long r10 = r14.e()
            boolean r7 = n1.o.e(r7, r8, r10)
            if (r7 == 0) goto L8f
            goto Lb8
        L8f:
            int r6 = r6 + 1
            goto L72
        L92:
            r0.f33859a = r14
            r0.f33860b = r13
            r0.f33862d = r3
            n1.i r15 = n1.i.f28311c
            java.lang.Object r15 = r14.a(r15, r0)
            if (r15 != r1) goto L2e
        La0:
            return r1
        La1:
            n1.h r15 = (n1.h) r15
            java.lang.Object r15 = r15.f28305a
            int r2 = r15.size()
            r6 = r4
        Laa:
            if (r6 >= r2) goto L46
            java.lang.Object r7 = r15.get(r6)
            n1.q r7 = (n1.q) r7
            boolean r7 = r7.b()
            if (r7 == 0) goto Lba
        Lb8:
            r13 = 0
            return r13
        Lba:
            int r6 = r6 + 1
            goto Laa
        Lbd:
            int r6 = r6 + 1
            goto L5f
        Lc0:
            java.lang.Object r13 = r15.get(r4)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: v.x1.e(n1.z, n1.i, cg.a):java.lang.Object");
    }
}
