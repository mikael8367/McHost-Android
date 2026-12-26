package df;

import com.mcdroid.service.ServerService;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q2 extends cg.i implements kg.c {
    public final /* synthetic */ ServerService C;
    public final /* synthetic */ xe.g D;
    public final /* synthetic */ File E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l4 f20129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ServerService f20130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f20131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f20132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public zg.d f20133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20134f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(ServerService serverService, xe.g gVar, File file, boolean z2, boolean z8, ag.c cVar) {
        super(1, cVar);
        this.C = serverService;
        this.D = gVar;
        this.E = file;
        this.F = z2;
        this.G = z8;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new q2(this.C, this.D, this.E, this.F, this.G, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((q2) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r15 == r0) goto L23;
     */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r14.f20134f
            r2 = 2
            r3 = 1
            com.mcdroid.service.ServerService r4 = r14.C
            if (r1 == 0) goto L32
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            cf.n5.y(r15)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            goto L7c
        L13:
            r0 = move-exception
            r15 = r0
            goto L94
        L17:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1f:
            zg.d r1 = r14.f20133e
            java.io.File r3 = r14.f20132d
            xe.g r5 = r14.f20131c
            com.mcdroid.service.ServerService r6 = r14.f20130b
            df.l4 r7 = r14.f20129a
            cf.n5.y(r15)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r8 = r7
            r7 = r5
            r5 = r8
            r8 = r3
        L30:
            r9 = r1
            goto L5d
        L32:
            cf.n5.y(r15)
            df.l4 r7 = r4.w()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            xe.g r5 = r14.D     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            java.io.File r15 = r14.E     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            zg.d r1 = r4.f18781d     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            ve.d0 r6 = r4.v()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20129a = r7     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20130b = r4     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20131c = r5     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20132d = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20133e = r1     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20134f = r3     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            java.lang.Boolean r3 = r6.k()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            if (r3 != r0) goto L56
            goto L7b
        L56:
            r6 = r7
            r7 = r5
            r5 = r6
            r8 = r15
            r15 = r3
            r6 = r4
            goto L30
        L5d:
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            boolean r10 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            boolean r11 = r14.F     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            boolean r12 = r14.G     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r15 = 0
            r14.f20129a = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20130b = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20131c = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20132d = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20133e = r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r14.f20134f = r2     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r13 = r14
            java.lang.Object r15 = r5.M(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            if (r15 != r0) goto L7c
        L7b:
            return r0
        L7c:
            java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            boolean r15 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            if (r15 != 0) goto L9c
            java.lang.String r15 = "[Plugin network] Plugin relay is not configured for this route."
            java.util.List r0 = com.mcdroid.service.ServerService.f18777k0     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            r4.l(r15)     // Catch: java.util.concurrent.CancellationException -> L13 java.lang.Exception -> L8c ug.f2 -> L95
            goto L9c
        L8c:
            java.util.List r15 = com.mcdroid.service.ServerService.f18777k0
            java.lang.String r15 = "[Plugin network] Relay could not be prepared; normal Minecraft startup continues."
            r4.l(r15)
            goto L9c
        L94:
            throw r15
        L95:
            java.util.List r15 = com.mcdroid.service.ServerService.f18777k0
            java.lang.String r15 = "[Plugin network] Relay preparation timed out; normal Minecraft startup continues."
            r4.l(r15)
        L9c:
            vf.r r15 = vf.r.f34459a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: df.q2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
