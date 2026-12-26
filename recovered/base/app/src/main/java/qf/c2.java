package qf;

import android.app.Activity;
import android.util.Log;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.InAppMessageParams;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2 f30562c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(p2 p2Var, ag.c cVar) {
        super(2, cVar);
        this.f30562c = p2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        c2 c2Var = new c2(this.f30562c, cVar);
        c2Var.f30561b = obj;
        return c2Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Activity activity;
        Object objI2;
        vf.r rVar = vf.r.f34459a;
        ug.c0 c0Var = (ug.c0) this.f30561b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f30560a;
        try {
            if (i4 == 0) {
                cf.n5.y(obj);
                p2 p2Var = this.f30562c;
                this.f30561b = c0Var;
                this.f30560a = 1;
                List list = p2.A;
                obj = p2Var.f(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
            }
            objI = (BillingResult) obj;
        } catch (Throwable th2) {
            objI = cf.n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        BillingResult billingResult = (BillingResult) objI;
        WeakReference weakReference = this.f30562c.f30920t;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            activity = null;
        }
        if (billingResult == null || billingResult.getResponseCode() != 0 || activity == null) {
            this.f30562c.f30921u = 0L;
            return rVar;
        }
        InAppMessageParams inAppMessageParamsBuild = InAppMessageParams.newBuilder().addInAppMessageCategoryToShow(2).build();
        kotlin.jvm.internal.m.e(inAppMessageParamsBuild, "build(...)");
        p2 p2Var2 = this.f30562c;
        try {
            objI2 = p2Var2.f30925y.showInAppMessages(activity, inAppMessageParamsBuild, new b7.b(p2Var2, 28));
        } catch (Throwable th3) {
            objI2 = cf.n5.i(th3);
        }
        if (objI2 instanceof vf.h) {
            objI2 = null;
        }
        BillingResult billingResult2 = (BillingResult) objI2;
        StringBuilder sb2 = new StringBuilder("In-app payment messages status=");
        sb2.append(billingResult2 != null ? new Integer(billingResult2.getResponseCode()) : null);
        Log.i("McHostBilling", sb2.toString());
        return rVar;
    }
}
