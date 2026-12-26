package af;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.i implements kg.e {
    public /* synthetic */ Object C;
    public final /* synthetic */ x D;
    public final /* synthetic */ String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f769f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, String str, ag.c cVar) {
        super(2, cVar);
        this.D = xVar;
        this.E = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        q qVar = new q(this.D, this.E, cVar);
        qVar.C = obj;
        return qVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((q) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        return bg.a.f2840a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0262  */
    /* JADX WARN: Code duplicated, block: B:102:0x027b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0288  */
    /* JADX WARN: Code duplicated, block: B:106:0x0290  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:123:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0226 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:15:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:18:0x00af  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x0133  */
    /* JADX WARN: Code duplicated, block: B:58:0x0150  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x02e2 -> B:7:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
