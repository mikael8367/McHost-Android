package cf;

import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public final /* synthetic */ OkHttpClient F;
    public final /* synthetic */ File G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OkHttpClient f4536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f4537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f4539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f4540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Collection f4541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(OkHttpClient okHttpClient, File file, ag.c cVar) {
        super(2, cVar);
        this.F = okHttpClient;
        this.G = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new p(this.F, this.G, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0091 -> B:17:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
