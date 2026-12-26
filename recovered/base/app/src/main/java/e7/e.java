package e7;

import android.content.Context;
import bf.x0;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j7 f20755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x0 f20756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f20757c;

    public e(Context context, x0 x0Var) {
        j7 j7Var = new j7(context, 3);
        this.f20757c = new HashMap();
        this.f20755a = j7Var;
        this.f20756b = x0Var;
    }

    public final synchronized g a(String str) {
        if (this.f20757c.containsKey(str)) {
            return (g) this.f20757c.get(str);
        }
        CctBackendFactory cctBackendFactoryB = this.f20755a.B(str);
        if (cctBackendFactoryB == null) {
            return null;
        }
        x0 x0Var = this.f20756b;
        g gVarCreate = cctBackendFactoryB.create(new b((Context) x0Var.f2795b, (m7.a) x0Var.f2796c, (m7.a) x0Var.f2797d, str));
        this.f20757c.put(str, gVarCreate);
        return gVarCreate;
    }
}
