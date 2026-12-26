package bf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.kj;
import cf.n5;
import cf.sj;
import com.google.firebase.auth.FirebaseAuth;
import com.mcdroid.data.db.AppDatabase;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.WebSocket;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f2367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kj f2368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s3 f2369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f2370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f2371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zg.d f2372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dh.b f2373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ug.b2 f2374i;
    public WebSocket j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ServerService f2375k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f2378n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2379o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap f2380p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ConcurrentHashMap f2381q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final xg.h1 f2382r;

    public c2(Context context, q0 api, AppDatabase db2, kj servers, s3 guard) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(api, "api");
        kotlin.jvm.internal.m.f(db2, "db");
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(guard, "guard");
        this.f2366a = context;
        this.f2367b = api;
        this.f2368c = servers;
        this.f2369d = guard;
        this.f2370e = db2.e();
        this.f2371f = context.getSharedPreferences("remote_device", 0);
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        this.f2372g = ug.e0.b(sj.q(c2VarE, bh.d.f2868b));
        this.f2373h = new dh.b();
        this.f2380p = new ConcurrentHashMap();
        this.f2381q = new ConcurrentHashMap();
        this.f2382r = xg.k.c("");
        FirebaseAuth.getInstance().a(new f1(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(c2 c2Var, cg.c cVar) {
        i1 i1Var;
        if (cVar instanceof i1) {
            i1Var = (i1) cVar;
            int i4 = i1Var.f2488d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i1Var.f2488d = i4 - Integer.MIN_VALUE;
            } else {
                i1Var = new i1(c2Var, cVar);
            }
        } else {
            i1Var = new i1(c2Var, cVar);
        }
        Object objC = i1Var.f2486b;
        bg.a aVar = bg.a.f2840a;
        int i10 = i1Var.f2488d;
        if (i10 == 0) {
            n5.y(objC);
            q0 q0Var = c2Var.f2367b;
            String strConcat = "host/".concat(c2Var.f());
            k1 k1Var = new k1(c2Var);
            i1Var.f2485a = c2Var;
            i1Var.f2488d = 1;
            objC = q0Var.c(strConcat, k1Var, i1Var);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2Var = i1Var.f2485a;
            n5.y(objC);
        }
        c2Var.j = (WebSocket) objC;
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045 A[PHI: r2 r4 r11
      0x0045: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:14:0x0035, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r4v3 long) = (r4v2 long), (r4v4 long) binds: [B:14:0x0035, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r11v2 long) = (r11v1 long), (r11v3 long) binds: [B:14:0x0035, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005b -> B:20:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(bf.c2 r10, long r11, cg.c r13) {
        /*
            boolean r0 = r13 instanceof bf.b2
            if (r0 == 0) goto L13
            r0 = r13
            bf.b2 r0 = (bf.b2) r0
            int r1 = r0.f2353f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2353f = r1
            goto L18
        L13:
            bf.b2 r0 = new bf.b2
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f2351d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f2353f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r11 = r0.f2349b
            long r4 = r0.f2348a
            java.lang.String r2 = r0.f2350c
            cf.n5.y(r13)
            goto L5e
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            cf.n5.y(r13)
            java.lang.String r13 = r10.r()
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 + r11
            r8 = r4
            r4 = r11
            r11 = r8
            r2 = r13
        L45:
            long r6 = java.lang.System.currentTimeMillis()
            int r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r13 >= 0) goto L68
            r0.f2350c = r2
            r0.f2348a = r4
            r0.f2349b = r11
            r0.f2353f = r3
            r6 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r13 = ug.e0.n(r6, r0)
            if (r13 != r1) goto L5e
            return r1
        L5e:
            java.lang.String r13 = r10.r()
            boolean r13 = kotlin.jvm.internal.m.a(r13, r2)
            if (r13 != 0) goto L45
        L68:
            vf.r r10 = vf.r.f34459a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.b(bf.c2, long, cg.c):java.lang.Object");
    }

    public static final void h(c2 c2Var, String str, r0 r0Var, long j) throws b1 {
        c2Var.f2367b.getClass();
        if (kotlin.jvm.internal.m.a(q0.d(), str)) {
            Long l10 = (Long) c2Var.f2380p.get(r0Var.f2687a);
            if ((l10 != null ? l10.longValue() : 0L) == j) {
                return;
            }
        }
        throw new b1("OWNER_OVERRIDE");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
    
        if (r7.c(r8, r9, r11, r13) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(bf.c2 r7, java.lang.String r8, bf.r0 r9, long r10, java.lang.String r12, cg.c r13) throws org.json.JSONException, bf.b1 {
        /*
            boolean r0 = r13 instanceof bf.o1
            if (r0 == 0) goto L14
            r0 = r13
            bf.o1 r0 = (bf.o1) r0
            int r1 = r0.f2619f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f2619f = r1
        L12:
            r13 = r0
            goto L1a
        L14:
            bf.o1 r0 = new bf.o1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r0 = r13.f2618e
            bg.a r1 = bg.a.f2840a
            int r2 = r13.f2619f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            cf.n5.y(r0)
            goto L8d
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            long r10 = r13.f2617d
            java.lang.String r12 = r13.f2616c
            bf.r0 r9 = r13.f2615b
            bf.c2 r7 = r13.f2614a
            cf.n5.y(r0)
        L3f:
            r8 = r12
            r11 = r10
            goto L74
        L42:
            cf.n5.y(r0)
            bf.q0 r0 = r7.f2367b
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r5 = "deviceId"
            java.lang.String r6 = r7.f()
            org.json.JSONObject r2 = r2.put(r5, r6)
            java.lang.String r5 = "commandId"
            org.json.JSONObject r8 = r2.put(r5, r8)
            java.lang.String r2 = "put(...)"
            kotlin.jvm.internal.m.e(r8, r2)
            r13.f2614a = r7
            r13.f2615b = r9
            r13.f2616c = r12
            r13.f2617d = r10
            r13.f2619f = r4
            java.lang.String r2 = "validate"
            java.lang.Object r8 = r0.a(r2, r8, r13)
            if (r8 != r1) goto L3f
            goto L8c
        L74:
            h(r7, r8, r9, r11)
            java.lang.String r8 = r9.f2687a
            long r9 = r9.f2691e
            r0 = 0
            r13.f2614a = r0
            r13.f2615b = r0
            r13.f2616c = r0
            r13.f2617d = r11
            r13.f2619f = r3
            java.lang.Object r7 = r7.c(r8, r9, r11, r13)
            if (r7 != r1) goto L8d
        L8c:
            return r1
        L8d:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.i(bf.c2, java.lang.String, bf.r0, long, java.lang.String, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(c2 c2Var, xe.g gVar, cg.c cVar) throws JSONException {
        r1 r1Var;
        if (cVar instanceof r1) {
            r1Var = (r1) cVar;
            int i4 = r1Var.f2694b;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r1Var.f2694b = i4 - Integer.MIN_VALUE;
            } else {
                r1Var = new r1(cVar);
            }
        } else {
            r1Var = new r1(cVar);
        }
        Object objA = r1Var.f2693a;
        bg.a aVar = bg.a.f2840a;
        int i10 = r1Var.f2694b;
        if (i10 == 0) {
            n5.y(objA);
            q0 q0Var = c2Var.f2367b;
            JSONObject jSONObjectPut = new JSONObject().put("deviceId", c2Var.f()).put("localId", gVar.f35954a).put(MediationMetaData.KEY_NAME, gVar.f35955b);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(gVar.f35958e);
            sb2.append(' ');
            String str = gVar.f35973u;
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            JSONObject jSONObjectPut2 = jSONObjectPut.put("software", sb2.toString());
            kotlin.jvm.internal.m.e(jSONObjectPut2, "put(...)");
            r1Var.f2694b = 1;
            objA = q0Var.a("register", jSONObjectPut2, r1Var);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objA);
        }
        kotlin.jvm.internal.m.d(objA, "null cannot be cast to non-null type org.json.JSONObject");
        return ((JSONObject) objA).getString("id");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, long j, long j10, cg.c cVar) throws b1 {
        h1 h1Var;
        if (cVar instanceof h1) {
            h1Var = (h1) cVar;
            int i4 = h1Var.f2472f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h1Var.f2472f = i4 - Integer.MIN_VALUE;
            } else {
                h1Var = new h1(this, cVar);
            }
        } else {
            h1Var = new h1(this, cVar);
        }
        Object objF = h1Var.f2470d;
        bg.a aVar = bg.a.f2840a;
        int i10 = h1Var.f2472f;
        if (i10 == 0) {
            n5.y(objF);
            h1Var.f2467a = str;
            h1Var.f2468b = j;
            h1Var.f2469c = j10;
            h1Var.f2472f = 1;
            objF = this.f2370e.f(str, h1Var);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = h1Var.f2469c;
            j = h1Var.f2468b;
            str = h1Var.f2467a;
            n5.y(objF);
        }
        r0 r0Var = (r0) objF;
        if (r0Var != null) {
            String str2 = r0Var.f2689c;
            this.f2367b.getClass();
            if (kotlin.jvm.internal.m.a(str2, q0.d()) && r0Var.f2690d && !r0Var.f2692f && r0Var.f2691e == j && d(str) == j10) {
                return vf.r.f34459a;
            }
        }
        throw new b1("OWNER_OVERRIDE");
    }

    public final long d(String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        Long l10 = (Long) this.f2380p.get(id2);
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (s(r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r7, cg.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof bf.l1
            if (r0 == 0) goto L13
            r0 = r8
            bf.l1 r0 = (bf.l1) r0
            int r1 = r0.f2547d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2547d = r1
            goto L18
        L13:
            bf.l1 r0 = new bf.l1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f2545b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f2547d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            cf.n5.y(r8)     // Catch: java.lang.Throwable -> L2a
            goto L67
        L2a:
            r7 = move-exception
            goto L64
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.String r7 = r0.f2544a
            cf.n5.y(r8)
            goto L55
        L3a:
            cf.n5.y(r8)
            r0.f2544a = r7
            r0.f2547d = r4
            bf.x0 r8 = r6.f2370e
            java.lang.Object r8 = r8.f2795b
            com.mcdroid.data.db.AppDatabase_Impl r8 = (com.mcdroid.data.db.AppDatabase_Impl) r8
            af.p2 r2 = new af.p2
            r5 = 4
            r2.<init>(r7, r5)
            r5 = 0
            java.lang.Object r8 = cf.th.J(r0, r8, r2, r5, r4)
            if (r8 != r1) goto L55
            goto L63
        L55:
            r6.n(r7)
            r7 = 0
            r0.f2544a = r7     // Catch: java.lang.Throwable -> L2a
            r0.f2547d = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r6.s(r0)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r1) goto L67
        L63:
            return r1
        L64:
            cf.n5.i(r7)
        L67:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.e(java.lang.String, cg.c):java.lang.Object");
    }

    public final synchronized String f() {
        String string;
        try {
            this.f2367b.getClass();
            String strD = q0.d();
            if (strD == null) {
                throw new b1("SIGN_IN_REQUIRED");
            }
            String strConcat = "device:".concat(strD);
            string = this.f2371f.getString(strConcat, null);
            if (string == null) {
                string = UUID.randomUUID().toString();
                if (!this.f2371f.edit().putString(strConcat, string).commit()) {
                    throw new IllegalStateException("Check failed.");
                }
                kotlin.jvm.internal.m.e(string, "also(...)");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return string;
    }

    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0220: MOVE (r48 I:??[long, double]) = (r18 I:??[long, double]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x024c: MOVE (r48 I:??[long, double]) = (r18 I:??[long, double]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x06e8: MOVE (r48 I:??[long, double]) = (r18 I:??[long, double]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0710: MOVE (r48 I:??[long, double]) = (r18 I:??[long, double]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x03b1: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x03dd: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0222: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x024e: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x03b3: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x03df: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x06f5: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x071d: MOVE (r28 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0950: MOVE (r3 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:116:0x094e */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x022f: MOVE (r4 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x025b: MOVE (r4 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x03b5: MOVE (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x03e1: MOVE (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x06ff: MOVE (r4 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0727: MOVE (r4 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0224: MOVE (r10 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x0250: MOVE (r10 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x00e8: MOVE (r3 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:21:0x00e6 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x023e: MOVE (r3 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x026a: MOVE (r3 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x03a5: MOVE (r4 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x03d1: MOVE (r4 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0235: MOVE (r11 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0261: MOVE (r11 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x03a7: MOVE (r10 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x03d3: MOVE (r10 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x06ea: MOVE (r10 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0712: MOVE (r10 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x0231: MOVE (r12 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x025d: MOVE (r12 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x03bc: MOVE (r3 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:56:0x03bc */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x03e8: MOVE (r3 I:??[OBJECT, ARRAY]) = (r25 I:??[OBJECT, ARRAY]), block:B:59:0x03e8 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x0226: MOVE (r6 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x0252: MOVE (r6 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x03be: MOVE (r11 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:56:0x03bc */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x03ea: MOVE (r11 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:59:0x03e8 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x0239: MOVE (r5 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x0265: MOVE (r5 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x03a9: MOVE (r12 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x03d5: MOVE (r12 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x06f7: MOVE (r12 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 27, insn: 0x071f: MOVE (r12 I:??[OBJECT, ARRAY]) = (r27 I:??[OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x03ab: MOVE (r6 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x03d7: MOVE (r6 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x06ec: MOVE (r6 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 28, insn: 0x0714: MOVE (r6 I:??[OBJECT, ARRAY]) = (r28 I:??[OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0393: MOVE (r3 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:54:0x0391 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x03ad: MOVE (r5 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x03d9: MOVE (r5 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x03f0: MOVE (r5 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:61:0x03ef */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x06f9: MOVE (r5 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0721: MOVE (r5 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Not initialized variable reg: 30, insn: 0x0549: MOVE (r3 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY]), block:B:72:0x0547 */
    /* JADX WARN: Not initialized variable reg: 30, insn: 0x05a6: MOVE (r5 I:??[OBJECT, ARRAY]) = (r30 I:??[OBJECT, ARRAY]), block:B:77:0x05a5 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x023b: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:38:0x0217 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0267: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:40:0x0243 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x03af: MOVE (r24 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:55:0x0397 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x03db: MOVE (r24 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:58:0x03c3 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x06fd: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:87:0x06df */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0725: MOVE (r27 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:89:0x0707 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 11 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 12 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:1228:0x257a -> B:1208:0x253a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 98421. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object g(cg.c r74) {
        /*
            Method dump skipped, instruction units count: 9842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.g(cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x030b  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:64:0x020a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0249  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x026b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d9  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0309, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0347, code lost:
    
        if (cf.th.J(r3, (com.mcdroid.data.db.AppDatabase_Impl) r15.f2795b, new af.t2(4, r15, r19), false, true) == r4) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0306, code lost:
    
        if (cf.th.J(r3, (com.mcdroid.data.db.AppDatabase_Impl) r15.f2795b, new bf.v0(r1, r0, r7), false, true) == r4) goto L104;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(xe.g r29, boolean r30, cg.c r31) throws org.json.JSONException, bf.b1 {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.j(xe.g, boolean, cg.c):java.lang.Object");
    }

    public final void l() {
        ug.b2 b2Var = this.f2374i;
        if (b2Var == null || !b2Var.isActive()) {
            this.f2367b.getClass();
            if (q0.d() == null) {
                return;
            }
            this.f2374i = ug.e0.D(this.f2372g, null, null, new s1(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:121:0x020c  */
    /* JADX WARN: Code duplicated, block: B:127:0x023f  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:90:0x0193  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9  */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0280, code lost:
    
        if (r4.a("heartbeat", r2, r5) == r6) goto L139;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0171, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(cg.c r21) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.m(cg.c):java.lang.Object");
    }

    public final void n(String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        u1 u1Var = u1.f2753a;
        this.f2380p.merge(id2, 1L, new e1(1));
        ug.e0.D(this.f2372g, null, null, new v1(this, id2, (ag.c) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, cg.c cVar) {
        w1 w1Var;
        Object next;
        ServerService serverService;
        xe.g gVar;
        if (cVar instanceof w1) {
            w1Var = (w1) cVar;
            int i4 = w1Var.f2781d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w1Var.f2781d = i4 - Integer.MIN_VALUE;
            } else {
                w1Var = new w1(this, cVar);
            }
        } else {
            w1Var = new w1(this, cVar);
        }
        Object objE = w1Var.f2779b;
        bg.a aVar = bg.a.f2840a;
        int i10 = w1Var.f2781d;
        if (i10 == 0) {
            n5.y(objE);
            w1Var.f2778a = str;
            w1Var.f2781d = 1;
            objE = this.f2370e.e(w1Var);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = w1Var.f2778a;
            n5.y(objE);
        }
        String str2 = str;
        Iterator it = ((Iterable) objE).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            r0 r0Var = (r0) next;
            if (kotlin.jvm.internal.m.a(r0Var.f2688b, str2)) {
                String str3 = r0Var.f2689c;
                this.f2367b.getClass();
                if (kotlin.jvm.internal.m.a(str3, q0.d()) && r0Var.f2690d && !r0Var.f2692f) {
                    break;
                }
            }
        }
        r0 r0Var2 = (r0) next;
        vf.r rVar = vf.r.f34459a;
        if (r0Var2 != null && (serverService = this.f2375k) != null) {
            ServerProcess serverProcess = serverService.f18785f;
            if (kotlin.jvm.internal.m.a((serverProcess == null || (gVar = serverProcess.f18728a) == null) ? null : gVar.f35954a, r0Var2.f2687a)) {
                ConcurrentHashMap concurrentHashMap = this.f2381q;
                ug.i1 i1Var = (ug.i1) concurrentHashMap.remove(str2);
                if (i1Var != null) {
                    i1Var.cancel(null);
                }
                concurrentHashMap.put(str2, ug.e0.D(this.f2372g, null, null, new af.k2(serverService, this, r0Var2, str2, null, 9), 3));
                return rVar;
            }
        }
        return rVar;
    }

    public final void p(boolean z2) {
        this.f2367b.getClass();
        String strD = q0.d();
        if (strD == null) {
            return;
        }
        String strConcat = "member:".concat(strD);
        SharedPreferences sharedPreferences = this.f2371f;
        if (sharedPreferences.getBoolean(strConcat, false)) {
            if (z2 || System.currentTimeMillis() - sharedPreferences.getLong("memberSync:".concat(strD), 0L) >= 21600000) {
                ug.e0.D(this.f2372g, null, null, new af.n(1, null, this, strD), 3);
            }
        }
    }

    public final void q(String uid, boolean z2) {
        kotlin.jvm.internal.m.f(uid, "uid");
        this.f2371f.edit().putBoolean("member:".concat(uid), z2).putBoolean("memberChecked:".concat(uid), true).apply();
    }

    public final String r() {
        List listN0;
        xg.s0 s0Var;
        xg.s0 s0Var2;
        xe.g gVar;
        ServerService serverService = this.f2375k;
        String str = null;
        ServerProcess serverProcess = serverService != null ? serverService.f18785f : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((serverProcess == null || (gVar = serverProcess.f18728a) == null) ? null : gVar.f35954a);
        sb2.append('|');
        sb2.append((serverProcess == null || (s0Var2 = serverProcess.W) == null) ? null : (xe.i) s0Var2.f36175a.getValue());
        sb2.append('|');
        if (serverProcess != null) {
            synchronized (serverProcess.f18746k0) {
                listN0 = wf.m.N0(serverProcess.f18746k0);
            }
        } else {
            listN0 = null;
        }
        sb2.append(listN0);
        sb2.append('|');
        ServerService serverService2 = this.f2375k;
        if (serverService2 != null && (s0Var = serverService2.w().f20013l) != null) {
            str = (String) s0Var.f36175a.getValue();
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0217  */
    /* JADX WARN: Code duplicated, block: B:80:0x023b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00e5: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:230), block:B:25:0x00e2 */
    /* JADX WARN: Type inference failed for: r13v1, types: [bf.r0] */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v80 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:126:0x0368 -> B:127:0x036b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x04bb -> B:167:0x04bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:175:0x04dd -> B:173:0x04d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x028c -> B:19:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object s(cg.c r24) {
        /*
            Method dump skipped, instruction units count: 1310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bf.c2.s(cg.c):java.lang.Object");
    }
}
