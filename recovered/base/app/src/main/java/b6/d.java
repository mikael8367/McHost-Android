package b6;

import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2142b;

    public /* synthetic */ d(Object obj, int i4) {
        this.f2141a = i4;
        this.f2142b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zc.c cVarA;
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        switch (this.f2141a) {
            case 0:
                return Integer.valueOf(g.a((WorkDatabase) ((q5.j) this.f2142b).f30337b, "next_alarm_manager_id"));
            case 1:
                hb.n nVar = ((hb.s) this.f2142b).f23325g;
                nVar.getClass();
                ib.d.a();
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = nVar.f23295c;
                nb.c cVar = (nb.c) fVar.f16407c;
                String str = (String) fVar.f16406b;
                cVar.getClass();
                boolean z2 = true;
                if (new File((File) cVar.f28446c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    nb.c cVar2 = (nb.c) fVar.f16407c;
                    cVar2.getClass();
                    new File((File) cVar2.f28446c, str).delete();
                } else {
                    String strF = nVar.f();
                    if (strF == null || !nVar.j.c(strF)) {
                        z2 = false;
                    }
                }
                return Boolean.valueOf(z2);
            case 2:
                com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) ((com.google.android.gms.internal.p000firebaseauthapi.f) this.f2142b).f16407c;
                b4.s sVar = (b4.s) dVar.f15912f;
                pb.c cVar3 = (pb.c) dVar.f15908b;
                String str2 = sVar.f1983a;
                ib.d.b();
                try {
                    HashMap mapD = b4.s.d(cVar3);
                    ze.f fVar2 = new ze.f(str2, mapD);
                    fVar2.o("User-Agent", "Crashlytics Android SDK/20.1.1");
                    fVar2.o("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    b4.s.a(fVar2, cVar3);
                    String str3 = "Requesting settings from " + str2;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    String str4 = "Settings query params were: " + mapD;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str4, null);
                    }
                    return sVar.e(fVar2.j());
                } catch (IOException e10) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e10);
                    return null;
                }
            case 3:
                return new q5.f((JsReplyProxyBoundaryInterface) this.f2142b);
            case 4:
                return ((yc.j) this.f2142b).a("firebase");
            default:
                zc.k kVar = (zc.k) this.f2142b;
                synchronized (kVar) {
                    cVarA = null;
                    try {
                        try {
                            fileInputStreamOpenFileInput = kVar.f37216a.openFileInput(kVar.f37217b);
                            try {
                                int iAvailable = fileInputStreamOpenFileInput.available();
                                byte[] bArr = new byte[iAvailable];
                                fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                                cVarA = zc.c.a(new JSONObject(new String(bArr, "UTF-8")));
                                fileInputStreamOpenFileInput.close();
                            } catch (FileNotFoundException | JSONException unused) {
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                if (fileInputStreamOpenFileInput != null) {
                                    fileInputStreamOpenFileInput.close();
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (FileNotFoundException | JSONException unused2) {
                        fileInputStreamOpenFileInput = null;
                    } catch (Throwable th5) {
                        fileInputStreamOpenFileInput = null;
                        th2 = th5;
                    }
                }
                return cVarA;
        }
    }
}
