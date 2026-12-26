package rb;

import a4.f;
import af.w;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import cf.th;
import ea.z;
import gf.m1;
import java.util.LinkedHashSet;
import kg.c;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import qg.p;
import ug.e0;
import w3.g;
import z3.i;
import z3.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f31550d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f31552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f31553c;

    static {
        v vVar = new v(d.NO_RECEIVER, b.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        d0.f26127a.getClass();
        f31550d = new p[]{vVar};
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [rb.a] */
    public b(Context context, String name) {
        m.f(context, "context");
        m.f(name, "name");
        this.f31551a = name;
        this.f31552b = new ThreadLocal();
        final int i4 = 0;
        n6.d dVar = new n6.d(new c(this) { // from class: rb.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f31549b;

            {
                this.f31549b = this;
            }

            @Override // kg.c
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        w3.b ex = (w3.b) obj;
                        m.f(ex, "ex");
                        Log.w(d0.a(b.class).c(), "CorruptionException in " + this.f31549b.f31551a + " DataStore running in process " + Process.myPid(), ex);
                        return new a4.c(true);
                    default:
                        Context it = (Context) obj;
                        m.f(it, "it");
                        String sharedPreferencesName = this.f31549b.f31551a;
                        LinkedHashSet keysToMigrate = j.f36896a;
                        m.f(sharedPreferencesName, "sharedPreferencesName");
                        m.f(keysToMigrate, "keysToMigrate");
                        return th.E(new y3.c(it, sharedPreferencesName, y3.d.f36480a, new w(keysToMigrate, null, 26), new i(3, null)));
                }
            }
        });
        final int i10 = 1;
        this.f31553c = z.n(name, dVar, new c(this) { // from class: rb.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f31549b;

            {
                this.f31549b = this;
            }

            @Override // kg.c
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        w3.b ex = (w3.b) obj;
                        m.f(ex, "ex");
                        Log.w(d0.a(b.class).c(), "CorruptionException in " + this.f31549b.f31551a + " DataStore running in process " + Process.myPid(), ex);
                        return new a4.c(true);
                    default:
                        Context it = (Context) obj;
                        m.f(it, "it");
                        String sharedPreferencesName = this.f31549b.f31551a;
                        LinkedHashSet keysToMigrate = j.f36896a;
                        m.f(sharedPreferencesName, "sharedPreferencesName");
                        m.f(keysToMigrate, "keysToMigrate");
                        return th.E(new y3.c(it, sharedPreferencesName, y3.d.f36480a, new w(keysToMigrate, null, 26), new i(3, null)));
                }
            }
        }, 8).a(context, f31550d[0]);
    }

    public final void a(c cVar) {
    }

    public final Object b(f key, Long l10) {
        m.f(key, "key");
        return e0.I(ag.i.f965a, new m1(this, key, l10, null, 24));
    }
}
