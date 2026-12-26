package u5;

import a6.j;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.HashMap;
import r5.v;
import r5.w;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements s5.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f33232f = v.g("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f33234b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f33235c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r5.a f33236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j7 f33237e;

    public b(Context context, w wVar, j7 j7Var) {
        this.f33233a = context;
        this.f33236d = wVar;
        this.f33237e = j7Var;
    }

    public static j b(Intent intent) {
        return new j(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(Intent intent, j jVar) {
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f195a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", jVar.f196b);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0392 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.content.Intent r13, int r14, u5.h r15) {
        /*
            Method dump skipped, instruction units count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.b.a(android.content.Intent, int, u5.h):void");
    }

    @Override // s5.a
    public final void d(j jVar, boolean z2) {
        synchronized (this.f33235c) {
            try {
                f fVar = (f) this.f33234b.remove(jVar);
                this.f33237e.K(jVar);
                if (fVar != null) {
                    fVar.f(z2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
