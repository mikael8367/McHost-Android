package com.unity3d.ads.core.data.manager;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.l1;
import com.google.android.gms.internal.ads.mv0;
import com.google.android.gms.internal.measurement.hc;
import com.google.android.gms.internal.measurement.xd;
import f9.f;
import je.c;
import je.h;
import je.i;
import je.j;
import kotlin.jvm.internal.m;
import le.e;
import le.g;
import oc.b;
import zb.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidOmidManager implements OmidManager {
    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public void activate(Context context) {
        m.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        l1.a(applicationContext, "Application Context cannot be null");
        hc hcVar = ie.a.f23875a;
        if (hcVar.f17281a) {
            return;
        }
        hcVar.f17281a = true;
        g gVarB = g.b();
        d dVar = gVarB.f26644b;
        gVarB.f26645c = new ke.a(new Handler(), applicationContext, new b(26), gVarB);
        boolean z2 = applicationContext instanceof Application;
        if (z2) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(le.b.f26635e);
        }
        f.D = (UiModeManager) applicationContext.getSystemService("uimode");
        WindowManager windowManager = oe.b.f28635a;
        oe.b.f28637c = applicationContext.getResources().getDisplayMetrics().density;
        oe.b.f28635a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new xd(2), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        e.f26639b.f26640a = applicationContext.getApplicationContext();
        le.a aVar = le.a.f26629f;
        mv0 mv0Var = aVar.f26633d;
        if (aVar.f26632c) {
            return;
        }
        mv0Var.getClass();
        if (z2) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(mv0Var);
        }
        mv0Var.f10696d = aVar;
        mv0Var.f10694b = true;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        mv0Var.f10695c = runningAppProcessInfo.importance == 100;
        aVar.f26634e = mv0Var.f10695c;
        aVar.f26632c = true;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public je.a createAdEvents(je.b adSession) {
        m.f(adSession, "adSession");
        j jVar = (j) adSession;
        ne.a aVar = jVar.f25007e;
        if (aVar.f28455c != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        if (jVar.f25009g) {
            throw new IllegalStateException("AdSession is finished");
        }
        je.a aVar2 = new je.a(jVar);
        aVar.f28455c = aVar2;
        return aVar2;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public je.b createAdSession(c adSessionConfiguration, je.d context) {
        m.f(adSessionConfiguration, "adSessionConfiguration");
        m.f(context, "context");
        if (ie.a.f23875a.f17281a) {
            return new j(adSessionConfiguration, context);
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public c createAdSessionConfiguration(je.f creativeType, je.g impressionType, h owner, h mediaEventsOwner, boolean z2) {
        m.f(creativeType, "creativeType");
        m.f(impressionType, "impressionType");
        m.f(owner, "owner");
        m.f(mediaEventsOwner, "mediaEventsOwner");
        if (owner == h.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        je.f fVar = je.f.DEFINED_BY_JAVASCRIPT;
        h hVar = h.NATIVE;
        if (creativeType == fVar && owner == hVar) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (impressionType == je.g.DEFINED_BY_JAVASCRIPT && owner == hVar) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new c(creativeType, impressionType, owner, mediaEventsOwner, z2);
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public je.d createHtmlAdSessionContext(i iVar, WebView webView, String str, String str2) {
        l1.a(iVar, "Partner is null");
        l1.a(webView, "WebView is null");
        if (str2 == null || str2.length() <= 256) {
            return new je.d(iVar, webView, str, str2, je.e.HTML);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public je.d createJavaScriptAdSessionContext(i iVar, WebView webView, String str, String str2) {
        l1.a(iVar, "Partner is null");
        l1.a(webView, "WebView is null");
        if (str2 == null || str2.length() <= 256) {
            return new je.d(iVar, webView, str, str2, je.e.JAVASCRIPT);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public String getVersion() {
        return "1.4.9-Unity3d";
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public boolean isActive() {
        return ie.a.f23875a.f17281a;
    }
}
