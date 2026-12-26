package qf;

import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final dh.b f30879i = new dh.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f30880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n5 f30881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s5 f30882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j7 f30883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.a f30884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f30885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kg.c f30887h;

    public o4(p2 gateway, n5 n5Var, s5 store, j7 gate, kf.y yVar) {
        h4 h4Var = h4.f30683a;
        LinkedHashSet shopIds = p2.B;
        kotlin.jvm.internal.m.f(gateway, "gateway");
        kotlin.jvm.internal.m.f(store, "store");
        kotlin.jvm.internal.m.f(gate, "gate");
        kotlin.jvm.internal.m.f(shopIds, "shopIds");
        this.f30880a = gateway;
        this.f30881b = n5Var;
        this.f30882c = store;
        this.f30883d = gate;
        this.f30884e = h4Var;
        this.f30885f = shopIds;
        this.f30886g = "premium_monthly";
        this.f30887h = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a(b1 b1Var, String str, p4 p4Var, cg.c cVar) throws Throwable {
        i4 i4Var;
        kotlin.jvm.internal.c0 c0Var;
        p4 p4VarA;
        p4 p4Var2;
        p4 p4Var3;
        Boolean bool;
        b1 b1Var2 = b1Var;
        p4 p4Var4 = p4Var;
        if (cVar instanceof i4) {
            i4Var = (i4) cVar;
            int i4 = i4Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i4Var.C = i4 - Integer.MIN_VALUE;
            } else {
                i4Var = new i4(this, cVar);
            }
        } else {
            i4Var = new i4(this, cVar);
        }
        i4 i4Var2 = i4Var;
        Object objH = i4Var2.f30720e;
        bg.a aVar = bg.a.f2840a;
        int i10 = i4Var2.C;
        boolean z2 = false;
        j7 j7Var = this.f30883d;
        s5 s5Var = this.f30882c;
        if (i10 == 0) {
            cf.n5.y(objH);
            long jLongValue = ((Number) this.f30884e.invoke()).longValue();
            long j = b1Var2.f30531d;
            String str2 = b1Var2.f30528a;
            if (jLongValue - j > 345600000) {
                s5Var.e(str2);
                return p4Var4;
            }
            if (str == null || sg.k.s0(str)) {
                return p4.a(p4Var4, 0, 0, 0, true, 47);
            }
            c0Var = new kotlin.jvm.internal.c0();
            c0Var.f26126a = x5.f31128d;
            bf.i3 i3Var = new bf.i3(c0Var, this, b1Var2, str, (ag.c) null);
            i4Var2.f30716a = b1Var2;
            i4Var2.f30717b = p4Var4;
            i4Var2.f30718c = c0Var;
            i4Var2.C = 1;
            objH = j7Var.h(str2, true, i3Var, i4Var2);
            if (objH != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            c0Var = i4Var2.f30718c;
            p4 p4Var5 = i4Var2.f30717b;
            b1 b1Var3 = i4Var2.f30716a;
            cf.n5.y(objH);
            p4Var4 = p4Var5;
            b1Var2 = b1Var3;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p4Var2 = i4Var2.f30719d;
            b1Var2 = i4Var2.f30716a;
            cf.n5.y(objH);
        }
        bool = (Boolean) objH;
        if (bool.booleanValue()) {
            j7Var.F(b1Var2.f30528a);
        }
        if (bool.booleanValue()) {
            p4VarA = p4Var2;
            p4Var3 = p4VarA;
            z2 = true;
        } else {
            p4Var3 = p4Var2;
        }
        if (z2) {
            s5Var.e(b1Var2.f30528a);
            return p4Var3;
        }
        s5Var.c(b1.a(b1Var2, 0L, 47));
        return p4.a(p4Var3, 0, 0, 0, true, 39);
        if (!((Boolean) objH).booleanValue() || !((x5) c0Var.f26126a).f31129a) {
            return p4.a(p4Var4, 0, 0, 0, true, 39);
        }
        sg.i iVar = q2.f30958a;
        String str3 = b1Var2.f30528a;
        s5Var.b(q2.h(str3));
        p4VarA = p4.a(p4Var4, p4Var4.f30931a + 1, 0, 0, false, 62);
        if (!((x5) c0Var.f26126a).f31131c && j7Var.G(str3, false)) {
            i4Var2.f30716a = b1Var2;
            i4Var2.f30717b = null;
            i4Var2.f30718c = null;
            i4Var2.f30719d = p4VarA;
            i4Var2.C = 2;
            objH = ((p2) this.f30880a).a(str3, i4Var2);
            if (objH != aVar) {
                p4Var2 = p4VarA;
                bool = (Boolean) objH;
                if (bool.booleanValue()) {
                    j7Var.F(b1Var2.f30528a);
                }
                if (bool.booleanValue()) {
                    p4VarA = p4Var2;
                    p4Var3 = p4VarA;
                    z2 = true;
                } else {
                    p4Var3 = p4Var2;
                }
            }
            return aVar;
        }
        p4Var3 = p4VarA;
        z2 = true;
        if (z2) {
            s5Var.e(b1Var2.f30528a);
            return p4Var3;
        }
        s5Var.c(b1.a(b1Var2, 0L, 47));
        return p4.a(p4Var3, 0, 0, 0, true, 39);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:145:0x032f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0335  */
    /* JADX WARN: Code duplicated, block: B:149:0x0366  */
    /* JADX WARN: Code duplicated, block: B:157:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0208 A[LOOP:0: B:85:0x01f8->B:89:0x0208, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x0217  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x02d9 -> B:16:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x03b8 -> B:142:0x0323). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r37, qf.p4 r38, cg.c r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.o4.b(java.lang.String, qf.p4, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0220  */
    /* JADX WARN: Code duplicated, block: B:69:0x0241  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0352 -> B:113:0x0356). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:163:0x046a -> B:72:0x0261). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:191:0x0538 -> B:192:0x053b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0241 -> B:70:0x024a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.lang.String r34, qf.p4 r35, cg.c r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.o4.c(java.lang.String, qf.p4, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r6, cg.c r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof qf.m4
            if (r0 == 0) goto L13
            r0 = r7
            qf.m4 r0 = (qf.m4) r0
            int r1 = r0.f30832d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30832d = r1
            goto L18
        L13:
            qf.m4 r0 = new qf.m4
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f30830b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30832d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r7)
            goto L5b
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.String r6 = r0.f30829a
            cf.n5.y(r7)
            goto L4d
        L38:
            cf.n5.y(r7)
            qf.p4 r7 = new qf.p4
            r2 = 63
            r7.<init>(r2)
            r0.f30829a = r6
            r0.f30832d = r4
            java.lang.Object r7 = r5.c(r6, r7, r0)
            if (r7 != r1) goto L4d
            goto L5a
        L4d:
            qf.p4 r7 = (qf.p4) r7
            r2 = 0
            r0.f30829a = r2
            r0.f30832d = r3
            java.lang.Object r7 = r5.b(r6, r7, r0)
            if (r7 != r1) goto L5b
        L5a:
            return r1
        L5b:
            qf.p4 r7 = (qf.p4) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.o4.d(java.lang.String, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(j1 j1Var, p4 p4Var, cg.c cVar) throws Throwable {
        n4 n4Var;
        if (cVar instanceof n4) {
            n4Var = (n4) cVar;
            int i4 = n4Var.f30851e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n4Var.f30851e = i4 - Integer.MIN_VALUE;
            } else {
                n4Var = new n4(this, cVar);
            }
        } else {
            n4Var = new n4(this, cVar);
        }
        Object objA = n4Var.f30849c;
        bg.a aVar = bg.a.f2840a;
        int i10 = n4Var.f30851e;
        j7 j7Var = this.f30883d;
        if (i10 == 0) {
            cf.n5.y(objA);
            boolean z2 = j1Var.f30743e;
            String str = j1Var.f30739a;
            if (!z2 && j7Var.G(str, false)) {
                long jLongValue = ((Number) this.f30884e.invoke()).longValue();
                long j = j1Var.f30746h;
                long j10 = jLongValue - j;
                if (j > 0 && j10 >= 129600000) {
                    n4Var.f30847a = j1Var;
                    n4Var.f30848b = p4Var;
                    n4Var.f30851e = 1;
                    objA = ((p2) this.f30880a).a(str, n4Var);
                    if (objA == aVar) {
                        return aVar;
                    }
                }
            }
            return p4Var;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p4Var = n4Var.f30848b;
        j1Var = n4Var.f30847a;
        cf.n5.y(objA);
        p4 p4Var2 = p4Var;
        if (!((Boolean) objA).booleanValue()) {
            return p4.a(p4Var2, 0, 0, 0, false, 55);
        }
        j7Var.F(j1Var.f30739a);
        return p4.a(p4Var2, 0, p4Var2.f30932b + 1, 0, false, 61);
    }
}
