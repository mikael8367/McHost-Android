package df;

import com.google.protobuf.CodedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f20300a;

    public z0(OkHttpClient shared) {
        kotlin.jvm.internal.m.f(shared, "shared");
        String str = qf.o.f30856a;
        OkHttpClient.Builder builderC = shared.c();
        builderC.b(15L, TimeUnit.SECONDS);
        this.f20300a = qf.o.a(new OkHttpClient(builderC));
    }

    public static final Object a(z0 z0Var, ResponseBody responseBody, cg.i iVar) throws IOException {
        InputStream inputStreamK = responseBody.k();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
            while (true) {
                ug.e0.o(iVar.getContext());
                int i4 = inputStreamK.read(bArr);
                if (i4 < 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStreamK.close();
                    kotlin.jvm.internal.m.e(byteArray, "use(...)");
                    return byteArray;
                }
                if (byteArrayOutputStream.size() + i4 > 16384) {
                    throw new IllegalArgumentException("UDP control response too large.");
                }
                byteArrayOutputStream.write(bArr, 0, i4);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(inputStreamK, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    public static a1 c(JSONObject jSONObject, String service, int i4, String hostname, String str) throws JSONException {
        String lowerCase;
        String string;
        String str2;
        String str3;
        String string2;
        String strA;
        kotlin.jvm.internal.m.f(service, "service");
        kotlin.jvm.internal.m.f(hostname, "hostname");
        if (!kotlin.jvm.internal.m.a(jSONObject.optString("protocol"), "udp") || !kotlin.jvm.internal.m.a(jSONObject.optString("service"), service)) {
            throw new IllegalArgumentException("UDP allocation scope mismatch.");
        }
        Object obj = jSONObject.get("remotePort");
        if (!(obj instanceof Integer)) {
            throw new IllegalArgumentException("Invalid UDP allocation port.");
        }
        if (!kotlin.jvm.internal.m.a(jSONObject.getString("publicHostname"), hostname)) {
            throw new IllegalArgumentException("UDP allocation belongs to another tunnel.");
        }
        String strOptString = jSONObject.optString("publicIp");
        kotlin.jvm.internal.m.c(strOptString);
        String str4 = null;
        String str5 = strOptString.length() > 0 ? strOptString : null;
        String strOptString2 = jSONObject.optString("bedrockHost");
        kotlin.jvm.internal.m.c(strOptString2);
        if (strOptString2.length() <= 0) {
            strOptString2 = null;
        }
        int iIntValue = ((Number) obj).intValue();
        sg.i iVar = e1.f19825a;
        if (strOptString2 == null || (strA = e1.a(strOptString2)) == null) {
            if (str == null || (string2 = sg.k.V0(str).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string2.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase == null) {
                lowerCase = "";
            }
            if (lowerCase.length() == 0 || lowerCase.equals("eu") || str5 == null || (string = sg.k.V0(str5).toString()) == null) {
                str2 = hostname;
                str3 = str2;
            } else {
                if (e1.f19825a.e(string) && !e1.f19826b.a(string)) {
                    str4 = string;
                }
                if (str4 == null) {
                    str2 = hostname;
                    str3 = str2;
                } else {
                    str2 = hostname;
                    str3 = str4;
                }
            }
        } else {
            str3 = strA;
            str2 = hostname;
        }
        return new a1(service, i4, iIntValue, str2, str5, str3);
    }

    public final Object b(String str, cg.i iVar) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new a0.k(str, this, null, 24), iVar);
    }
}
