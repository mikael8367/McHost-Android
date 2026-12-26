package df;

import android.content.Context;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j4 extends cg.i implements kg.e {
    public l4 C;
    public Iterator D;
    public m E;
    public vf.r F;
    public int[] G;
    public ug.i1 H;
    public ug.i1 I;
    public ug.i1 J;
    public long K;
    public int L;
    public int M;
    public int N;
    public int O;
    public /* synthetic */ Object P;
    public final /* synthetic */ l4 Q;
    public final /* synthetic */ xe.g R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ ug.c0 U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f19956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f19957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w3 f19959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u3 f19961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(l4 l4Var, xe.g gVar, Context context, boolean z2, ug.c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.Q = l4Var;
        this.R = gVar;
        this.S = context;
        this.T = z2;
        this.U = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        j4 j4Var = new j4(this.Q, this.R, this.S, this.T, this.U, cVar);
        j4Var.P = obj;
        return j4Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j4) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0a57: MOVE (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:2648), block:B:403:0x0a54 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0234: MOVE (r12 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:565), block:B:57:0x0234 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x023c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:573), block:B:60:0x0239 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x05fa -> B:205:0x05c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x0640 -> B:228:0x0646). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:239:0x06e1 -> B:240:0x06e6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:242:0x06ef -> B:241:0x06eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:474:0x0cb8 -> B:476:0x0cbc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 44761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instruction units count: 4476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.j4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
