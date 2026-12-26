package u0;

import android.app.Service;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import cf.j3;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.jb;
import com.google.android.gms.internal.ads.kb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import dagger.hilt.android.components.ServiceComponent;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import java.util.HashSet;
import s.f0;
import x9.e0;
import x9.j1;
import x9.k2;
import x9.o3;
import x9.t0;
import x9.z1;
import z7.p;
import z7.r;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Continuation, ServiceComponentBuilder, jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33226b;

    public /* synthetic */ m(Object obj, Object obj2) {
        this.f33225a = obj;
        this.f33226b = obj2;
    }

    public String a(String str) {
        String str2 = (String) this.f33226b;
        Resources resources = (Resources) this.f33225a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // com.google.android.gms.internal.ads.jb
    public void b(kb kbVar) {
        String str = (String) this.f33225a;
        String string = kbVar.toString();
        String strQ = f0.q(new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length()), "Failed to load URL: ", str, "\n", string);
        int i4 = z.f37050b;
        a8.m.f(strQ);
        ((p) this.f33226b).b(null);
    }

    @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
    public ServiceComponent build() {
        j3.d((Service) this.f33226b, Service.class);
        return new ue.d((ue.f) this.f33225a);
    }

    public void c(Throwable th2) {
        k2 k2Var = (k2) this.f33226b;
        k2Var.x();
        j1 j1Var = (j1) k2Var.f20791a;
        k2Var.E = false;
        k2Var.X().add((o3) this.f33225a);
        if (k2Var.F > ((Integer) e0.f35499v0.a(null)).intValue()) {
            k2Var.F = 1;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.g("registerTriggerAsync failed. May try later. App ID, throwable", t0.G(j1Var.q().E()), t0.G(th2.toString()));
            return;
        }
        t0 t0Var2 = j1Var.f35599f;
        j1.l(t0Var2);
        t0Var2.E.h("registerTriggerAsync failed. App ID, delay in seconds, throwable", t0.G(j1Var.q().E()), t0.G(String.valueOf(k2Var.F)), t0.G(th2.toString()));
        int i4 = k2Var.F;
        if (k2Var.G == null) {
            k2Var.G = new z1(k2Var, j1Var, 1);
        }
        k2Var.G.b(((long) i4) * 1000);
        int i10 = k2Var.F;
        k2Var.F = i10 + i10;
    }

    public Object d(Object obj) {
        return ((kg.c) this.f33226b).invoke(obj);
    }

    public Object e(b bVar, Object obj) {
        return ((kg.e) this.f33225a).invoke(bVar, obj);
    }

    @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
    public ServiceComponentBuilder service(Service service) {
        service.getClass();
        this.f33226b = service;
        return this;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Bundle bundle;
        u8.c cVar = (u8.c) this.f33225a;
        Bundle bundle2 = (Bundle) this.f33226b;
        cVar.getClass();
        return (task.isSuccessful() && (bundle = (Bundle) task.getResult()) != null && bundle.containsKey("google.messenger")) ? cVar.b(bundle2).onSuccessTask(u8.d.f33348b, kj.d.f26108b) : task;
    }

    public /* synthetic */ m(Object obj, Object obj2, boolean z2) {
        this.f33226b = obj;
        this.f33225a = obj2;
    }

    public m(Context context) {
        w8.z.h(context);
        Resources resources = context.getResources();
        this.f33225a = resources;
        this.f33226b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public m(AppMeasurementSdk appMeasurementSdk, com.google.android.gms.internal.p000firebaseauthapi.f fVar) {
        this.f33226b = fVar;
        appMeasurementSdk.a(new wa.b(this, 0));
        this.f33225a = new HashSet();
    }

    public m(r rVar, String str, p pVar) {
        this.f33225a = str;
        this.f33226b = pVar;
    }

    public m(ue.f fVar) {
        this.f33225a = fVar;
    }
}
