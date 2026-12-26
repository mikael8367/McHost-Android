package df;

import java.io.BufferedReader;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends cg.i implements kg.e {
    public BufferedReader C;
    public String D;
    public int E;
    public int F;
    public int G;
    public /* synthetic */ Object H;
    public final /* synthetic */ int I;
    public final /* synthetic */ l4 J;
    public final /* synthetic */ u3 K;
    public final /* synthetic */ ug.c0 L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Closeable f19934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l4 f19935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u3 f19936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ug.c0 f19937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Closeable f19938f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i4(int i4, l4 l4Var, u3 u3Var, ug.c0 c0Var, ag.c cVar, int i10) {
        super(2, cVar);
        this.f19933a = i10;
        this.I = i4;
        this.J = l4Var;
        this.K = u3Var;
        this.L = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19933a) {
            case 0:
                i4 i4Var = new i4(this.I, this.J, this.K, this.L, cVar, 0);
                i4Var.H = obj;
                return i4Var;
            default:
                i4 i4Var2 = new i4(this.I, this.J, this.K, this.L, cVar, 1);
                i4Var2.H = obj;
                return i4Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19933a) {
            case 0:
                break;
        }
        return ((i4) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0126 A[Catch: all -> 0x00e7, TryCatch #5 {all -> 0x00e7, blocks: (B:50:0x00e2, B:68:0x0161, B:60:0x0120, B:62:0x0126, B:65:0x012d), top: B:98:0x00e2, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a0 -> B:26:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x015e -> B:68:0x0161). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.i4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
