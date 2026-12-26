package cf;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class nd extends cg.i implements kg.e {
    public Object C;
    public Set D;
    public od E;
    public Iterator F;
    public Object G;
    public String H;
    public String I;
    public yc J;
    public String K;
    public yc L;
    public String M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ od V;
    public final /* synthetic */ Set W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set f4429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f4430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f4431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(od odVar, Set set, ag.c cVar) {
        super(2, cVar);
        this.V = odVar;
        this.W = set;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        nd ndVar = new nd(this.V, this.W, cVar);
        ndVar.U = obj;
        return ndVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((nd) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0093: MOVE (r4 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:148), block:B:13:0x008f */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x009c: MOVE (r6 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]) (LINE:157), block:B:13:0x008f */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00a8: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]) (LINE:169), block:B:13:0x008f */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x009e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]) (LINE:159), block:B:13:0x008f */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x00a0: MOVE (r8 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]) (LINE:161), block:B:13:0x008f */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x008f: MOVE (r11 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]) (LINE:144), block:B:13:0x008f */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x0567 -> B:88:0x0346). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x062f -> B:26:0x0158). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0155 -> B:26:0x0158). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0301 -> B:296:0x0305). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17711. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 1771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.nd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
