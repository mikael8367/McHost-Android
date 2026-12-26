package df;

import android.content.SharedPreferences;
import cf.ke;
import cf.le;
import cf.xd;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.util.NativeProcess;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y1 extends kotlin.jvm.internal.k implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20292a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(int i4, Object obj, Class cls, String str, String str2, int i10, int i11) {
        super(i4, i10, cls, obj, str, str2);
        this.f20292a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // kg.c
    public final Object invoke(Object obj) throws NoSuchAlgorithmException {
        int i4;
        Object value;
        gf.m mVarB;
        wf.t tVar;
        String str;
        int i10 = this.f20292a;
        boolean z2 = true;
        qf.p3 p3Var = 0;
        p3Var = 0;
        int i11 = 0;
        vf.r rVar = vf.r.f34459a;
        switch (i10) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Integer.valueOf(NativeProcess.f18789a.nativeWaitpid(iIntValue));
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Boolean.valueOf(ServerProcess.n0(iIntValue2));
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Integer.valueOf(NativeProcess.f18789a.nativeWaitpid(iIntValue3));
            case 3:
                int iIntValue4 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Boolean.valueOf(ServerProcess.n0(iIntValue4));
            case 4:
                int iIntValue5 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Integer.valueOf(NativeProcess.f18789a.nativeWaitpid(iIntValue5));
            case 5:
                int iIntValue6 = ((Number) obj).intValue();
                ((ServerProcess) this.receiver).getClass();
                return Boolean.valueOf(ServerProcess.n0(iIntValue6));
            case 6:
                String p10 = (String) obj;
                kotlin.jvm.internal.m.f(p10, "p0");
                ((m4) this.receiver).getClass();
                return Boolean.valueOf(m4.a(p10));
            case 7:
                String p11 = (String) obj;
                kotlin.jvm.internal.m.f(p11, "p0");
                ((m4) this.receiver).getClass();
                return Boolean.valueOf(m4.a(p11));
            case 8:
                xe.l p12 = (xe.l) obj;
                kotlin.jvm.internal.m.f(p12, "p0");
                gf.l2 l2Var = (gf.l2) this.receiver;
                l2Var.getClass();
                if (!p12.equals(xe.l.f36003g)) {
                    ((SharedPreferences) l2Var.h0.f946d).edit().clear().apply();
                }
                l2Var.j(p12);
                return rVar;
            case 9:
                String p13 = (String) obj;
                kotlin.jvm.internal.m.f(p13, "p0");
                ((gf.i) this.receiver).e(p13);
                return rVar;
            case 10:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                gf.l lVar = (gf.l) this.receiver;
                xg.h1 h1Var = lVar.f22540g;
                if (zBooleanValue != ((gf.j) h1Var.getValue()).f22489a.f3344g) {
                    gf.l.i(lVar, cf.c0.a(((gf.j) h1Var.getValue()).f22489a, null, 0, null, null, null, zBooleanValue, 61), ((gf.j) h1Var.getValue()).f22490b);
                }
                return rVar;
            case 11:
                String p14 = (String) obj;
                kotlin.jvm.internal.m.f(p14, "p0");
                ((gf.u) this.receiver).h(p14);
                return rVar;
            case 12:
                int iIntValue7 = ((Number) obj).intValue();
                gf.u uVar = (gf.u) this.receiver;
                xg.h1 h1Var2 = uVar.f22773c;
                gf.m mVar = (gf.m) h1Var2.getValue();
                if (!mVar.f22636g && iIntValue7 >= 0 && (i4 = iIntValue7 * 20) < mVar.f22633d) {
                    ug.b2 b2Var = uVar.f22777g;
                    ag.c cVar = null;
                    if (b2Var != null) {
                        b2Var.cancel(null);
                    }
                    while (true) {
                        Object value2 = h1Var2.getValue();
                        int i12 = i4;
                        if (h1Var2.i(value2, gf.m.a((gf.m) value2, null, wf.t.f35060a, 0, 0, i12, true, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108635))) {
                            uVar.f22777g = ug.e0.D(androidx.lifecycle.t0.j(uVar), null, null, new cf.k1(uVar, mVar, iIntValue7, cVar, 1), 3);
                        } else {
                            i4 = i12;
                        }
                    }
                }
                return rVar;
            case 13:
                ke p15 = (ke) obj;
                kotlin.jvm.internal.m.f(p15, "p0");
                gf.u uVar2 = (gf.u) this.receiver;
                uVar2.getClass();
                uVar2.i(new af.i(p15, 24));
                return rVar;
            case 14:
                le p16 = (le) obj;
                kotlin.jvm.internal.m.f(p16, "p0");
                gf.u uVar3 = (gf.u) this.receiver;
                uVar3.getClass();
                int iOrdinal = p16.ordinal();
                if (iOrdinal == 0) {
                    uVar3.j(true);
                } else if (iOrdinal == 1) {
                    uVar3.j(false);
                } else {
                    if (iOrdinal != 2) {
                        throw new bb.m(false);
                    }
                    xg.h1 h1Var3 = uVar3.f22773c;
                    if (!((gf.m) h1Var3.getValue()).f22648t) {
                        ug.b2 b2Var2 = uVar3.f22777g;
                        if (b2Var2 != null) {
                            b2Var2.cancel(null);
                        }
                        do {
                            value = h1Var3.getValue();
                            mVarB = ((gf.m) value).b(le.f4260c);
                            tVar = wf.t.f35060a;
                        } while (!h1Var3.i(value, gf.m.a(mVarB, null, tVar, 0, 0, 0, true, null, null, false, false, null, null, 0L, null, null, false, false, true, tVar, null, null, null, null, null, 65273603)));
                        uVar3.f22777g = ug.e0.D(androidx.lifecycle.t0.j(uVar3), null, null, new gf.p(uVar3, (gf.m) h1Var3.getValue(), p3Var, i11), 3);
                    }
                }
                return rVar;
            case 15:
                xd p17 = (xd) obj;
                kotlin.jvm.internal.m.f(p17, "p0");
                gf.u uVar4 = (gf.u) this.receiver;
                uVar4.getClass();
                uVar4.i(new af.i(p17, 25));
                return rVar;
            case 16:
                String p18 = (String) obj;
                kotlin.jvm.internal.m.f(p18, "p0");
                qf.p2 p2Var = (qf.p2) this.receiver;
                p2Var.getClass();
                String strH = qf.q2.h(p18);
                qf.p3 p3VarA = p2Var.A();
                if (p3VarA != null && kotlin.jvm.internal.m.a(p3VarA.f30927a, strH)) {
                    p3Var = p3VarA;
                }
                return (p3Var == 0 || (str = p3Var.f30930d) == null) ? p2Var.D(strH) : str;
            case 17:
                String p19 = (String) obj;
                kotlin.jvm.internal.m.f(p19, "p0");
                qf.p2 p2Var2 = (qf.p2) this.receiver;
                p2Var2.getClass();
                sg.i iVar = qf.q2.f30958a;
                String string = p2Var2.f30911k.getString("server_ack_hashes", null);
                String hash = qf.q2.h(p19);
                kotlin.jvm.internal.m.f(hash, "hash");
                if (sg.k.s0(hash)) {
                    z2 = false;
                } else {
                    if (string == null) {
                        string = "";
                    }
                    List listH0 = sg.k.H0(string, new String[]{","});
                    if (listH0.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it = listH0.iterator();
                        while (it.hasNext()) {
                            if (kotlin.jvm.internal.m.a(sg.k.V0((String) it.next()).toString(), hash)) {
                            }
                        }
                        z2 = false;
                    }
                }
                return Boolean.valueOf(z2);
            default:
                ((ug.l1) this.receiver).k((Throwable) obj);
                return rVar;
        }
    }
}
