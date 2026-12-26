package ef;

import android.app.Activity;
import android.content.Context;
import cf.n5;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import qf.a6;
import qf.o4;
import qf.p2;
import ug.b2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Set f21220k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p2 f21221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6 f21222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ve.d0 f21223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qf.r1 f21224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f21225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.h1 f21226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dh.b f21227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final bf.f1 f21229i;
    public boolean j;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.m.e(setSynchronizedSet, "synchronizedSet(...)");
        f21220k = setSynchronizedSet;
    }

    public z1(p2 billing, a6 api, ve.d0 time, qf.r1 addresses, Context context) {
        kotlin.jvm.internal.m.f(billing, "billing");
        kotlin.jvm.internal.m.f(api, "api");
        kotlin.jvm.internal.m.f(time, "time");
        kotlin.jvm.internal.m.f(addresses, "addresses");
        kotlin.jvm.internal.m.f(context, "context");
        this.f21221a = billing;
        this.f21222b = api;
        this.f21223c = time;
        this.f21224d = addresses;
        this.f21225e = context;
        String strG = billing.g();
        boolean z2 = api.f30514b;
        Set set = api.f30515c;
        boolean z8 = qf.z.f31155a;
        this.f21226f = xg.k.c(new q1(false, false, strG, z2, set, qf.z.a(context, a6.b()), 32767));
        this.f21227g = o4.f30879i;
        this.f21228h = a6.b();
        bf.f1 f1Var = new bf.f1(this, 2);
        this.f21229i = f1Var;
        FirebaseAuth.getInstance().a(f1Var);
        ag.c cVar = null;
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new t1(this, cVar, 0), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new t1(this, cVar, 1), 3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0247  */
    /* JADX WARN: Code duplicated, block: B:105:0x024c  */
    /* JADX WARN: Code duplicated, block: B:106:0x024d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0250  */
    /* JADX WARN: Code duplicated, block: B:111:0x0281 A[Catch: all -> 0x0063, Exception -> 0x0066, TryCatch #10 {Exception -> 0x0066, all -> 0x0063, blocks: (B:24:0x005c, B:89:0x0215, B:92:0x0226, B:93:0x0228, B:100:0x0243, B:103:0x0248, B:108:0x0252, B:137:0x0340, B:99:0x023f, B:111:0x0281, B:113:0x0289, B:115:0x0298, B:116:0x029a, B:119:0x02e5, B:120:0x02e7, B:127:0x0302, B:130:0x0307, B:135:0x0311, B:126:0x02fe, B:123:0x02f8, B:96:0x0239), top: B:183:0x005c, inners: #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0289 A[Catch: all -> 0x0063, Exception -> 0x0066, TryCatch #10 {Exception -> 0x0066, all -> 0x0063, blocks: (B:24:0x005c, B:89:0x0215, B:92:0x0226, B:93:0x0228, B:100:0x0243, B:103:0x0248, B:108:0x0252, B:137:0x0340, B:99:0x023f, B:111:0x0281, B:113:0x0289, B:115:0x0298, B:116:0x029a, B:119:0x02e5, B:120:0x02e7, B:127:0x0302, B:130:0x0307, B:135:0x0311, B:126:0x02fe, B:123:0x02f8, B:96:0x0239), top: B:183:0x005c, inners: #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0298 A[Catch: all -> 0x0063, Exception -> 0x0066, TryCatch #10 {Exception -> 0x0066, all -> 0x0063, blocks: (B:24:0x005c, B:89:0x0215, B:92:0x0226, B:93:0x0228, B:100:0x0243, B:103:0x0248, B:108:0x0252, B:137:0x0340, B:99:0x023f, B:111:0x0281, B:113:0x0289, B:115:0x0298, B:116:0x029a, B:119:0x02e5, B:120:0x02e7, B:127:0x0302, B:130:0x0307, B:135:0x0311, B:126:0x02fe, B:123:0x02f8, B:96:0x0239), top: B:183:0x005c, inners: #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02e5 A[Catch: all -> 0x0063, Exception -> 0x0066, TryCatch #10 {Exception -> 0x0066, all -> 0x0063, blocks: (B:24:0x005c, B:89:0x0215, B:92:0x0226, B:93:0x0228, B:100:0x0243, B:103:0x0248, B:108:0x0252, B:137:0x0340, B:99:0x023f, B:111:0x0281, B:113:0x0289, B:115:0x0298, B:116:0x029a, B:119:0x02e5, B:120:0x02e7, B:127:0x0302, B:130:0x0307, B:135:0x0311, B:126:0x02fe, B:123:0x02f8, B:96:0x0239), top: B:183:0x005c, inners: #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0306  */
    /* JADX WARN: Code duplicated, block: B:132:0x030b  */
    /* JADX WARN: Code duplicated, block: B:133:0x030c  */
    /* JADX WARN: Code duplicated, block: B:134:0x030f  */
    /* JADX WARN: Code duplicated, block: B:144:0x036d A[Catch: all -> 0x003d, TryCatch #7 {all -> 0x003d, blocks: (B:15:0x0038, B:164:0x03cc, B:142:0x0369, B:144:0x036d, B:145:0x036f, B:152:0x038c, B:155:0x0391, B:160:0x039b, B:151:0x0387, B:163:0x03cb, B:148:0x0380), top: B:171:0x002c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x037d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0390  */
    /* JADX WARN: Code duplicated, block: B:157:0x0395  */
    /* JADX WARN: Code duplicated, block: B:158:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x0399  */
    /* JADX WARN: Code duplicated, block: B:163:0x03cb A[Catch: all -> 0x003d, TryCatch #7 {all -> 0x003d, blocks: (B:15:0x0038, B:164:0x03cc, B:142:0x0369, B:144:0x036d, B:145:0x036f, B:152:0x038c, B:155:0x0391, B:160:0x039b, B:151:0x0387, B:163:0x03cb, B:148:0x0380), top: B:171:0x002c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0140 A[Catch: all -> 0x0080, Exception -> 0x0083, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0076, B:66:0x012f, B:68:0x0140, B:78:0x018c, B:80:0x019e, B:81:0x01af, B:85:0x01f1, B:71:0x014c, B:77:0x0163, B:45:0x00b1, B:48:0x00be, B:50:0x00c6, B:52:0x00cc, B:54:0x00d8, B:56:0x00e9, B:62:0x00f7), top: B:171:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c A[Catch: all -> 0x0080, Exception -> 0x0083, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0076, B:66:0x012f, B:68:0x0140, B:78:0x018c, B:80:0x019e, B:81:0x01af, B:85:0x01f1, B:71:0x014c, B:77:0x0163, B:45:0x00b1, B:48:0x00be, B:50:0x00c6, B:52:0x00cc, B:54:0x00d8, B:56:0x00e9, B:62:0x00f7), top: B:171:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:77:0x0163 A[Catch: all -> 0x0080, Exception -> 0x0083, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0076, B:66:0x012f, B:68:0x0140, B:78:0x018c, B:80:0x019e, B:81:0x01af, B:85:0x01f1, B:71:0x014c, B:77:0x0163, B:45:0x00b1, B:48:0x00be, B:50:0x00c6, B:52:0x00cc, B:54:0x00d8, B:56:0x00e9, B:62:0x00f7), top: B:171:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e A[Catch: all -> 0x0080, Exception -> 0x0083, TryCatch #0 {all -> 0x0080, blocks: (B:31:0x0076, B:66:0x012f, B:68:0x0140, B:78:0x018c, B:80:0x019e, B:81:0x01af, B:85:0x01f1, B:71:0x014c, B:77:0x0163, B:45:0x00b1, B:48:0x00be, B:50:0x00c6, B:52:0x00cc, B:54:0x00d8, B:56:0x00e9, B:62:0x00f7), top: B:171:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x020e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0226 A[Catch: all -> 0x0063, Exception -> 0x0066, TryCatch #10 {Exception -> 0x0066, all -> 0x0063, blocks: (B:24:0x005c, B:89:0x0215, B:92:0x0226, B:93:0x0228, B:100:0x0243, B:103:0x0248, B:108:0x0252, B:137:0x0340, B:99:0x023f, B:111:0x0281, B:113:0x0289, B:115:0x0298, B:116:0x029a, B:119:0x02e5, B:120:0x02e7, B:127:0x0302, B:130:0x0307, B:135:0x0311, B:126:0x02fe, B:123:0x02f8, B:96:0x0239), top: B:183:0x005c, inners: #6, #8 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0236  */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0361, code lost:
    
        if (r38.d(r12, r0, r2) == r3) goto L166;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [dh.b, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r14v5, types: [qf.a6] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ag.c, cg.c, ef.v1] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r38v0, types: [ef.z1, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ef.z1 r38, com.android.billingclient.api.Purchase r39, ag.c r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ef.z1.a(ef.z1, com.android.billingclient.api.Purchase, ag.c):java.lang.Object");
    }

    public final void b(Activity activity, String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.u1(this, activity, id2, (ag.c) null, 10), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, cg.c cVar) {
        u1 u1Var;
        Iterator it;
        int i4;
        if (cVar instanceof u1) {
            u1Var = (u1) cVar;
            int i10 = u1Var.f21157e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u1Var.f21157e = i10 - Integer.MIN_VALUE;
            } else {
                u1Var = new u1(this, cVar);
            }
        } else {
            u1Var = new u1(this, cVar);
        }
        Object obj = u1Var.f21155c;
        bg.a aVar = bg.a.f2840a;
        int i11 = u1Var.f21157e;
        if (i11 == 0) {
            n5.y(obj);
            Set set = k.f21006a;
            m mVar = m.PASS;
            q1 q1Var = (q1) this.f21226f.getValue();
            q1Var.getClass();
            it = k.c(str, mVar, k.a(q1Var.f21102p)).iterator();
            i4 = 0;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = u1Var.f21154b;
            it = u1Var.f21153a;
            n5.y(obj);
        }
        while (it.hasNext()) {
            String str2 = (String) it.next();
            u1Var.f21153a = it;
            u1Var.f21154b = i4;
            u1Var.f21157e = 1;
            if (this.f21223c.p(str2, u1Var) == aVar) {
                return aVar;
            }
        }
        return vf.r.f34459a;
    }

    public final Object d(String str, String str2, v1 v1Var) {
        Object objC;
        return (p2.A.contains(str) && f21220k.add(str2) && (objC = c("purchase_ok", v1Var)) == bg.a.f2840a) ? objC : vf.r.f34459a;
    }

    public final xg.h1 e() {
        return this.f21226f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(String str, cg.c cVar) throws Exception {
        w1 w1Var;
        r1 r1Var;
        String str2;
        xg.h1 h1Var;
        Object value;
        if (cVar instanceof w1) {
            w1Var = (w1) cVar;
            int i4 = w1Var.f21181e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w1Var.f21181e = i4 - Integer.MIN_VALUE;
            } else {
                w1Var = new w1(this, cVar);
            }
        } else {
            w1Var = new w1(this, cVar);
        }
        Object obj = w1Var.f21179c;
        bg.a aVar = bg.a.f2840a;
        int i10 = w1Var.f21181e;
        a6 a6Var = this.f21222b;
        try {
            if (i10 == 0) {
                n5.y(obj);
                r1 r1Var2 = h.f20970f;
                w1Var.f21177a = str;
                w1Var.f21178b = r1Var2;
                w1Var.f21181e = 1;
                Object objA = a6Var.a("gifts", new JSONObject(), w1Var);
                if (objA == aVar) {
                    return aVar;
                }
                r1Var = r1Var2;
                obj = objA;
                str2 = str;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1Var = w1Var.f21178b;
                str2 = w1Var.f21177a;
                n5.y(obj);
            }
            r1Var.getClass();
            List listD = r1.d((JSONObject) obj);
            a6Var.getClass();
            if (kotlin.jvm.internal.m.a(a6.b(), str2)) {
                do {
                    h1Var = this.f21226f;
                    value = h1Var.getValue();
                } while (!h1Var.i(value, q1.a((q1) value, false, false, null, null, null, false, false, 0, null, null, null, 0, listD, null, null, false, null, 0L, 516095)));
            }
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
        }
        return vf.r.f34459a;
    }

    public final b2 g() {
        return ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new x1(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object h(cg.c cVar) throws Throwable {
        y1 y1Var;
        String str;
        Object value;
        vf.r rVar = vf.r.f34459a;
        if (cVar instanceof y1) {
            y1Var = (y1) cVar;
            int i4 = y1Var.f21211d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                y1Var.f21211d = i4 - Integer.MIN_VALUE;
            } else {
                y1Var = new y1(this, cVar);
            }
        } else {
            y1Var = new y1(this, cVar);
        }
        Object obj = y1Var.f21209b;
        Object obj2 = bg.a.f2840a;
        int i10 = y1Var.f21211d;
        if (i10 == 0) {
            n5.y(obj);
            this.f21222b.getClass();
            String strB = a6.b();
            if (strB != null) {
                a6 a6Var = this.f21222b;
                y1Var.f21208a = strB;
                y1Var.f21211d = 1;
                Object objA = a6Var.a("sync", new JSONObject(), y1Var);
                if (objA != obj2) {
                    str = strB;
                    obj = objA;
                }
            }
        }
        if (i10 == 1) {
            str = y1Var.f21208a;
            n5.y(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return rVar;
            }
            str = y1Var.f21208a;
            n5.y(obj);
        }
        y1Var.f21208a = null;
        y1Var.f21211d = 3;
        return f(str, y1Var) == obj2 ? obj2 : rVar;
        JSONObject jSONObject = (JSONObject) obj;
        this.f21222b.getClass();
        if (kotlin.jvm.internal.m.a(a6.b(), str)) {
            xg.h1 h1Var = this.f21226f;
            do {
                value = h1Var.getValue();
            } while (!h1Var.i(value, q1.a((q1) value, false, false, null, null, null, true, true, jSONObject.optInt("extraSlots"), null, null, null, 0, null, null, null, this.f21222b.f30514b, this.f21222b.f30515c, 0L, 327455)));
            ve.d0 d0Var = this.f21223c;
            y1Var.f21208a = str;
            y1Var.f21211d = 2;
            if (d0Var.r(y1Var) != obj2) {
                y1Var.f21208a = null;
                y1Var.f21211d = 3;
                if (f(str, y1Var) == obj2) {
                }
            }
        }
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f18326c.remove(this.f21229i);
    }
}
