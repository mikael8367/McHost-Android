package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class cj extends cg.i implements kg.e {
    public int C;
    public long D;
    public long E;
    public int F;
    public final /* synthetic */ long G;
    public final /* synthetic */ long H;
    public final /* synthetic */ File I;
    public final /* synthetic */ kg.c J;
    public final /* synthetic */ String K;
    public final /* synthetic */ dj L;
    public final /* synthetic */ kg.f M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f3443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dj f3444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.c f3446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kg.f f3447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(long j, long j10, File file, kg.c cVar, String str, dj djVar, kg.f fVar, ag.c cVar2) {
        super(2, cVar2);
        this.G = j;
        this.H = j10;
        this.I = file;
        this.J = cVar;
        this.K = str;
        this.L = djVar;
        this.M = fVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new cj(this.G, this.H, this.I, this.J, this.K, this.L, this.M, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((cj) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[Catch: Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:6:0x0021, B:36:0x00ba, B:34:0x00a4), top: B:60:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b A[Catch: Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:42:0x0105, B:44:0x010b, B:48:0x0110, B:38:0x00c3, B:49:0x0119, B:50:0x0124), top: B:59:0x0105 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0110 A[Catch: Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:42:0x0105, B:44:0x010b, B:48:0x0110, B:38:0x00c3, B:49:0x0119, B:50:0x0124), top: B:59:0x0105 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0102 -> B:59:0x0105). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.cj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
