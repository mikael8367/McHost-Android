package df;

import com.mcdroid.service.ServerService;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends cg.i implements kg.e {
    public xe.g C;
    public xe.f D;
    public boolean E;
    public boolean F;
    public long G;
    public int H;
    public int I;
    public int J;
    public /* synthetic */ Object K;
    public final /* synthetic */ ServerService L;
    public final /* synthetic */ xe.g M;
    public final /* synthetic */ ug.s N;
    public final /* synthetic */ boolean O;
    public final /* synthetic */ Long P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f19902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ServerService f19903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f19904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ug.s f19905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f19906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f19907f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(ServerService serverService, xe.g gVar, ug.s sVar, boolean z2, Long l10, long j, boolean z8, ag.c cVar) {
        super(2, cVar);
        this.L = serverService;
        this.M = gVar;
        this.N = sVar;
        this.O = z2;
        this.P = l10;
        this.Q = j;
        this.R = z8;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        h3 h3Var = new h3(this.L, this.M, this.N, this.O, this.P, this.Q, this.R, cVar);
        h3Var.K = obj;
        return h3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00f0: MOVE (r2 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:241), block:B:34:0x00eb */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00f1: MOVE (r3 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:242), block:B:34:0x00eb */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00f2: MOVE (r4 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:243), block:B:34:0x00eb */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0360: MOVE (r9 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:865), block:B:90:0x0360 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x00f3: MOVE (r10 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:244), block:B:34:0x00eb */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00eb: MOVE (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:236), block:B:34:0x00eb */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 26281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r38) {
        /*
            Method dump skipped, instruction units count: 2628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.h3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
