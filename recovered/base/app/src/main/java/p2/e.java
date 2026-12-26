package p2;

import ug.c0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f29584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f29585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f29586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z2, h hVar, long j, ag.c cVar) {
        super(2, cVar);
        this.f29584b = z2;
        this.f29585c = hVar;
        this.f29586d = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new e(this.f29584b, this.f29585c, this.f29586d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4.a(r5, r10.f29586d, r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r1.a(r10.f29586d, r4, r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        return r0;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r10.f29583a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            cf.n5.y(r11)
            goto L47
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L18:
            cf.n5.y(r11)
            r6 = r10
            goto L47
        L1d:
            cf.n5.y(r11)
            boolean r11 = r10.f29584b
            p2.h r1 = r10.f29585c
            if (r11 != 0) goto L37
            m1.d r4 = r1.f29593a
            long r5 = m2.p.f28126b
            r10.f29583a = r3
            long r7 = r10.f29586d
            r9 = r10
            java.lang.Object r11 = r4.a(r5, r7, r9)
            r6 = r9
            if (r11 != r0) goto L47
            goto L46
        L37:
            r6 = r10
            m1.d r1 = r1.f29593a
            long r4 = m2.p.f28126b
            r6.f29583a = r2
            long r2 = r6.f29586d
            java.lang.Object r11 = r1.a(r2, r4, r6)
            if (r11 != r0) goto L47
        L46:
            return r0
        L47:
            vf.r r11 = vf.r.f34459a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
