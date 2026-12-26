package v4;

import af.t3;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.InputEvent;
import com.google.common.util.concurrent.ListenableFuture;
import i3.i;
import kotlin.jvm.internal.m;
import qf.q0;
import s4.n;
import s5.r;
import t4.b;
import ug.e0;
import ug.p0;
import x4.c;
import x4.d;
import x4.e;
import x4.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f34003a;

    public a(c cVar) {
        this.f34003a = cVar;
    }

    public static final a b(Context context) {
        c bVar;
        Object objInvoke;
        m.f(context, "context");
        StringBuilder sb2 = new StringBuilder("AdServicesInfo.version=");
        int i4 = Build.VERSION.SDK_INT;
        b bVar2 = b.f32817a;
        sb2.append(i4 >= 33 ? bVar2.a() : 0);
        Log.d("MeasurementManager", sb2.toString());
        if ((i4 >= 33 ? bVar2.a() : 0) >= 5) {
            Object systemService = context.getSystemService((Class<Object>) i.t());
            m.e(systemService, "context.getSystemService…ementManager::class.java)");
            bVar = new x4.b(i.d(systemService));
        } else {
            t4.a aVar = t4.a.f32816a;
            if (((i4 == 31 || i4 == 32) ? aVar.a() : 0) >= 9) {
                try {
                    objInvoke = new n(context, 1).invoke(context);
                } catch (NoClassDefFoundError unused) {
                    StringBuilder sb3 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                    int i10 = Build.VERSION.SDK_INT;
                    sb3.append((i10 == 31 || i10 == 32) ? aVar.a() : 0);
                    Log.d("MeasurementManager", sb3.toString());
                    objInvoke = null;
                }
                bVar = (c) objInvoke;
            } else {
                bVar = null;
            }
        }
        if (bVar != null) {
            return new a(bVar);
        }
        return null;
    }

    public ListenableFuture a(x4.a deletionRequest) {
        m.f(deletionRequest, "deletionRequest");
        throw null;
    }

    public ListenableFuture c() {
        return r.c(e0.g(e0.b(p0.f33590a), null, new t3(this, (ag.c) null, 23), 3));
    }

    public ListenableFuture d(Uri attributionSource, InputEvent inputEvent) {
        m.f(attributionSource, "attributionSource");
        return r.c(e0.g(e0.b(p0.f33590a), null, new v.c(this, attributionSource, inputEvent, null, 7), 3));
    }

    public ListenableFuture e(d request) {
        m.f(request, "request");
        throw null;
    }

    public ListenableFuture f(Uri trigger) {
        m.f(trigger, "trigger");
        return r.c(e0.g(e0.b(p0.f33590a), null, new q0(this, trigger, null, 14), 3));
    }

    public ListenableFuture g(e request) {
        m.f(request, "request");
        throw null;
    }

    public ListenableFuture h(f request) {
        m.f(request, "request");
        throw null;
    }
}
