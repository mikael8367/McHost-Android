package gf;

import android.content.Context;
import cf.n5;
import cf.nf;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends cg.i implements kg.e {
    public File C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public String H;
    public boolean I;
    public int J;
    public final /* synthetic */ z K;
    public final /* synthetic */ String L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ String N;
    public final /* synthetic */ kg.a O;
    public final /* synthetic */ kg.c P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f22711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public xe.g f22712f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(z zVar, String str, boolean z2, String str2, kg.a aVar, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.K = zVar;
        this.L = str;
        this.M = z2;
        this.N = str2;
        this.O = aVar;
        this.P = cVar;
    }

    public static final void j(int i4, String str) {
        Object objI;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(i4);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str2 = (String) objI;
            if (str2 != null) {
                str = str2;
            }
        }
        throw new nf(str);
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new q0(this.K, this.L, this.M, this.N, this.O, this.P, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 17, insn: 0x016c: MOVE (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:365), block:B:57:0x0169 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0178: MOVE (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:377), block:B:59:0x0172 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0181: MOVE (r8 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:386), block:B:61:0x017e */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r56) {
        /*
            Method dump skipped, instruction units count: 2440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
