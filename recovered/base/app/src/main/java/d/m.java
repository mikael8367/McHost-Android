package d;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends g.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f18933h;

    public m(o oVar) {
        this.f18933h = oVar;
    }

    @Override // g.i
    public final void b(int i4, h.a aVar, Object obj) {
        Bundle bundleExtra;
        int i10;
        o oVar = this.f18933h;
        xc.c cVarB = aVar.b(oVar, obj);
        if (cVarB != null) {
            new Handler(Looper.getMainLooper()).post(new com.unity3d.services.core.properties.a(this, i4, 1, cVarB));
            return;
        }
        Intent intentA = aVar.a(oVar, obj);
        if (intentA.getExtras() != null) {
            Bundle extras = intentA.getExtras();
            kotlin.jvm.internal.m.c(extras);
            if (extras.getClassLoader() == null) {
                intentA.setExtrasClassLoader(oVar.getClassLoader());
            }
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            t2.b.d(oVar, stringArrayExtra, i4);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            oVar.startActivityForResult(intentA, i4, bundle);
            return;
        }
        g.k kVar = (g.k) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            kotlin.jvm.internal.m.c(kVar);
            i10 = i4;
            try {
                oVar.startIntentSenderForResult(kVar.f21810a, i10, kVar.f21811b, kVar.f21812c, kVar.f21813d, 0, bundle);
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                new Handler(Looper.getMainLooper()).post(new com.unity3d.services.core.properties.a(this, i10, 2, e));
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
            i10 = i4;
        }
    }
}
