package androidx.compose.foundation.gestures;

import cf.h2;
import r1.h;
import u.e1;
import v.a1;
import v.b1;
import v.c1;
import v.d1;
import v.i;
import v.i1;
import v.j;
import v.n;
import v.r0;
import w.k;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f1121a = new h2(3, null, 8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f1122b = new c1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f1123c = new h(b1.f33672a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f1124d = new a1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d1 f1125e = new d1();

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(n1.z r5, cg.a r6) {
        /*
            boolean r0 = r6 instanceof v.e1
            if (r0 == 0) goto L13
            r0 = r6
            v.e1 r0 = (v.e1) r0
            int r1 = r0.f33706c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f33706c = r1
            goto L18
        L13:
            v.e1 r0 = new v.e1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f33705b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f33706c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            n1.z r5 = r0.f33704a
            cf.n5.y(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            cf.n5.y(r6)
        L34:
            r0.f33704a = r5
            r0.f33706c = r3
            n1.i r6 = n1.i.f28310b
            java.lang.Object r6 = r5.a(r6, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            n1.h r6 = (n1.h) r6
            int r2 = r6.f28308d
            r4 = 6
            if (r2 != r4) goto L34
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.a.a(n1.z, cg.a):java.lang.Object");
    }

    public static o b(o oVar, i1 i1Var, r0 r0Var, e1 e1Var, boolean z2, boolean z8, n nVar, k kVar) {
        j.A.getClass();
        return oVar.j(new ScrollableElement(i1Var, r0Var, e1Var, z2, z8, nVar, kVar, i.f33741c));
    }
}
