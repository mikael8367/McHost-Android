package b5;

import android.app.Activity;
import androidx.room.b1;
import bf.g3;
import bf.l0;
import bf.p3;
import cf.li;
import cf.od;
import cf.r8;
import cf.v2;
import cf.w1;
import cf.w2;
import cf.wa;
import cf.xc;
import com.google.android.gms.internal.ads.b70;
import java.io.File;
import java.util.Map;
import qf.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q(r rVar, b1 b1Var, kg.e eVar, ag.c cVar) {
        super(1, cVar);
        this.f2093a = 0;
        this.f2095c = rVar;
        this.f2096d = b1Var;
        this.f2097e = (cg.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f2093a) {
            case 0:
                return new q((r) this.f2095c, (b1) this.f2096d, (kg.e) this.f2097e, cVar);
            case 1:
                return new q((xf.g) this.f2095c, (l0) this.f2096d, (xe.g) this.f2097e, cVar, 1);
            case 2:
                return new q((bf.e) this.f2095c, (l0) this.f2096d, (Activity) this.f2097e, cVar, 2);
            case 3:
                return new q((String) this.f2096d, (l0) this.f2097e, cVar, 3);
            case 4:
                return new q((p3) this.f2096d, (g3) this.f2097e, cVar, 4);
            case 5:
                return new q((w1) this.f2095c, (String) this.f2096d, (Map) this.f2097e, cVar, 5);
            case 6:
                return new q((v2) this.f2095c, (w2) this.f2096d, (File) this.f2097e, cVar, 6);
            case 7:
                return new q((r8) this.f2095c, (File) this.f2096d, (String) this.f2097e, cVar, 7);
            case 8:
                return new q((wa) this.f2096d, (String) this.f2097e, cVar, 8);
            case 9:
                return new q((wa) this.f2096d, (String) this.f2097e, cVar, 9);
            case 10:
                return new q((wa) this.f2095c, (li) this.f2096d, (xe.g) this.f2097e, cVar, 10);
            case 11:
                return new q((od) this.f2095c, (xc) this.f2096d, (File) this.f2097e, cVar, 11);
            case 12:
                return new q((gf.z) this.f2095c, (File) this.f2096d, (xe.g) this.f2097e, cVar, 12);
            case 13:
                return new q((b70) this.f2095c, this.f2096d, (kg.g) this.f2097e, cVar, 13);
            case 14:
                return new q((gf.z) this.f2095c, (String) this.f2096d, (File) this.f2097e, cVar, 14);
            default:
                return new q((r0) this.f2096d, (String) this.f2097e, cVar, 15);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f2093a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
        }
        return ((q) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:131:0x03af  */
    /* JADX WARN: Code duplicated, block: B:157:0x041c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0427  */
    /* JADX WARN: Code duplicated, block: B:162:0x043c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0453  */
    /* JADX WARN: Code duplicated, block: B:167:0x0469  */
    /* JADX WARN: Code duplicated, block: B:173:0x0481  */
    /* JADX WARN: Code duplicated, block: B:176:0x048c  */
    /* JADX WARN: Code duplicated, block: B:181:0x049f  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:191:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:199:0x0511  */
    /* JADX WARN: Code duplicated, block: B:201:0x0515  */
    /* JADX WARN: Code duplicated, block: B:216:0x055c A[LOOP:4: B:214:0x0556->B:216:0x055c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:222:0x059e  */
    /* JADX WARN: Code duplicated, block: B:225:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:226:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:379:0x0956  */
    /* JADX WARN: Code duplicated, block: B:382:0x0962 A[PHI: r4
      0x0962: PHI (r4v15 java.lang.Object) = (r4v14 java.lang.Object), (r4v25 java.lang.Object) binds: [B:380:0x095f, B:357:0x0906] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:384:0x0966  */
    /* JADX WARN: Code duplicated, block: B:413:0x0503 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0346, code lost:
    
        if (cf.th.J(r1, (com.mcdroid.data.db.AppDatabase_Impl) r0.f34990b, new lf.k6(7, r0, r3), false, true) == r2) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06ee, code lost:
    
        if (r0 == r2) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x09bc, code lost:
    
        if (r0 == r14) goto L392;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [cg.i, kg.e] */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b5.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, Object obj2, ag.c cVar, int i4) {
        super(1, cVar);
        this.f2093a = i4;
        this.f2096d = obj;
        this.f2097e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(1, cVar);
        this.f2093a = i4;
        this.f2095c = obj;
        this.f2096d = obj2;
        this.f2097e = obj3;
    }
}
