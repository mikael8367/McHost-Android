package d7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import androidx.room.p0;
import cf.hj;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import f2.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements s9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f19458a;

    public j(Context context, int i4) {
        switch (i4) {
            case 2:
                this.f19458a = context.getApplicationContext();
                break;
            case 3:
                kotlin.jvm.internal.m.f(context, "context");
                this.f19458a = context;
                break;
            case 4:
                z.h(context);
                Context applicationContext = context.getApplicationContext();
                z.h(applicationContext);
                this.f19458a = applicationContext;
                break;
            default:
                this.f19458a = context;
                break;
        }
    }

    public static i3.h b(j jVar, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return jVar.d();
        }
        if (obj instanceof i3.n) {
            for (ca.a aVar : ((i3.n) obj).f23627a) {
            }
        }
        Context ctx = jVar.f19458a;
        kotlin.jvm.internal.m.f(ctx, "ctx");
        if (ctx.getPackageManager().hasSystemFeature("android.software.leanback") || ctx.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return jVar.d();
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            i3.k kVar = new i3.k(ctx);
            i3.k kVar2 = kVar.isAvailableOnDevice() ? kVar : null;
            return kVar2 == null ? jVar.d() : kVar2;
        }
        if (i4 <= 33) {
            return jVar.d();
        }
        return null;
    }

    public k a() {
        Context context = this.f19458a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        k kVar = new k();
        kVar.f19459a = f7.a.a(n.f19467a);
        e7.d dVar = new e7.d(context, 1);
        kVar.f19460b = dVar;
        kVar.f19461c = f7.a.a(new e7.f(dVar, new e7.d(dVar, 0), 0));
        e7.d dVar2 = kVar.f19460b;
        kVar.f19462d = new k7.e(dVar2, 1);
        uf.a aVarA = f7.a.a(new e7.f(kVar.f19462d, f7.a.a(new k7.e(dVar2, 0)), 1));
        kVar.f19463e = aVarA;
        o oVar = new o(1);
        e7.d dVar3 = kVar.f19460b;
        s sVar = new s(dVar3, aVarA, oVar, 1);
        uf.a aVar = kVar.f19459a;
        uf.a aVar2 = kVar.f19461c;
        kVar.f19464f = f7.a.a(new s(new i7.c(aVar, aVar2, sVar, aVarA, aVarA), new j7.g(dVar3, aVar2, aVarA, sVar, aVar, aVarA, aVarA), new j7.h(aVar, aVarA, sVar, aVarA), 0));
        return kVar;
    }

    public Typeface c(x xVar) {
        Context context = this.f19458a;
        if (!(xVar instanceof x)) {
            return null;
        }
        int i4 = xVar.f21570a;
        ThreadLocal threadLocal = w2.k.f34519a;
        Typeface typefaceA = context.isRestricted() ? null : w2.k.a(context, i4, new TypedValue(), 0, null, false);
        kotlin.jvm.internal.m.c(typefaceA);
        ArrayList arrayList = xVar.f21572c.f21560a;
        ThreadLocal threadLocal2 = f2.z.f21573a;
        if (typefaceA == null) {
            return null;
        }
        if (arrayList.isEmpty()) {
            return typefaceA;
        }
        ThreadLocal threadLocal3 = f2.z.f21573a;
        Paint paint = (Paint) threadLocal3.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal3.set(paint);
        }
        paint.setTypeface(typefaceA);
        paint.setFontVariationSettings(hj.g(arrayList, null, new b6.j(p0.a(context), 1), 31));
        return paint.getTypeface();
    }

    public i3.h d() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.f19458a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List listN0 = wf.m.N0(arrayList);
        if (listN0.isEmpty()) {
            return null;
        }
        Iterator it = listN0.iterator();
        i3.h hVar = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                kotlin.jvm.internal.m.d(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                i3.h hVar2 = (i3.h) objNewInstance;
                if (!hVar2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (hVar != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    hVar = hVar2;
                }
            } catch (Throwable unused) {
            }
        }
        return hVar;
    }

    @Override // s9.c
    public Object zza() {
        return ea.z.r(this.f19458a, HsdpDeepLinkServiceFactory.createHsdpServiceIntent());
    }
}
