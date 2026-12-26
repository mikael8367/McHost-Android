package rf;

import a4.e;
import a4.i;
import android.content.Context;
import cf.th;
import com.google.android.gms.internal.ads.sb;
import com.unity3d.ads.adplayer.g;
import com.unity3d.services.core.di.k;
import f9.f;
import gf.y0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import qf.q0;
import qg.p;
import ug.c0;
import w3.a0;
import w3.b0;
import w3.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf.a f31590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f31592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f31593f;

    public d(g gVar, k kVar, y0 y0Var) {
        this.f31588a = gVar;
        this.f31589b = kVar;
        this.f31590c = y0Var;
        this.f31591d = Executors.newFixedThreadPool(4, new c());
        this.f31592e = new sb();
    }

    public static final void b(OutputStream outputStream, int i4, JSONObject jSONObject) throws IOException {
        String string = jSONObject.toString();
        m.e(string, "toString(...)");
        byte[] bytes = string.getBytes(sg.a.f32172a);
        m.e(bytes, "getBytes(...)");
        outputStream.write(f.q(i4, "application/json; charset=utf-8", bytes));
    }

    public e a(Object obj, p property) {
        e eVar;
        Context thisRef = (Context) obj;
        m.f(thisRef, "thisRef");
        m.f(property, "property");
        e eVar2 = (e) this.f31593f;
        if (eVar2 != null) {
            return eVar2;
        }
        synchronized (this.f31592e) {
            try {
                if (((e) this.f31593f) == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    w3.c eVar3 = (n6.d) this.f31589b;
                    kg.c cVar = (kg.c) this.f31590c;
                    m.e(applicationContext, "applicationContext");
                    List migrations = (List) cVar.invoke(applicationContext);
                    c0 c0Var = (c0) this.f31591d;
                    a0.g gVar = new a0.g(26, applicationContext, this);
                    m.f(migrations, "migrations");
                    b0 b0Var = new b0(i.f178a, a0.f34532a, new a2.a(gVar, 1));
                    if (eVar3 == null) {
                        eVar3 = new kj.e(21);
                    }
                    this.f31593f = new e(new e(new x(b0Var, th.E(new q0(migrations, (ag.c) null, 15)), eVar3, c0Var)));
                }
                eVar = (e) this.f31593f;
                m.c(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public d(String name, n6.d dVar, kg.c cVar, c0 c0Var) {
        m.f(name, "name");
        this.f31588a = name;
        this.f31589b = dVar;
        this.f31590c = cVar;
        this.f31591d = c0Var;
        this.f31592e = new Object();
    }
}
