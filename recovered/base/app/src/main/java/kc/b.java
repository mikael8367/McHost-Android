package kc;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.ConcurrentHashMap;
import ra.e;
import ra.h;
import uc.f;
import vc.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oc.a f25902d = oc.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f25903a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mc.a f25904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f25905c;

    public b(e eVar, bc.b bVar, cc.d dVar, bc.b bVar2, RemoteConfigManager remoteConfigManager, mc.a aVar, SessionManager sessionManager) {
        Bundle bundle = null;
        this.f25905c = null;
        if (eVar == null) {
            this.f25905c = Boolean.FALSE;
            this.f25904b = aVar;
            new vc.c(new Bundle());
            return;
        }
        h hVar = eVar.f31528c;
        f fVar = f.O;
        fVar.f33415d = eVar;
        eVar.a();
        fVar.L = hVar.f31547h;
        fVar.f33417f = dVar;
        fVar.C = bVar2;
        fVar.E.execute(new uc.e(fVar, 1));
        eVar.a();
        Context context = eVar.f31526a;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            Log.d("isEnabled", "No perf enable meta data found " + e10.getMessage());
        }
        vc.c cVar = bundle != null ? new vc.c(bundle) : new vc.c();
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar);
        this.f25904b = aVar;
        aVar.f28142b = cVar;
        mc.a.f28139d.f28601b = i.a(context);
        aVar.f28143c.c(context);
        sessionManager.setApplicationContext(context);
        Boolean boolG = aVar.g();
        this.f25905c = boolG;
        oc.a aVar2 = f25902d;
        if (aVar2.f28601b) {
            if (boolG != null ? boolG.booleanValue() : e.d().j()) {
                eVar.a();
                String strConcat = "Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: ".concat(d9.a.i(hVar.f31547h, context.getPackageName()).concat("/trends?utm_source=perf-android-sdk&utm_medium=android-ide"));
                if (aVar2.f28601b) {
                    aVar2.f28600a.getClass();
                    Log.i("FirebasePerformance", strConcat);
                }
            }
        }
    }
}
