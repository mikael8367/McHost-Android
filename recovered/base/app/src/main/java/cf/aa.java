package cf;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class aa extends cg.i implements kg.e {
    public Iterator C;
    public int D;
    public int E;
    public /* synthetic */ Object F;
    public final /* synthetic */ wa G;
    public final /* synthetic */ String H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public we.d f3222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f3224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public wa f3227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(wa waVar, String str, ag.c cVar) {
        super(2, cVar);
        this.G = waVar;
        this.H = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        aa aaVar = new aa(this.G, this.H, cVar);
        aaVar.F = obj;
        return aaVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((aa) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0286  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0094  */
    /* JADX WARN: Code duplicated, block: B:24:0x00af  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d A[Catch: all -> 0x016e, TryCatch #2 {all -> 0x016e, blocks: (B:35:0x00e9, B:37:0x010d, B:39:0x011f, B:41:0x0125, B:43:0x0140, B:45:0x014f), top: B:119:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:75:0x01da  */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dd A[PHI: r0
      0x01dd: PHI (r0v11 we.d) = (r0v4 we.d), (r0v8 we.d), (r0v13 we.d) binds: [B:23:0x00ad, B:76:0x01dc, B:75:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x022b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0256 A[Catch: all -> 0x026b, TryCatch #0 {all -> 0x026b, blocks: (B:90:0x0232, B:92:0x0256, B:94:0x0267, B:97:0x026d), top: B:115:0x0232 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02c0 -> B:109:0x02c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01cb -> B:72:0x01d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01d5 -> B:74:0x01d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.aa.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
