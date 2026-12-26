package cf;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends cg.i implements kg.e {
    public Collection C;
    public int D;
    public int E;
    public int F;
    public /* synthetic */ Object G;
    public final /* synthetic */ OkHttpClient H;
    public final /* synthetic */ File I;
    public final /* synthetic */ kg.c J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OkHttpClient f4180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.c f4182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f4183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f4185f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(OkHttpClient okHttpClient, File file, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.H = okHttpClient;
        this.I = file;
        this.J = cVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        l lVar = new l(this.H, this.I, this.J, cVar);
        lVar.G = obj;
        return lVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x016b A[Catch: all -> 0x01e8, TRY_LEAVE, TryCatch #4 {all -> 0x01e8, blocks: (B:50:0x0165, B:52:0x016b, B:58:0x0198, B:49:0x0156), top: B:98:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0186 A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0035, blocks: (B:7:0x002f, B:54:0x0186), top: B:96:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00cd -> B:21:0x00ce). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0194 -> B:57:0x0195). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01dc -> B:65:0x01df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
