package db;

import android.os.Bundle;
import android.util.Log;
import b4.f;
import bf.x0;
import eb.d;
import hb.r;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import q5.j;
import r8.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements gb.a, fb.a, bc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f19497a;

    public /* synthetic */ a(f fVar) {
        this.f19497a = fVar;
    }

    @Override // gb.a
    public void c(r rVar) {
        f fVar = this.f19497a;
        synchronized (fVar) {
            try {
                if (((gb.a) fVar.f1957b) instanceof gb.b) {
                    ((ArrayList) fVar.f1958c).add(rVar);
                }
                ((gb.a) fVar.f1957b).c(rVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // bc.a
    public void e(bc.b bVar) {
        f fVar = this.f19497a;
        d dVar = d.f20844a;
        dVar.b("AnalyticsConnector now available.");
        va.b bVar2 = (va.b) bVar.get();
        i iVar = new i(bVar2);
        com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = new com.google.android.gms.internal.p000firebaseauthapi.f(9, false);
        va.c cVar = (va.c) bVar2;
        kj.d dVarB = cVar.b("clx", fVar2);
        if (dVarB == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            dVarB = cVar.b("crash", fVar2);
            if (dVarB != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (dVarB == null) {
            dVar.f("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        dVar.b("Registered Firebase Analytics listener.");
        j jVar = new j(13, false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        x0 x0Var = new x0(iVar);
        synchronized (fVar) {
            try {
                ArrayList arrayList = (ArrayList) fVar.f1958c;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    jVar.c((r) obj);
                }
                fVar2.f16407c = jVar;
                fVar2.f16406b = x0Var;
                fVar.f1957b = jVar;
                fVar.f1956a = x0Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // fb.a
    public void h(Bundle bundle) {
        ((fb.a) this.f19497a.f1956a).h(bundle);
    }
}
