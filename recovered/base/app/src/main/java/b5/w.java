package b5;

import cf.n5;
import cf.sj;
import cf.th;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kg.a f2118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f2119c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i[] f2122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dh.h f2123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final wf.k f2124h;

    public w(int i4, kg.a aVar) {
        this.f2117a = i4;
        this.f2118b = aVar;
        this.f2122f = new i[i4];
        int i10 = dh.i.f20326a;
        this.f2123g = new dh.h(i4);
        this.f2124h = new wf.k(i4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(cg.c cVar) {
        u uVar;
        wf.k kVar = this.f2124h;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i4 = uVar.f2110c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                uVar.f2110c = i4 - Integer.MIN_VALUE;
            } else {
                uVar = new u(this, cVar);
            }
        } else {
            uVar = new u(this, cVar);
        }
        Object obj = uVar.f2108a;
        bg.a aVar = bg.a.f2840a;
        int i10 = uVar.f2110c;
        dh.h hVar = this.f2123g;
        if (i10 == 0) {
            n5.y(obj);
            uVar.f2110c = 1;
            if (hVar.a(uVar) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f2119c;
            reentrantLock.lock();
            try {
                if (this.f2121e) {
                    sj.u(21, "Connection pool is closed");
                    throw null;
                }
                if (kVar.isEmpty() && this.f2120d < this.f2117a) {
                    i iVar = new i((g5.a) this.f2118b.invoke());
                    i[] iVarArr = this.f2122f;
                    int i11 = this.f2120d;
                    this.f2120d = i11 + 1;
                    iVarArr[i11] = iVar;
                    kVar.addLast(iVar);
                }
                i iVar2 = (i) kVar.removeLast();
                reentrantLock.unlock();
                return iVar2;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            hVar.c();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:29:0x006c, B:31:0x0070, B:35:0x0078, B:39:0x007f), top: B:44:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:29:0x006c, B:31:0x0070, B:35:0x0078, B:39:0x007f), top: B:44:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:29:0x006c, B:31:0x0070, B:35:0x0078, B:39:0x007f), top: B:44:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0059 -> B:24:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r9, b5.d r11, cg.c r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof b5.v
            if (r0 == 0) goto L13
            r0 = r12
            b5.v r0 = (b5.v) r0
            int r1 = r0.f2116f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2116f = r1
            goto L18
        L13:
            b5.v r0 = new b5.v
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f2114d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f2116f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r9 = r0.f2111a
            kotlin.jvm.internal.c0 r11 = r0.f2113c
            kg.a r2 = r0.f2112b
            cf.n5.y(r12)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L2e:
            r12 = move-exception
            goto L67
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            cf.n5.y(r12)
        L3b:
            kotlin.jvm.internal.c0 r12 = new kotlin.jvm.internal.c0
            r12.<init>()
            a0.j r2 = new a0.j     // Catch: java.lang.Throwable -> L65
            r5 = 5
            r2.<init>(r12, r8, r4, r5)     // Catch: java.lang.Throwable -> L65
            r0.f2112b = r11     // Catch: java.lang.Throwable -> L65
            r0.f2113c = r12     // Catch: java.lang.Throwable -> L65
            r0.f2111a = r9     // Catch: java.lang.Throwable -> L65
            r0.f2116f = r3     // Catch: java.lang.Throwable -> L65
            long r5 = ug.e0.M(r9)     // Catch: java.lang.Throwable -> L65
            java.lang.Object r2 = ug.e0.Q(r5, r2, r0)     // Catch: java.lang.Throwable -> L65
            if (r2 != r1) goto L59
            return r1
        L59:
            r2 = r11
            r11 = r12
        L5b:
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r4
            goto L6c
        L60:
            r7 = r2
            r2 = r11
            r11 = r12
            r12 = r7
            goto L67
        L65:
            r2 = move-exception
            goto L60
        L67:
            r7 = r12
            r12 = r11
            r11 = r2
            r2 = r0
            r0 = r7
        L6c:
            boolean r5 = r0 instanceof ug.f2     // Catch: java.lang.Throwable -> L74
            if (r5 == 0) goto L76
            r11.invoke()     // Catch: java.lang.Throwable -> L74
            goto L7d
        L74:
            r9 = move-exception
            goto L80
        L76:
            if (r0 != 0) goto L7f
            java.lang.Object r12 = r12.f26126a     // Catch: java.lang.Throwable -> L74
            if (r12 == 0) goto L7d
            return r12
        L7d:
            r0 = r2
            goto L3b
        L7f:
            throw r0     // Catch: java.lang.Throwable -> L74
        L80:
            java.lang.Object r10 = r12.f26126a
            b5.i r10 = (b5.i) r10
            if (r10 == 0) goto L89
            r8.e(r10)
        L89:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.w.b(long, b5.d, cg.c):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f2119c;
        reentrantLock.lock();
        try {
            this.f2121e = true;
            for (i iVar : this.f2122f) {
                if (iVar != null) {
                    iVar.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void d(StringBuilder sb2) {
        wf.k kVar = this.f2124h;
        ReentrantLock reentrantLock = this.f2119c;
        reentrantLock.lock();
        try {
            xf.b bVarR = th.r();
            int i4 = kVar.f35058c;
            for (int i10 = 0; i10 < i4; i10++) {
                bVarR.add(kVar.get(i10));
            }
            xf.b bVarG = th.g(bVarR);
            sb2.append('\t' + toString() + " (");
            sb2.append("capacity=" + this.f2117a + ", ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("permits=");
            dh.h hVar = this.f2123g;
            hVar.getClass();
            sb3.append(Math.max(dh.g.C.get(hVar), 0));
            sb3.append(", ");
            sb2.append(sb3.toString());
            sb2.append("queue=(size=" + bVarG.a() + ")[" + wf.m.s0(bVarG, null, null, null, null, 63) + ']');
            sb2.append(")");
            sb2.append('\n');
            i[] iVarArr = this.f2122f;
            int length = iVarArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                i iVar = iVarArr[i12];
                i11++;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("\t\t[");
                sb4.append(i11);
                sb4.append("] - ");
                sb4.append(iVar != null ? iVar.f2061a.toString() : null);
                sb2.append(sb4.toString());
                sb2.append('\n');
                if (iVar != null) {
                    iVar.X(sb2);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(i connection) {
        kotlin.jvm.internal.m.f(connection, "connection");
        ReentrantLock reentrantLock = this.f2119c;
        reentrantLock.lock();
        try {
            this.f2124h.addLast(connection);
            reentrantLock.unlock();
            this.f2123g.c();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
