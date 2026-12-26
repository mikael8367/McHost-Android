package r8;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.common.api.internal.l;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f31495c = new j0("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f31497b;

    public c(String str) {
        z.e(str);
        this.f31496a = str;
        this.f31497b = new l(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = f31495c;
        Status status = Status.C;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f31496a).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f5936e;
            } else {
                j0Var.i("Unable to revoke access!", new Object[0]);
            }
            j0Var.f("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e10) {
            j0Var.i("IOException when revoking access: ".concat(String.valueOf(e10.toString())), new Object[0]);
        } catch (Exception e11) {
            j0Var.i("Exception when revoking access: ".concat(String.valueOf(e11.toString())), new Object[0]);
        }
        this.f31497b.s(status);
    }
}
