package cf;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e7 extends cg.i implements kg.e {
    public x8 C;
    public File D;
    public ag.h E;
    public String F;
    public fj G;
    public File H;
    public n6 I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public c6 O;
    public z0 P;
    public JSONObject Q;
    public JSONArray R;
    public JSONArray S;
    public JSONArray T;
    public JSONObject U;
    public String V;
    public pi W;
    public int X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3582a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public /* synthetic */ Object f3583a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f3584b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ n6 f3585b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f3586c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ xe.g f3587c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.c0 f3588d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ h7 f3589d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3590e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ g7 f3591e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n7 f3592f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ g7 f3593f0;
    public final /* synthetic */ boolean g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(n6 n6Var, xe.g gVar, h7 h7Var, g7 g7Var, g7 g7Var2, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f3585b0 = n6Var;
        this.f3587c0 = gVar;
        this.f3589d0 = h7Var;
        this.f3591e0 = g7Var;
        this.f3593f0 = g7Var2;
        this.g0 = z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object j(kotlin.jvm.internal.c0 c0Var, h7 h7Var, xe.g gVar, tc tcVar, long j, long j10, String str, sc scVar, cg.c cVar) {
        c7 c7Var;
        xe.g gVar2;
        tc tcVar2;
        String str2;
        long j11;
        long j12;
        sc scVar2;
        h7 h7Var2 = h7Var;
        if (cVar instanceof c7) {
            c7Var = (c7) cVar;
            int i4 = c7Var.E;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7Var.E = i4 - Integer.MIN_VALUE;
            } else {
                c7Var = new c7(cVar);
            }
        } else {
            c7Var = new c7(cVar);
        }
        Object obj = c7Var.D;
        bg.a aVar = bg.a.f2840a;
        int i10 = c7Var.E;
        if (i10 == 0) {
            n5.y(obj);
            xe.g gVarA = xe.g.a((xe.g) c0Var.f26126a, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, tcVar.name(), str, null, null, null, Integer.MAX_VALUE, 62);
            c0Var.f26126a = gVarA;
            kj kjVar = h7Var2.f3858b;
            c7Var.f3375a = h7Var2;
            gVar2 = gVar;
            c7Var.f3376b = gVar2;
            tcVar2 = tcVar;
            c7Var.f3377c = tcVar2;
            str2 = str;
            c7Var.f3378d = str2;
            c7Var.f3379e = scVar;
            j11 = j;
            c7Var.f3380f = j11;
            j12 = j10;
            c7Var.C = j12;
            c7Var.E = 1;
            if (kjVar.e(gVarA, c7Var) == aVar) {
                return aVar;
            }
            scVar2 = scVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j13 = c7Var.C;
            long j14 = c7Var.f3380f;
            scVar2 = c7Var.f3379e;
            String str3 = c7Var.f3378d;
            tc tcVar3 = c7Var.f3377c;
            xe.g gVar3 = c7Var.f3376b;
            h7 h7Var3 = c7Var.f3375a;
            n5.y(obj);
            str2 = str3;
            tcVar2 = tcVar3;
            j12 = j13;
            h7Var2 = h7Var3;
            j11 = j14;
            gVar2 = gVar3;
        }
        synchronized (h7Var2.f3863g) {
            try {
                xg.h1 h1Var = h7Var2.f3861e;
                Map map = (Map) h1Var.getValue();
                String str4 = gVar2.f35954a;
                String str5 = scVar2 != null ? scVar2.f4845a : null;
                Map map2 = scVar2 != null ? scVar2.f4846b : null;
                if (map2 == null) {
                    map2 = wf.u.f35061a;
                }
                Map mapU0 = wf.z.u0(map, new vf.g(str4, new uc(str4, tcVar2, j11, j12, str2, str5, map2)));
                h1Var.getClass();
                h1Var.k(null, mapU0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vf.r.f34459a;
    }

    public static /* synthetic */ Object k(kotlin.jvm.internal.c0 c0Var, h7 h7Var, xe.g gVar, tc tcVar, long j, long j10, String str, sc scVar, cg.i iVar, int i4) {
        if ((i4 & 16) != 0) {
            j = 0;
        }
        if ((i4 & 32) != 0) {
            j10 = 0;
        }
        if ((i4 & 64) != 0) {
            str = null;
        }
        if ((i4 & 128) != 0) {
            scVar = null;
        }
        return j(c0Var, h7Var, gVar, tcVar, j, j10, str, scVar, iVar);
    }

    public static final void l(n6 n6Var, o6 o6Var, File file, c6 c6Var) throws sc {
        if (c6Var != null) {
            n6Var = n6.a(n6Var, null, null, null, 134217728L, 8191);
        }
        z0 z0VarO = d.o(n6Var, o6.a(o6Var, file.getUsableSpace()), c6Var);
        if (z0VarO.f5399a == a1.f3183d) {
            ArrayList arrayList = z0VarO.f5400b;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (((u0) obj).f4959c) {
                    arrayList2.add(obj);
                }
            }
            throw new sc("UNSUPPORTED", wf.m.s0(arrayList2, "\n", null, null, new c5(17), 30), wf.u.f35061a);
        }
    }

    public static /* synthetic */ void m(n6 n6Var, o6 o6Var, File file) throws sc {
        l(n6Var, o6Var, file, null);
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        e7 e7Var = new e7(this.f3585b0, this.f3587c0, this.f3589d0, this.f3591e0, this.f3593f0, this.g0, cVar);
        e7Var.f3583a0 = obj;
        return e7Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e7) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0316: MOVE (r4 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:791), block:B:62:0x0311 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x030c: MOVE (r4 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]) (LINE:781), block:B:60:0x0308 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x031d: MOVE (r9 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]) (LINE:798), block:B:62:0x0311 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 59701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r108) {
        /*
            Method dump skipped, instruction units count: 5970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.e7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
