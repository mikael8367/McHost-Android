package androidx.room;

import cf.h7;
import cf.v8;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import df.l4;
import df.u3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1668f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ag.c cVar, ServerProcess serverProcess, ServerService serverService, boolean z2) {
        super(2, cVar);
        this.f1663a = 3;
        this.f1667e = serverProcess;
        this.f1668f = serverService;
        this.f1665c = z2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00de A[PHI: r0
      0x00de: PHI (r0v59 java.lang.String) = (r0v55 java.lang.String), (r0v65 java.lang.String) binds: [B:64:0x00fc, B:49:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009b, code lost:
    
        if (gf.u.b(r0, r1, r39) == r9) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.k0.j(java.lang.Object):java.lang.Object");
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f1663a) {
            case 0:
                k0 k0Var = new k0((m0) this.f1667e, this.f1665c, (String[]) this.f1668f, cVar, 0);
                k0Var.f1666d = obj;
                return k0Var;
            case 1:
                return new k0((h7) this.f1666d, (xe.g) this.f1667e, (v8) this.f1668f, this.f1665c, cVar);
            case 2:
                return new k0((l0.t0) this.f1667e, this.f1665c, (w.k) this.f1668f, cVar, 2);
            case 3:
                k0 k0Var2 = new k0(cVar, (ServerProcess) this.f1667e, (ServerService) this.f1668f, this.f1665c);
                k0Var2.f1666d = obj;
                return k0Var2;
            case 4:
                k0 k0Var3 = new k0((l4) this.f1667e, (u3) this.f1668f, cVar);
                k0Var3.f1666d = obj;
                return k0Var3;
            case 5:
                return new k0(this.f1665c, (gf.u) this.f1666d, (String) this.f1667e, (String) this.f1668f, cVar);
            case 6:
                k0 k0Var4 = new k0(this.f1665c, (gf.z) this.f1667e, (xe.g) this.f1668f, cVar);
                k0Var4.f1666d = obj;
                return k0Var4;
            case 7:
                return new k0((t.b) this.f1666d, this.f1665c, (t.b1) this.f1667e, (kg.a) this.f1668f, cVar, 7);
            default:
                return new k0((androidx.lifecycle.p) this.f1666d, this.f1665c, (l0.t0) this.f1667e, (l0.y0) this.f1668f, cVar, 8);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1663a) {
            case 0:
                return ((k0) create((c1) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((k0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0236  */
    /* JADX WARN: Code duplicated, block: B:105:0x023f A[Catch: all -> 0x0233, TryCatch #1 {all -> 0x0233, blocks: (B:95:0x0228, B:97:0x022c, B:99:0x0230, B:103:0x0237, B:105:0x023f, B:107:0x0277, B:108:0x029b), top: B:263:0x0228, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:146:0x0327  */
    /* JADX WARN: Code duplicated, block: B:238:0x0516  */
    /* JADX WARN: Code duplicated, block: B:245:0x053e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0553  */
    /* JADX WARN: Code duplicated, block: B:254:0x0560  */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01be  */
    /* JADX WARN: Code duplicated, block: B:97:0x022c A[Catch: all -> 0x0233, TryCatch #1 {all -> 0x0233, blocks: (B:95:0x0228, B:97:0x022c, B:99:0x0230, B:103:0x0237, B:105:0x023f, B:107:0x0277, B:108:0x029b), top: B:263:0x0228, outer: #5 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x02f9 -> B:91:0x01b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x0350 -> B:144:0x0321). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r45) {
        /*
            Method dump skipped, instruction units count: 1446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(h7 h7Var, xe.g gVar, v8 v8Var, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f1663a = 1;
        this.f1666d = h7Var;
        this.f1667e = gVar;
        this.f1668f = v8Var;
        this.f1665c = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l4 l4Var, u3 u3Var, ag.c cVar) {
        super(2, cVar);
        this.f1663a = 4;
        this.f1667e = l4Var;
        this.f1668f = u3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(Object obj, boolean z2, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f1663a = i4;
        this.f1667e = obj;
        this.f1665c = z2;
        this.f1668f = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(Object obj, boolean z2, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f1663a = i4;
        this.f1666d = obj;
        this.f1665c = z2;
        this.f1667e = obj2;
        this.f1668f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(boolean z2, gf.u uVar, String str, String str2, ag.c cVar) {
        super(2, cVar);
        this.f1663a = 5;
        this.f1665c = z2;
        this.f1666d = uVar;
        this.f1667e = str;
        this.f1668f = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(boolean z2, gf.z zVar, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.f1663a = 6;
        this.f1665c = z2;
        this.f1667e = zVar;
        this.f1668f = gVar;
    }
}
