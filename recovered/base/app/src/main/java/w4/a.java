package w4;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import i3.i;
import kotlin.jvm.internal.m;
import qf.q0;
import s4.n;
import s5.r;
import t4.b;
import ug.e0;
import ug.p0;
import y4.e;
import y4.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f34718a;

    public a(g gVar) {
        this.f34718a = gVar;
    }

    public static final a a(Context context) {
        g eVar;
        Object objInvoke;
        Object objInvoke2;
        int i4 = Build.VERSION.SDK_INT;
        b bVar = b.f32817a;
        if ((i4 >= 33 ? bVar.a() : 0) >= 11) {
            Object systemService = context.getSystemService((Class<Object>) i.C());
            m.e(systemService, "context.getSystemService…opicsManager::class.java)");
            eVar = new e(i.l(systemService), 2);
        } else {
            if ((i4 >= 33 ? bVar.a() : 0) >= 5) {
                Object systemService2 = context.getSystemService((Class<Object>) i.C());
                m.e(systemService2, "context.getSystemService…opicsManager::class.java)");
                eVar = new e(i.l(systemService2), 4);
            } else {
                if ((i4 >= 33 ? bVar.a() : 0) == 4) {
                    Object systemService3 = context.getSystemService((Class<Object>) i.C());
                    m.e(systemService3, "context.getSystemService…opicsManager::class.java)");
                    eVar = new e(i.l(systemService3), 3);
                } else {
                    t4.a aVar = t4.a.f32816a;
                    if (((i4 == 31 || i4 == 32) ? aVar.a() : 0) >= 11) {
                        try {
                            objInvoke2 = new n(context, 2).invoke(context);
                        } catch (NoClassDefFoundError unused) {
                            StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                            int i10 = Build.VERSION.SDK_INT;
                            sb2.append((i10 == 31 || i10 == 32) ? aVar.a() : 0);
                            Log.d("TopicsManager", sb2.toString());
                            objInvoke2 = null;
                        }
                        eVar = (g) objInvoke2;
                    } else {
                        if (((i4 == 31 || i4 == 32) ? aVar.a() : 0) >= 9) {
                            try {
                                objInvoke = new n(context, 3).invoke(context);
                            } catch (NoClassDefFoundError unused2) {
                                StringBuilder sb3 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                                int i11 = Build.VERSION.SDK_INT;
                                sb3.append((i11 == 31 || i11 == 32) ? aVar.a() : 0);
                                Log.d("TopicsManager", sb3.toString());
                                objInvoke = null;
                            }
                            eVar = (g) objInvoke;
                        } else {
                            eVar = null;
                        }
                    }
                }
            }
        }
        if (eVar != null) {
            return new a(eVar);
        }
        return null;
    }

    public ListenableFuture b(y4.b request) {
        m.f(request, "request");
        bh.e eVar = p0.f33590a;
        return r.c(e0.g(e0.b(zg.n.f37547a), null, new q0(this, request, null, 19), 3));
    }
}
