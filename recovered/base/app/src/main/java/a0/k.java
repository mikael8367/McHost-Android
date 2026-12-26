package a0;

import af.c3;
import af.n2;
import af.p3;
import af.x;
import androidx.lifecycle.p;
import androidx.room.m1;
import b5.d0;
import bf.g3;
import bf.l0;
import cf.h9;
import cf.n5;
import cf.wa;
import com.google.android.gms.internal.ads.py0;
import com.mcdroid.service.ServerProcess;
import dd.f1;
import dd.i0;
import dd.y0;
import df.j0;
import df.l4;
import df.z0;
import f0.k1;
import kotlin.jvm.internal.c0;
import l0.t0;
import n1.a0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f27c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(l0 l0Var, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f25a = 11;
        this.f27c = l0Var;
        this.f28d = (cg.i) cVar;
    }

    private final Object j(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f26b;
        if (i4 == 0) {
            n5.y(obj);
            wg.h hVar = ((ServerProcess) this.f27c).f18739f0;
            j0 j0Var = new j0((String) this.f28d, null);
            this.f26b = 1;
            if (hVar.g(this, j0Var) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        if (r5 == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r5) {
        /*
            r4 = this;
            bg.a r0 = bg.a.f2840a
            int r1 = r4.f26b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            cf.n5.y(r5)
            goto L51
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            java.lang.Object r1 = r4.f27c
            df.z0 r1 = (df.z0) r1
            cf.n5.y(r5)
            goto L3b
        L20:
            cf.n5.y(r5)
            df.z0 r1 = new df.z0
            java.lang.Object r5 = r4.f28d
            df.l4 r5 = (df.l4) r5
            okhttp3.OkHttpClient r5 = r5.f20003a
            r1.<init>(r5)
            r4.f27c = r1
            r4.f26b = r3
            java.lang.String r5 = "geyser"
            java.lang.Object r5 = r1.b(r5, r4)
            if (r5 != r0) goto L3b
            goto L50
        L3b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L5a
            r5 = 0
            r4.f27c = r5
            r4.f26b = r2
            java.lang.String r5 = "geyser-webrtc"
            java.lang.Object r5 = r1.b(r5, r4)
            if (r5 != r0) goto L51
        L50:
            return r0
        L51:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            r3 = 0
        L5b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.k.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v23, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r1v33, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f25a) {
            case 0:
                return new k((n) this.f27c, (m) this.f28d, cVar, 0);
            case 1:
                return new k((xe.g) this.f27c, (x) this.f28d, cVar, 1);
            case 2:
                k kVar = new k((n2) this.f28d, cVar, 2);
                kVar.f27c = obj;
                return kVar;
            case 3:
                return new k((t0) this.f27c, (t0) this.f28d, cVar, 3);
            case 4:
                return new k((n2) this.f27c, (xe.g) this.f28d, cVar, 4);
            case 5:
                return new k((n2) this.f27c, (p3) this.f28d, cVar, 5);
            case 6:
                k kVar2 = new k((kg.e) this.f28d, cVar, 6);
                kVar2.f27c = obj;
                return kVar2;
            case 7:
                return new k((m1) this.f27c, (kg.a) this.f28d, cVar, 7);
            case 8:
                return new k((kg.e) this.f27c, (d0) this.f28d, cVar, 8);
            case 9:
                return new k((kg.e) this.f27c, (c0) this.f28d, cVar, 9);
            case 10:
                return new k((kg.e) this.f27c, (b5.r) this.f28d, cVar, 10);
            case 11:
                return new k((l0) this.f27c, (kg.c) this.f28d, cVar);
            case 12:
                return new k((l0) this.f27c, (vf.g) this.f28d, cVar, 12);
            case 13:
                k kVar3 = new k((bf.p3) this.f28d, cVar, 13);
                kVar3.f27c = obj;
                return kVar3;
            case 14:
                return new k((p) this.f27c, (bf.p3) this.f28d, cVar, 14);
            case 15:
                return new k((bf.p3) this.f27c, (g3) this.f28d, cVar, 15);
            case 16:
                return new k((bf.p3) this.f27c, (kg.c) this.f28d, cVar);
            case 17:
                return new k((bf.p3) this.f27c, (String) this.f28d, cVar, 17);
            case 18:
                k kVar4 = new k((h9) this.f28d, cVar, 18);
                kVar4.f27c = obj;
                return kVar4;
            case 19:
                return new k((wa) this.f27c, (String) this.f28d, cVar, 19);
            case 20:
                return new k((py0) this.f27c, (String) this.f28d, cVar, 20);
            case 21:
                return new k((a0) this.f27c, (k1) this.f28d, cVar, 21);
            case 22:
                return new k((dd.o) this.f27c, (y0) this.f28d, cVar, 22);
            case 23:
                return new k((f1) this.f27c, (i0) this.f28d, cVar, 23);
            case 24:
                return new k((String) this.f27c, (z0) this.f28d, cVar, 24);
            case 25:
                return new k((ServerProcess) this.f28d, cVar, 25);
            case 26:
                return new k((ServerProcess) this.f27c, (bi.c) this.f28d, cVar, 26);
            case 27:
                return new k((ServerProcess) this.f27c, (String) this.f28d, cVar, 27);
            case 28:
                return new k((l4) this.f28d, cVar, 28);
            default:
                return new k((l4) this.f27c, (df.m) this.f28d, cVar, 29);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f25a) {
            case 0:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 1:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 2:
                return ((k) create((c3) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 3:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 4:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 5:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 6:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 7:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 8:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 9:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 10:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 11:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 12:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 13:
                ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
                return bg.a.f2840a;
            case 14:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 15:
                ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
                return bg.a.f2840a;
            case 16:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 17:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 18:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 19:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 20:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 21:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 22:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 23:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 24:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 25:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 26:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 27:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            case 28:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
            default:
                return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:328:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:331:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:332:0x05d3 A[Catch: all -> 0x05bf, TRY_LEAVE, TryCatch #17 {all -> 0x05bf, blocks: (B:323:0x05bb, B:332:0x05d3, B:329:0x05c8), top: B:579:0x05bb }] */
    /* JADX WARN: Code duplicated, block: B:337:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:339:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:340:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:348:0x0603  */
    /* JADX WARN: Code duplicated, block: B:351:0x0608  */
    /* JADX WARN: Code duplicated, block: B:569:0x05f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r12v1, types: [q1.r] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r1v86, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r3v28, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r3v5, types: [a0.d] */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:354:0x0616 -> B:328:0x05c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x011e -> B:49:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(bf.p3 p3Var, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f25a = 16;
        this.f27c = p3Var;
        this.f28d = (cg.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f25a = i4;
        this.f28d = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f25a = i4;
        this.f27c = obj;
        this.f28d = obj2;
    }
}
