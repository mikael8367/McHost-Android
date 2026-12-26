package qf;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Locale;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MediaType f31060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f31061d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OkHttpClient f31063b;

    static {
        MediaType.f28972c.getClass();
        f31060c = MediaType.Companion.a("application/json; charset=utf-8");
        f31061d = o.f30856a;
    }

    public v3(Context context, OkHttpClient http) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(http, "http");
        this.f31062a = context;
        this.f31063b = o.a(http);
    }

    public static final void a(v3 v3Var, w3 w3Var, String str) {
        v3Var.getClass();
        if (str != null) {
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            if (kotlin.jvm.internal.m.a(dVar != null ? dVar.f333b.f387a : null, str)) {
                boolean z2 = z.f31155a;
                z.c(w3Var.f31094f, w3Var.f31095g);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0106  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final w3 b(v3 v3Var, String str) {
        Long lValueOf;
        Long l10;
        String lowerCase;
        String string;
        v3Var.getClass();
        JSONObject jSONObject = new JSONObject(str);
        boolean zOptBoolean = jSONObject.optBoolean("isPremium", false);
        String strOptString = jSONObject.optString("subscriptionState");
        kotlin.jvm.internal.m.e(strOptString, "optString(...)");
        String strOptString2 = jSONObject.optString("expiryTime");
        kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
        boolean zOptBoolean2 = jSONObject.optBoolean("lifetimePremium", false);
        String strOptString3 = jSONObject.optString("premiumSource", "google_play");
        kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
        String str2 = null;
        if (!jSONObject.has("paidPassUntil") || jSONObject.isNull("paidPassUntil")) {
            lValueOf = null;
        } else {
            long jOptLong = jSONObject.optLong("paidPassUntil", -1L);
            lValueOf = Long.valueOf(jOptLong);
            if (jOptLong < 0) {
                lValueOf = null;
            }
        }
        if (!jSONObject.has("premiumChainUntil") || jSONObject.isNull("premiumChainUntil")) {
            l10 = null;
        } else {
            long jOptLong2 = jSONObject.optLong("premiumChainUntil", -1L);
            Long lValueOf2 = Long.valueOf(jOptLong2);
            if (jOptLong2 >= 0) {
                l10 = lValueOf2;
            } else {
                l10 = null;
            }
        }
        Boolean boolValueOf = (!jSONObject.has("acknowledged") || jSONObject.isNull("acknowledged")) ? null : Boolean.valueOf(jSONObject.optBoolean("acknowledged"));
        sg.i iVar = q2.f30958a;
        String strOptString4 = jSONObject.optString("basePlanId");
        kotlin.jvm.internal.m.c(strOptString4);
        if (sg.k.s0(strOptString4)) {
            strOptString4 = null;
        }
        if (strOptString4 == null || (string = sg.k.V0(strOptString4).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1412959777:
                    if (lowerCase.equals("annual")) {
                        str2 = "P1Y";
                    }
                    break;
                case -734561654:
                    if (lowerCase.equals("yearly")) {
                        str2 = "P1Y";
                    }
                    break;
                case 109260:
                    if (lowerCase.equals("p1m")) {
                        str2 = "P1M";
                    }
                    break;
                case 109272:
                    if (lowerCase.equals("p1y")) {
                        str2 = "P1Y";
                    }
                    break;
                case 3704893:
                    if (lowerCase.equals("year")) {
                        str2 = "P1Y";
                    }
                    break;
                case 104080000:
                    if (lowerCase.equals("month")) {
                        str2 = "P1M";
                    }
                    break;
                case 1236635661:
                    if (lowerCase.equals("monthly")) {
                        str2 = "P1M";
                    }
                    break;
            }
        }
        return new w3(zOptBoolean, strOptString, strOptString2, zOptBoolean2, strOptString3, lValueOf, l10, boolValueOf, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, cg.c cVar) throws Exception {
        s3 s3Var;
        if (cVar instanceof s3) {
            s3Var = (s3) cVar;
            int i4 = s3Var.f31003c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s3Var.f31003c = i4 - Integer.MIN_VALUE;
            } else {
                s3Var = new s3(this, cVar);
            }
        } else {
            s3Var = new s3(this, cVar);
        }
        Object objD = s3Var.f31001a;
        bg.a aVar = bg.a.f2840a;
        int i10 = s3Var.f31003c;
        if (i10 == 0) {
            cf.n5.y(objD);
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            if (dVar == null) {
                throw new IllegalStateException("Sign in with Google before verifying Premium.");
            }
            if (str != null && !kotlin.jvm.internal.m.a(dVar.f333b.f387a, str)) {
                throw new IllegalStateException("Account changed. Please try again.");
            }
            Task taskE = dVar.e(false);
            kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
            s3Var.f31003c = 1;
            objD = s5.r.d(taskE, s3Var);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objD);
        }
        String str2 = ((za.k) objD).f37080a;
        if (str2 != null) {
            return str2;
        }
        throw new IllegalStateException("Firebase did not return an ID token.");
    }
}
