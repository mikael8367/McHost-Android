package qf;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f30852d = wf.l.W(new String[]{"PURCHASE_ACCOUNT_MISMATCH", "PURCHASE_CONFLICT", "PURCHASE_REFUNDED", "PURCHASE_ALREADY_CONSUMED", "INVALID_PRODUCT", "INVALID_QUANTITY"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3 f30853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6 f30854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p2 f30855c;

    public n5(v3 verification, a6 ledger, p2 billing) {
        kotlin.jvm.internal.m.f(verification, "verification");
        kotlin.jvm.internal.m.f(ledger, "ledger");
        kotlin.jvm.internal.m.f(billing, "billing");
        this.f30853a = verification;
        this.f30854b = ledger;
        this.f30855c = billing;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(String str, String str2, boolean z2, cg.c cVar) {
        l5 l5Var;
        if (cVar instanceof l5) {
            l5Var = (l5) cVar;
            int i4 = l5Var.f30811d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l5Var.f30811d = i4 - Integer.MIN_VALUE;
            } else {
                l5Var = new l5(this, cVar);
            }
        } else {
            l5Var = new l5(this, cVar);
        }
        Object obj = l5Var.f30809b;
        bg.a aVar = bg.a.f2840a;
        int i10 = l5Var.f30811d;
        try {
            if (i10 == 0) {
                cf.n5.y(obj);
                a6 a6Var = this.f30854b;
                JSONObject jSONObjectPut = new JSONObject().put(InAppPurchaseMetaData.KEY_PRODUCT_ID, str).put("purchaseToken", str2);
                kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                l5Var.f30808a = z2;
                l5Var.f30811d = 1;
                if (a6Var.a("purchase", jSONObjectPut, l5Var) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = l5Var.f30808a;
                cf.n5.y(obj);
            }
            return l0.f30791a;
        } catch (CancellationException e10) {
            throw e10;
        } catch (b6 e11) {
            String str3 = e11.f30550a;
            if (kotlin.jvm.internal.m.a(str3, "PURCHASE_ACCOUNT_MISMATCH") && z2) {
                return l0.f30793c;
            }
            return wf.m.e0(f30852d, str3) ? l0.f30792b : l0.f30793c;
        } catch (Exception unused) {
            return l0.f30793c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, cg.c cVar) throws Throwable {
        m5 m5Var;
        if (cVar instanceof m5) {
            m5Var = (m5) cVar;
            int i4 = m5Var.f30836d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m5Var.f30836d = i4 - Integer.MIN_VALUE;
            } else {
                m5Var = new m5(this, cVar);
            }
        } else {
            m5Var = new m5(this, cVar);
        }
        Object objP = m5Var.f30834b;
        bg.a aVar = bg.a.f2840a;
        int i10 = m5Var.f30836d;
        try {
            if (i10 == 0) {
                cf.n5.y(objP);
                v3 v3Var = this.f30853a;
                m5Var.f30833a = str;
                m5Var.f30836d = 1;
                v3Var.getClass();
                bh.e eVar = ug.p0.f33590a;
                objP = ug.e0.P(bh.d.f2868b, new u3(v3Var, str, str2, null), m5Var);
                if (objP == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = m5Var.f30833a;
                cf.n5.y(objP);
            }
            w3 w3Var = (w3) objP;
            this.f30855c.v(w3Var, str);
            return new x5(true, w3Var.f31089a, kotlin.jvm.internal.m.a(w3Var.f31096h, Boolean.TRUE));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return x5.f31128d;
        }
    }
}
