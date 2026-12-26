package eb;

import android.util.Log;
import bb.s;
import java.util.concurrent.atomic.AtomicReference;
import kb.p1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f20840c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f20841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f20842b = new AtomicReference(null);

    public b(s sVar) {
        this.f20841a = sVar;
        sVar.a(new b7.b(this, 5));
    }

    public final d a(String str) {
        b bVar = (b) this.f20842b.get();
        return bVar == null ? f20840c : bVar.a(str);
    }

    public final boolean b() {
        b bVar = (b) this.f20842b.get();
        return bVar != null && bVar.b();
    }

    public final boolean c(String str) {
        b bVar = (b) this.f20842b.get();
        return bVar != null && bVar.c(str);
    }

    public final void d(String str, long j, p1 p1Var) {
        String strH = l.c.h("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strH, null);
        }
        this.f20841a.a(new a(str, j, p1Var));
    }
}
