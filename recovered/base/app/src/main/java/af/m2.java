package af;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends cg.i implements kg.e {
    public int C;
    public int D;
    public int E;
    public int F;
    public final /* synthetic */ p3 G;
    public final /* synthetic */ int H;
    public final /* synthetic */ int I;
    public final /* synthetic */ n2 J;
    public final /* synthetic */ o2 K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o2 f682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n2 f683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r3 f686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f687f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(p3 p3Var, int i4, int i10, n2 n2Var, o2 o2Var, ag.c cVar) {
        super(2, cVar);
        this.G = p3Var;
        this.H = i4;
        this.I = i10;
        this.J = n2Var;
        this.K = o2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new m2(this.G, this.H, this.I, this.J, this.K, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:28:0x013d  */
    /* JADX WARN: Code duplicated, block: B:31:0x016b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0171  */
    /* JADX WARN: Code duplicated, block: B:35:0x017b  */
    /* JADX WARN: Code duplicated, block: B:36:0x017e  */
    /* JADX WARN: Code duplicated, block: B:38:0x019c  */
    /* JADX WARN: Code duplicated, block: B:40:0x01a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x016b -> B:32:0x016f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x01a4 -> B:41:0x01a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:38:0x019c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.m2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
