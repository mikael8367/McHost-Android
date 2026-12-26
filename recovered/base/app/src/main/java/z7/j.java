package z7;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.fg0;
import com.google.android.gms.internal.ads.gg0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f37016a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f37017b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f37018c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37019d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37020e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f37021f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public gg0 f37022g;

    public static final String j(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put("User-Agent", u7.k.C.f33309c.E(context, str2));
        p pVarA = new r(context).a(0, str, map, null);
        try {
            return (String) pVarA.f10714a.get(((Integer) v7.r.f34166e.f34169c.a(yl.f15100m6)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            String strValueOf = String.valueOf(str);
            int i4 = z.f37050b;
            a8.m.d("Interrupted while retrieving a response from: ".concat(strValueOf), e10);
            pVarA.cancel(true);
            return null;
        } catch (TimeoutException e11) {
            String strValueOf2 = String.valueOf(str);
            int i10 = z.f37050b;
            a8.m.d("Timeout while retrieving a response from: ".concat(strValueOf2), e11);
            pVarA.cancel(true);
            return null;
        } catch (Exception e12) {
            String strValueOf3 = String.valueOf(str);
            int i11 = z.f37050b;
            a8.m.d("Error retrieving a response from: ".concat(strValueOf3), e12);
            return null;
        }
    }

    public final void a(Context context) {
        gg0 gg0Var;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue() || (gg0Var = this.f37022g) == null) {
            return;
        }
        gg0Var.e(new h(this, context), fg0.f8005d);
    }

    public final boolean b(Context context, String str, String str2) {
        ul ulVar = yl.f15064k6;
        v7.r rVar = v7.r.f34166e;
        String strJ = j(context, k(context, (String) rVar.f34169c.a(ulVar), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strJ)) {
            int i4 = z.f37050b;
            a8.m.a("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(new JSONObject(strJ.trim()).optString("debug_mode"));
            f(zEquals);
            if (((Boolean) rVar.f34169c.a(yl.Ra)).booleanValue()) {
                b0 b0VarG = u7.k.C.f33314h.g();
                if (true != zEquals) {
                    str = "";
                }
                b0VarG.f(str);
            }
            return zEquals;
        } catch (JSONException e10) {
            int i10 = z.f37050b;
            a8.m.g("Fail to get debug mode response json.", e10);
            return false;
        }
    }

    public final void c(Context context, String str, String str2) {
        d0 d0Var = u7.k.C.f33309c;
        d0.t(context, k(context, (String) v7.r.f34166e.f34169c.a(yl.f15032i6), str, str2));
    }

    public final boolean d(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !h()) {
            return false;
        }
        int i4 = z.f37050b;
        a8.m.a("Sending troubleshooting signals to the server.");
        e(context, str, str2, str3);
        return true;
    }

    public final void e(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = k(context, (String) v7.r.f34166e.f34169c.a(yl.f15082l6), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        d0 d0Var = u7.k.C.f33309c;
        new u(context, str, builderBuildUpon.build().toString(), null).w();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0003, B:6:0x0017, B:8:0x0026, B:11:0x002c, B:13:0x0032, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:21:0x0046), top: B:25:0x0003 }] */
    public final void f(boolean z2) {
        synchronized (this.f37016a) {
            try {
                this.f37020e = z2;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue()) {
                    u7.k.C.f33314h.g().e(z2);
                    gg0 gg0Var = this.f37022g;
                    if (gg0Var != null) {
                        if (gg0Var.f8290u) {
                            if (z2) {
                                if (!gg0Var.f8288s) {
                                    gg0Var.k();
                                }
                            }
                        } else if (z2) {
                            gg0Var.j();
                            if (!gg0Var.f8288s) {
                                gg0Var.k();
                            }
                        }
                        if (!gg0Var.f()) {
                            gg0Var.l();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean g() {
        boolean z2;
        synchronized (this.f37016a) {
            z2 = this.f37020e;
        }
        return z2;
    }

    public final boolean h() {
        boolean z2;
        synchronized (this.f37016a) {
            z2 = this.f37019d;
        }
        return z2;
    }

    public final void i(Context context, String str, boolean z2, boolean z8) {
        if (context instanceof Activity) {
            d0.f36977l.post(new i(this, context, str, z2, z8));
        } else {
            int i4 = z.f37050b;
            a8.m.e("Can not create dialog without Activity Context");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006f A[Catch: all -> 0x0032, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0013, B:7:0x0019, B:12:0x003d, B:14:0x0045, B:16:0x0056, B:19:0x0068, B:11:0x0034, B:20:0x006f, B:21:0x0071), top: B:26:0x000b, inners: #1, #2 }] */
    public final Uri k(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f37016a) {
            if (TextUtils.isEmpty(this.f37017b)) {
                d0 d0Var = u7.k.C.f33309c;
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    b9.b.e(fileInputStreamOpenFileInput, byteArrayOutputStream, true);
                    str5 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                } catch (IOException unused) {
                    int i4 = z.f37050b;
                    a8.m.a("Error reading from internal storage.");
                    str5 = "";
                }
                this.f37017b = str5;
                if (TextUtils.isEmpty(str5)) {
                    d0 d0Var2 = u7.k.C.f33309c;
                    String string = UUID.randomUUID().toString();
                    this.f37017b = string;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes(StandardCharsets.UTF_8));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e10) {
                        int i10 = z.f37050b;
                        a8.m.d("Error writing to file in internal storage.", e10);
                    }
                    str4 = this.f37017b;
                } else {
                    str4 = this.f37017b;
                }
            } else {
                str4 = this.f37017b;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }
}
