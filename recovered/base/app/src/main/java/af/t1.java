package af;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import cf.al;
import cf.bl;
import cf.n5;
import cf.nk;
import cf.od;
import cf.qk;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends cg.i implements kg.e {
    public Object C;
    public Object D;
    public Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f845f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(n2 n2Var, p3 p3Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar) {
        super(2, cVar);
        this.f840a = 0;
        this.f843d = n2Var;
        this.f842c = p3Var;
        this.f845f = t0Var;
        this.C = t0Var2;
        this.D = t0Var3;
        this.E = t0Var4;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0123 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:8:0x0029, B:33:0x00dc, B:36:0x00f2, B:38:0x00f7, B:41:0x0102, B:43:0x0115, B:45:0x0123, B:47:0x012d, B:60:0x0154, B:63:0x0163, B:67:0x017d, B:69:0x0186, B:80:0x01ae, B:81:0x01b1, B:51:0x013e, B:56:0x014b, B:15:0x0052, B:18:0x006f, B:25:0x00ab, B:29:0x00c2, B:88:0x01c1, B:89:0x01c4, B:64:0x0172, B:66:0x017a, B:78:0x01aa, B:79:0x01ad, B:26:0x00b7, B:28:0x00bf, B:86:0x01bd, B:87:0x01c0), top: B:95:0x000b, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x012d A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:8:0x0029, B:33:0x00dc, B:36:0x00f2, B:38:0x00f7, B:41:0x0102, B:43:0x0115, B:45:0x0123, B:47:0x012d, B:60:0x0154, B:63:0x0163, B:67:0x017d, B:69:0x0186, B:80:0x01ae, B:81:0x01b1, B:51:0x013e, B:56:0x014b, B:15:0x0052, B:18:0x006f, B:25:0x00ab, B:29:0x00c2, B:88:0x01c1, B:89:0x01c4, B:64:0x0172, B:66:0x017a, B:78:0x01aa, B:79:0x01ad, B:26:0x00b7, B:28:0x00bf, B:86:0x01bd, B:87:0x01c0), top: B:95:0x000b, inners: #1, #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[Catch: all -> 0x0031, LOOP:1: B:41:0x0102->B:56:0x014b, LOOP_END, TryCatch #0 {all -> 0x0031, blocks: (B:8:0x0029, B:33:0x00dc, B:36:0x00f2, B:38:0x00f7, B:41:0x0102, B:43:0x0115, B:45:0x0123, B:47:0x012d, B:60:0x0154, B:63:0x0163, B:67:0x017d, B:69:0x0186, B:80:0x01ae, B:81:0x01b1, B:51:0x013e, B:56:0x014b, B:15:0x0052, B:18:0x006f, B:25:0x00ab, B:29:0x00c2, B:88:0x01c1, B:89:0x01c4, B:64:0x0172, B:66:0x017a, B:78:0x01aa, B:79:0x01ad, B:26:0x00b7, B:28:0x00bf, B:86:0x01bd, B:87:0x01c0), top: B:95:0x000b, inners: #1, #4 }] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x019c -> B:73:0x019d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:54:0x0147
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object j(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.t1.j(java.lang.Object):java.lang.Object");
    }

    private final Object k(Object obj) {
        String message;
        Object objI;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f841b;
        try {
            if (i4 == 0) {
                n5.y(obj);
                gf.h3 h3Var = (gf.h3) this.E;
                String str = ((xe.g) this.f843d).f35954a;
                boolean zBooleanValue = ((Boolean) ((l0.t0) this.f844e).getValue()).booleanValue();
                List list = (List) ((l0.t0) this.f845f).getValue();
                this.f841b = 1;
                qk qkVar = h3Var.f22456a;
                qkVar.getClass();
                bh.e eVar = ug.p0.f33590a;
                if (ug.e0.P(bh.d.f2868b, new nk(qkVar, str, zBooleanValue, list, null), this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            ((kg.a) this.f842c).invoke();
        } catch (Exception e10) {
            l0.t0 t0Var = (l0.t0) this.C;
            message = e10.getMessage();
            if (message == null) {
                message = "Whitelist could not be saved.";
                Context context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.t_503e5a3689);
                }
            }
            t0Var.setValue(message);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        } finally {
            ((l0.t0) this.D).setValue(Boolean.FALSE);
        }
        return vf.r.f34459a;
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str2 = (String) objI;
        if (str2 != null) {
            message = str2;
        }
        t0Var.setValue(message);
        return vf.r.f34459a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (lf.x6.B(r8, r2, r4, r6, r7) == r1) goto L24;
     */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v7, types: [cg.i, kg.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.D
            l0.t0 r0 = (l0.t0) r0
            bg.a r1 = bg.a.f2840a
            int r2 = r7.f841b
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L27
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1b
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            goto L50
        L15:
            r8 = move-exception
            goto L6d
        L17:
            r8 = move-exception
            goto L54
        L19:
            r8 = move-exception
            goto L6c
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L23:
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            goto L37
        L27:
            cf.n5.y(r8)
            java.lang.Object r8 = r7.E     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            cg.i r8 = (cg.i) r8     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            r7.f841b = r4     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            if (r8 != r1) goto L37
            goto L4f
        L37:
            java.lang.Object r8 = r7.f843d     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            gf.z r8 = (gf.z) r8     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.Object r2 = r7.f842c     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.Object r4 = r7.f844e     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            l0.t0 r4 = (l0.t0) r4     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.Object r6 = r7.f845f     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            l0.t0 r6 = (l0.t0) r6     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            r7.f841b = r3     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            java.lang.Object r8 = lf.x6.B(r8, r2, r4, r6, r7)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17 java.util.concurrent.CancellationException -> L19
            if (r8 != r1) goto L50
        L4f:
            return r1
        L50:
            lf.x6.e(r0, r5)
            goto L69
        L54:
            java.lang.Object r1 = r7.C     // Catch: java.lang.Throwable -> L15
            l0.t0 r1 = (l0.t0) r1     // Catch: java.lang.Throwable -> L15
            java.util.LinkedHashMap r2 = cf.mf.f4339a     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = cf.mf.f4341c     // Catch: java.lang.Throwable -> L15
            java.lang.String r3 = "Checkpoint failed"
            r4 = 2131756243(0x7f1004d3, float:1.9143388E38)
            java.lang.String r8 = cf.mf.e(r8, r2, r4, r3)     // Catch: java.lang.Throwable -> L15
            r1.setValue(r8)     // Catch: java.lang.Throwable -> L15
            goto L50
        L69:
            vf.r r8 = vf.r.f34459a
            return r8
        L6c:
            throw r8     // Catch: java.lang.Throwable -> L15
        L6d:
            lf.x6.e(r0, r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: af.t1.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Path cross not found for [B:20:0x005c, B:13:0x0030], limit reached: 39 */
    /* JADX WARN: Path cross not found for [B:27:0x007c, B:13:0x0030], limit reached: 39 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:13:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0060 -> B:13:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0070 -> B:25:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object m(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.t1.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r3v15, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f840a) {
            case 0:
                return new t1((n2) this.f843d, (p3) this.f842c, (l0.t0) this.f845f, (l0.t0) this.C, (l0.t0) this.D, (l0.t0) this.E, cVar);
            case 1:
                return new t1((p3) this.f842c, (androidx.lifecycle.p) this.E, (n2) this.f843d, (l0.t0) this.f844e, (l0.t0) this.f845f, (l0.t0) this.C, (l0.t0) this.D, cVar);
            case 2:
                return new t1((String) this.f843d, (od) this.f842c, cVar);
            case 3:
                return new t1((al) this.C, (File) this.D, (gf.x) this.E, (bl) this.f843d, (String) this.f842c, cVar, 3);
            case 4:
                t1 t1Var = new t1((u.x0) this.E, (j0.q2) this.f843d, (cg.i) this.f842c, cVar);
                t1Var.D = obj;
                return t1Var;
            case 5:
                return new t1((k6.f) this.f844e, (kotlin.jvm.internal.c0) this.f845f, (kotlin.jvm.internal.c0) this.C, (p6.i) this.D, this.E, (kotlin.jvm.internal.c0) this.f843d, (e6.c) this.f842c, cVar, 5);
            case 6:
                return new t1((k6.f) this.f844e, (p6.i) this.f845f, this.C, (p6.m) this.D, (e6.c) this.E, (n6.b) this.f843d, (k6.h) this.f842c, cVar, 6);
            case 7:
                t1 t1Var2 = new t1((kg.a) this.f842c, cVar);
                t1Var2.f843d = obj;
                return t1Var2;
            case 8:
                return new t1((String) this.E, (String) this.f843d, (xe.g) this.f842c, (l0.t0) this.f844e, (l0.t0) this.f845f, (l0.t0) this.C, (l0.t0) this.D, cVar, 8);
            case 9:
                return new t1((gf.h3) this.E, (xe.g) this.f843d, (kg.a) this.f842c, (l0.t0) this.f844e, (l0.t0) this.f845f, (l0.t0) this.C, (l0.t0) this.D, cVar, 9);
            case 10:
                return new t1((kg.c) this.E, (gf.z) this.f843d, (String) this.f842c, (l0.t0) this.f844e, (l0.t0) this.f845f, (l0.t0) this.C, (l0.t0) this.D, cVar);
            case 11:
                t1 t1Var3 = new t1((Context) this.C, (String) this.D, (kg.c) this.E, (kg.c) this.f843d, (kg.c) this.f842c, cVar, 11);
                t1Var3.f845f = obj;
                return t1Var3;
            default:
                t1 t1Var4 = new t1((ContentResolver) this.C, (Uri) this.D, (t1.r2) this.E, (wg.h) this.f843d, (Context) this.f842c, cVar, 12);
                t1Var4.f845f = obj;
                return t1Var4;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Exception {
        switch (this.f840a) {
            case 0:
                ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 1:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                ((t1) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 8:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((t1) create((xg.h) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:248:0x053b A[Catch: all -> 0x0633, TryCatch #13 {all -> 0x0633, blocks: (B:246:0x0533, B:248:0x053b, B:252:0x054c, B:256:0x0569, B:285:0x0643, B:286:0x0646, B:287:0x0647, B:288:0x064e, B:289:0x064f, B:290:0x0657, B:283:0x0641, B:253:0x0550, B:255:0x055c, B:281:0x063b, B:282:0x0640), top: B:392:0x0533, outer: #9, inners: #2, #14 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #8 {all -> 0x002d, blocks: (B:9:0x0027, B:20:0x005e, B:24:0x0070, B:26:0x0078, B:16:0x0040, B:19:0x0055), top: B:386:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x064f A[Catch: all -> 0x0633, TryCatch #13 {all -> 0x0633, blocks: (B:246:0x0533, B:248:0x053b, B:252:0x054c, B:256:0x0569, B:285:0x0643, B:286:0x0646, B:287:0x0647, B:288:0x064e, B:289:0x064f, B:290:0x0657, B:283:0x0641, B:253:0x0550, B:255:0x055c, B:281:0x063b, B:282:0x0640), top: B:392:0x0533, outer: #9, inners: #2, #14 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:411:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27, types: [int, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v40, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009d -> B:20:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(p3 p3Var, androidx.lifecycle.p pVar, n2 n2Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar) {
        super(2, cVar);
        this.f840a = 1;
        this.f842c = p3Var;
        this.E = pVar;
        this.f843d = n2Var;
        this.f844e = t0Var;
        this.f845f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(Object obj, Comparable comparable, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f840a = i4;
        this.C = obj;
        this.D = comparable;
        this.E = obj2;
        this.f843d = obj3;
        this.f842c = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(Object obj, Object obj2, Object obj3, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f840a = i4;
        this.E = obj;
        this.f843d = obj2;
        this.f842c = obj3;
        this.f844e = t0Var;
        this.f845f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(String str, od odVar, ag.c cVar) {
        super(2, cVar);
        this.f840a = 2;
        this.f843d = str;
        this.f842c = odVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(k6.f fVar, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, ag.c cVar, int i4) {
        super(2, cVar);
        this.f840a = i4;
        this.f844e = fVar;
        this.f845f = obj;
        this.C = obj2;
        this.D = obj3;
        this.E = obj4;
        this.f843d = obj5;
        this.f842c = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(kg.a aVar, ag.c cVar) {
        super(2, cVar);
        this.f840a = 7;
        this.f842c = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t1(kg.c cVar, gf.z zVar, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar2) {
        super(2, cVar2);
        this.f840a = 10;
        this.E = (cg.i) cVar;
        this.f843d = zVar;
        this.f842c = str;
        this.f844e = t0Var;
        this.f845f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t1(u.x0 x0Var, j0.q2 q2Var, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f840a = 4;
        this.E = x0Var;
        this.f843d = q2Var;
        this.f842c = (cg.i) cVar;
    }
}
