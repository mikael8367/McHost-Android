package wa;

import android.os.Bundle;
import com.google.android.gms.internal.p000firebaseauthapi.f;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.HashSet;
import la.i;
import n6.d;
import u0.m;
import x9.w1;
import x9.x1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34866b;

    public /* synthetic */ b(Object obj, int i4) {
        this.f34865a = i4;
        this.f34866b = obj;
    }

    @Override // x9.x1
    public final void a(long j, Bundle bundle, String str, String str2) {
        int i4 = this.f34865a;
        Object obj = this.f34866b;
        switch (i4) {
            case 0:
                m mVar = (m) obj;
                if (((HashSet) mVar.f33225a).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    i iVar = a.f34859a;
                    String strG = w1.g(str2, w1.f35795f, w1.f35790a);
                    if (strG != null) {
                        str2 = strG;
                    }
                    bundle2.putString("events", str2);
                    ((f) mVar.f33226b).j(2, bundle2);
                    break;
                }
                break;
            default:
                if (str != null && !a.f34859a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(MediationMetaData.KEY_NAME, str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((f) ((d) obj).f28400a).j(3, bundle3);
                    break;
                }
                break;
        }
    }
}
