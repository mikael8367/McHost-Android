package qf;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o4 f30661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.b f30662c;

    public g4(Context context, p2 billing, v3 verification, a6 ledger) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(billing, "billing");
        kotlin.jvm.internal.m.f(verification, "verification");
        kotlin.jvm.internal.m.f(ledger, "ledger");
        this.f30660a = context;
        this.f30661b = new o4(billing, new n5(verification, ledger, billing), (s5) billing.f30904c.getValue(), billing.f30903b, new kf.y(this, 13));
        this.f30662c = new dh.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        if (r10 == r2) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r9, cg.c r10) {
        /*
            r8 = this;
            java.lang.String r0 = "Purchase check: "
            boolean r1 = r10 instanceof qf.f4
            if (r1 == 0) goto L15
            r1 = r10
            qf.f4 r1 = (qf.f4) r1
            int r2 = r1.f30640d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f30640d = r2
            goto L1a
        L15:
            qf.f4 r1 = new qf.f4
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.f30638b
            bg.a r2 = bg.a.f2840a
            int r3 = r1.f30640d
            r4 = 2
            dh.b r5 = r8.f30662c
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L40
            if (r3 == r6) goto L3a
            if (r3 != r4) goto L32
            cf.n5.y(r10)     // Catch: java.lang.Throwable -> L2f
            goto L83
        L2f:
            r9 = move-exception
            goto Lc3
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            boolean r9 = r1.f30637a
            cf.n5.y(r10)
            goto L5e
        L40:
            cf.n5.y(r10)
            if (r9 == 0) goto L50
            r1.f30637a = r9
            r1.f30640d = r6
            java.lang.Object r10 = r5.I(r1)
            if (r10 != r2) goto L5e
            goto L82
        L50:
            boolean r10 = r5.tryLock()
            if (r10 != 0) goto L5e
            qf.p4 r9 = new qf.p4
            r10 = 31
            r9.<init>(r10)
            return r9
        L5e:
            com.google.firebase.auth.FirebaseAuth r10 = com.google.firebase.auth.FirebaseAuth.getInstance()     // Catch: java.lang.Throwable -> L2f
            ab.d r10 = r10.f18329f     // Catch: java.lang.Throwable -> L2f
            if (r10 == 0) goto L6b
            ab.z r10 = r10.f333b     // Catch: java.lang.Throwable -> L2f
            java.lang.String r10 = r10.f387a     // Catch: java.lang.Throwable -> L2f
            goto L6c
        L6b:
            r10 = r7
        L6c:
            qf.o4 r3 = r8.f30661b     // Catch: java.lang.Throwable -> L2f
            if (r10 == 0) goto L77
            java.util.List r6 = qf.p2.A     // Catch: java.lang.Throwable -> L2f
            java.lang.String r10 = qf.t.b(r10)     // Catch: java.lang.Throwable -> L2f
            goto L78
        L77:
            r10 = r7
        L78:
            r1.f30637a = r9     // Catch: java.lang.Throwable -> L2f
            r1.f30640d = r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r10 = r3.d(r10, r1)     // Catch: java.lang.Throwable -> L2f
            if (r10 != r2) goto L83
        L82:
            return r2
        L83:
            qf.p4 r10 = (qf.p4) r10     // Catch: java.lang.Throwable -> L2f
            java.lang.String r9 = "McHostBilling"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r10.b()     // Catch: java.lang.Throwable -> L2f
            r1.append(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L2f
            android.util.Log.i(r9, r0)     // Catch: java.lang.Throwable -> L2f
            qf.d4 r9 = qf.d4.f30589a     // Catch: java.lang.Throwable -> L2f
            android.content.Context r9 = r8.f30660a     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = "context"
            kotlin.jvm.internal.m.f(r9, r0)     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r10.f30935e     // Catch: java.lang.Throwable -> Lb6
            if (r0 != 0) goto Lb8
            boolean r0 = r10.f30934d     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lac
            goto Lb8
        Lac:
            s5.p r9 = s5.p.d(r9)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r0 = "purchase_confirm_periodic"
            r9.c(r0)     // Catch: java.lang.Throwable -> Lb6
            goto Lbf
        Lb6:
            r9 = move-exception
            goto Lbc
        Lb8:
            qf.d4.c(r9)     // Catch: java.lang.Throwable -> Lb6
            goto Lbf
        Lbc:
            cf.n5.i(r9)     // Catch: java.lang.Throwable -> L2f
        Lbf:
            r5.Q(r7)
            return r10
        Lc3:
            r5.Q(r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.g4.a(boolean, cg.c):java.lang.Object");
    }
}
