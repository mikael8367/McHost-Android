package com.unity3d.services.core.properties;

import android.content.Intent;
import android.content.IntentSender;
import com.unity3d.ads.InitializationListener;
import d.m;
import d0.g1;
import g.b;
import g.e;
import java.io.Serializable;
import xc.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f18899d;

    public /* synthetic */ a(Object obj, int i4, int i10, Object obj2) {
        this.f18896a = i10;
        this.f18898c = obj;
        this.f18897b = i4;
        this.f18899d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18896a) {
            case 0:
                SdkProperties.lambda$notifyInitializationFailed$3((InitializationListener) this.f18898c, this.f18897b, (String) this.f18899d);
                break;
            case 1:
                m mVar = (m) this.f18898c;
                Serializable serializable = (Serializable) ((c) this.f18899d).f35910b;
                String str = (String) mVar.f21803a.get(Integer.valueOf(this.f18897b));
                if (str != null) {
                    e eVar = (e) mVar.f21807e.get(str);
                    if ((eVar != null ? eVar.f21794a : null) != null) {
                        b bVar = eVar.f21794a;
                        if (mVar.f21806d.remove(str)) {
                            bVar.onActivityResult(serializable);
                        }
                    } else {
                        mVar.f21809g.remove(str);
                        mVar.f21808f.put(str, serializable);
                    }
                    break;
                }
                break;
            case 2:
                m this$0 = (m) this.f18898c;
                IntentSender.SendIntentException e10 = (IntentSender.SendIntentException) this.f18899d;
                kotlin.jvm.internal.m.f(this$0, "this$0");
                kotlin.jvm.internal.m.f(e10, "$e");
                this$0.a(this.f18897b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e10));
                break;
            default:
                ((z4.b) ((g1) this.f18898c).f19066c).c(this.f18897b, this.f18899d);
                break;
        }
    }
}
