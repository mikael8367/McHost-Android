package cf;

import android.content.Context;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0 f5228a = new x0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5229b = wf.l.W(new String[]{"runtime-evidence.json", "runtime-verified-modpacks.json", "modpack-runtime-evidence.json", "modpack-verdicts-v2.json"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vf.k f5230c = j5.z(new af.w0(5));

    public static File a(Context context) {
        return new File(context.getFilesDir(), "compat");
    }

    public static v0 c(String str) {
        Object objI;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(MediationMetaData.KEY_NAME);
            kotlin.jvm.internal.m.e(string, "getString(...)");
            long j = jSONObject.getLong("generatedAt");
            String string2 = jSONObject.getString("sha256");
            kotlin.jvm.internal.m.e(string2, "getString(...)");
            String lowerCase = string2.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            String string3 = jSONObject.getString(InAppPurchaseMetaData.KEY_SIGNATURE);
            kotlin.jvm.internal.m.e(string3, "getString(...)");
            objI = new v0(j, string, lowerCase, string3);
            Pattern patternCompile = Pattern.compile("[0-9a-f]{64}");
            kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
            if (!patternCompile.matcher(lowerCase).matches() || j <= 0) {
                objI = null;
            }
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return (v0) (objI instanceof vf.h ? null : objI);
    }

    public static boolean e(x0 x0Var, String name, byte[] bArr, v0 v0Var) {
        Object objI;
        PublicKey publicKey = (PublicKey) f5230c.getValue();
        kotlin.jvm.internal.m.f(name, "name");
        String str = v0Var.f5048c;
        kotlin.jvm.internal.m.f(publicKey, "publicKey");
        try {
            if (!v0Var.f5046a.equals(name)) {
                return false;
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new r(4), 30), str)) {
                return false;
            }
            byte[] bytes = ("mchost-compat-v1\n" + name + '\n' + v0Var.f5047b + '\n' + str).getBytes(sg.a.f32172a);
            kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(publicKey);
            signature.update(bytes);
            objI = Boolean.valueOf(signature.verify(Base64.getDecoder().decode(v0Var.f5049d)));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public final byte[] b(Context context, String str) throws IOException {
        kotlin.jvm.internal.m.f(context, "context");
        if (!f5229b.contains(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        vf.g gVarD = d(context, str);
        if (gVarD != null) {
            return (byte[]) gVarD.f34445a;
        }
        InputStream inputStreamOpen = context.getAssets().open("plugin-compatibility/".concat(str));
        try {
            kotlin.jvm.internal.m.c(inputStreamOpen);
            byte[] bArrN = s5.r.n(inputStreamOpen);
            inputStreamOpen.close();
            return bArrN;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(inputStreamOpen, th2);
                throw th3;
            }
        }
    }

    public final vf.g d(Context context, String str) {
        Object objI;
        try {
            File file = new File(a(context), str);
            File file2 = new File(a(context), str + ".sig");
            if (file.isFile() && file2.isFile() && file.length() <= 25165824) {
                byte[] bArrY = hg.l.y(file);
                v0 v0VarC = c(hg.l.A(file2));
                if (v0VarC != null) {
                    objI = e(this, str, bArrY, v0VarC) ? new vf.g(bArrY, v0VarC) : null;
                }
                return (vf.g) (objI instanceof vf.h ? null : objI);
            }
            return null;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
    }
}
