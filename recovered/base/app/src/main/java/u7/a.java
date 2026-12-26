package u7;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.bx;
import com.google.android.gms.internal.ads.hv;
import com.google.android.gms.internal.ads.zw;
import java.util.Collections;
import java.util.List;
import z7.d0;
import z7.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bx f33282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hv f33283d = new hv(Collections.EMPTY_LIST, false);

    public a(Context context, bx bxVar) {
        this.f33280a = context;
        this.f33282c = bxVar;
    }

    public final boolean a() {
        bx bxVar = this.f33282c;
        return ((bxVar == null || !((zw) bxVar).f15802g.f6365f) && !this.f33283d.f8799a) || this.f33281b;
    }

    public final void b(String str) {
        List<String> list;
        hv hvVar = this.f33283d;
        bx bxVar = this.f33282c;
        if ((bxVar == null || !((zw) bxVar).f15802g.f6365f) && !hvVar.f8799a) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (bxVar != null) {
            ((zw) bxVar).b(str, null, 3);
            return;
        }
        if (!hvVar.f8799a || (list = hvVar.f8800b) == null) {
            return;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2)) {
                String strReplace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                d0 d0Var = k.C.f33309c;
                new u(this.f33280a, "", strReplace, null).w();
            }
        }
    }
}
