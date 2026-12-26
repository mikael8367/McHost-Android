package x9;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.internal.measurement.u9;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends u3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(z3 z3Var, int i4) {
        super(z3Var);
        this.f35789d = i4;
    }

    @Override // x9.u3
    public final void A() {
        int i4 = this.f35789d;
    }

    public boolean B() {
        y();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((j1) this.f20791a).f35593a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public void F(String str, v3 v3Var, u9 u9Var, u0 u0Var) {
        String str2;
        String str3 = v3Var.f35785a;
        j1 j1Var = (j1) this.f20791a;
        x();
        y();
        try {
            URL url = new URI(str3).toURL();
            this.f35702b.j0();
            byte[] bArrA = u9Var.a();
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            Map map = v3Var.f35786b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
            try {
                h1Var.L(new v0(this, str2, url, bArrA, map, u0Var));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.f35750f.g("Failed to parse URL. Not uploading MeasurementBatch. appId", t0.G(str2), str3);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            str2 = str;
        }
    }

    private final void D() {
    }

    private final void E() {
    }
}
