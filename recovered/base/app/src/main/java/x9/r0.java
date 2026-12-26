package x9;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.android.gms.internal.ads.nr;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Runnable {
    public final Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35713a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f35717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35718f;

    public /* synthetic */ r0(String str, u0 u0Var, int i4, IOException iOException, byte[] bArr, Map map) {
        w8.z.h(u0Var);
        this.f35716d = u0Var;
        this.f35714b = i4;
        this.f35717e = iOException;
        this.f35718f = bArr;
        this.f35715c = str;
        this.C = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35713a) {
            case 0:
                t0 t0Var = (t0) this.C;
                a1 a1Var = ((j1) t0Var.f20791a).f35598e;
                j1.j(a1Var);
                if (!a1Var.f35695b) {
                    Log.println(6, t0Var.J(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (t0Var.f35747c == 0) {
                    g gVar = ((j1) t0Var.f20791a).f35597d;
                    if (gVar.f35532e == null) {
                        synchronized (gVar) {
                            try {
                                if (gVar.f35532e == null) {
                                    j1 j1Var = (j1) gVar.f20791a;
                                    ApplicationInfo applicationInfo = j1Var.f35593a.getApplicationInfo();
                                    String strG = b9.b.g();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        gVar.f35532e = Boolean.valueOf(str != null && str.equals(strG));
                                    }
                                    if (gVar.f35532e == null) {
                                        gVar.f35532e = Boolean.TRUE;
                                        t0 t0Var2 = j1Var.f35599f;
                                        j1.l(t0Var2);
                                        t0Var2.f35750f.e("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (gVar.f35532e.booleanValue()) {
                        t0Var.f35747c = 'C';
                    } else {
                        t0Var.f35747c = 'c';
                    }
                    break;
                }
                if (t0Var.f35748d < 0) {
                    ((j1) t0Var.f20791a).f35597d.E();
                    t0Var.f35748d = 161000L;
                }
                int i4 = this.f35714b;
                char c10 = t0Var.f35747c;
                long j = t0Var.f35748d;
                String str2 = this.f35715c;
                Object obj = this.f35716d;
                Object obj2 = this.f35717e;
                Object obj3 = this.f35718f;
                char cCharAt = "01VDIWEA?".charAt(i4);
                String strK = t0.K(true, str2, obj, obj2, obj3);
                StringBuilder sb2 = new StringBuilder(l.c.b(String.valueOf(cCharAt).length() + 1, String.valueOf(c10).length(), String.valueOf(j).length(), 1) + strK.length());
                sb2.append(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                sb2.append(cCharAt);
                sb2.append(c10);
                sb2.append(j);
                sb2.append(":");
                sb2.append(strK);
                String string = sb2.toString();
                if (string.length() > 1024) {
                    string = str2.substring(0, 1024);
                }
                nr nrVar = a1Var.f35355e;
                if (nrVar != null) {
                    String str3 = (String) nrVar.f10976d;
                    a1 a1Var2 = (a1) nrVar.f10977e;
                    a1Var2.x();
                    if (((a1) nrVar.f10977e).B().getLong((String) nrVar.f10974b, 0L) == 0) {
                        nrVar.d();
                    }
                    if (string == null) {
                        string = "";
                    }
                    SharedPreferences sharedPreferencesB = a1Var2.B();
                    String str4 = (String) nrVar.f10975c;
                    long j10 = sharedPreferencesB.getLong(str4, 0L);
                    if (j10 <= 0) {
                        SharedPreferences.Editor editorEdit = a1Var2.B().edit();
                        editorEdit.putString(str3, string);
                        editorEdit.putLong(str4, 1L);
                        editorEdit.apply();
                        return;
                    }
                    e4 e4Var = ((j1) a1Var2.f20791a).E;
                    j1.j(e4Var);
                    long jNextLong = e4Var.x0().nextLong() & Long.MAX_VALUE;
                    long j11 = j10 + 1;
                    long j12 = Long.MAX_VALUE / j11;
                    SharedPreferences.Editor editorEdit2 = a1Var2.B().edit();
                    if (jNextLong < j12) {
                        editorEdit2.putString(str3, string);
                    }
                    editorEdit2.putLong(str4, j11);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((u0) this.f35716d).d(this.f35715c, this.f35714b, (Throwable) this.f35717e, (byte[]) this.f35718f, (Map) this.C);
                return;
        }
    }

    public r0(t0 t0Var, int i4, String str, Object obj, Object obj2, Object obj3) {
        this.f35714b = i4;
        this.f35715c = str;
        this.f35716d = obj;
        this.f35717e = obj2;
        this.f35718f = obj3;
        this.C = t0Var;
    }
}
