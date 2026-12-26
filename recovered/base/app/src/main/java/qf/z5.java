package qf;

import android.content.Context;
import com.fatfrog.mchost.R;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Set;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z5 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ab.d f31177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f31180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a6 f31181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(String str, JSONObject jSONObject, a6 a6Var, ag.c cVar) {
        super(2, cVar);
        this.f31179c = str;
        this.f31180d = jSONObject;
        this.f31181e = a6Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new z5(this.f31179c, this.f31180d, this.f31181e, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z5) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0238  */
    /* JADX WARN: Code duplicated, block: B:161:0x0249  */
    /* JADX WARN: Code duplicated, block: B:162:0x024a  */
    /* JADX WARN: Code duplicated, block: B:189:0x029c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140 A[PHI: r11
      0x0140: PHI (r11v6 java.lang.String) = 
      (r11v5 java.lang.String)
      (r11v9 java.lang.String)
      (r11v12 java.lang.String)
      (r11v15 java.lang.String)
      (r11v18 java.lang.String)
      (r11v21 java.lang.String)
      (r11v24 java.lang.String)
     binds: [B:164:0x024d, B:150:0x022f, B:133:0x0208, B:116:0x01e0, B:95:0x01a9, B:74:0x0172, B:53:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x015d  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        ab.d dVar;
        boolean z2;
        String str;
        Context context;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Context context2;
        Object objI6;
        Object objI7;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f31178b;
        if (i4 == 0) {
            cf.n5.y(obj);
            ab.d dVar2 = FirebaseAuth.getInstance().f18329f;
            if (dVar2 == null) {
                throw new IllegalStateException("Sign in to verify server time.");
            }
            Task taskE = dVar2.e(false);
            kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
            this.f31177a = dVar2;
            this.f31178b = 1;
            Object objD = s5.r.d(taskE, this);
            if (objD == aVar) {
                return aVar;
            }
            dVar = dVar2;
            obj = objD;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = this.f31177a;
            cf.n5.y(obj);
        }
        String str3 = ((za.k) obj).f37080a;
        if (str3 == null) {
            throw new IllegalStateException("Please sign in again.");
        }
        String route = this.f31179c;
        JSONObject body = this.f31180d;
        boolean z8 = this.f31181e.f30518f;
        kotlin.jvm.internal.m.f(route, "route");
        kotlin.jvm.internal.m.f(body, "body");
        if (route.equals("sync") && z8) {
            body = new JSONObject(body.toString()).put("tasteSeen", true);
            kotlin.jvm.internal.m.e(body, "put(...)");
        }
        Request.Builder builder = new Request.Builder();
        builder.g(o.f30856a + "/time/v1/" + this.f31179c);
        builder.d("Authorization", "Bearer ".concat(str3));
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = body.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        MediaType.f28972c.getClass();
        MediaType mediaTypeA = MediaType.Companion.a("application/json");
        companion.getClass();
        builder.f(RequestBody.Companion.b(string, mediaTypeA));
        Response responseA = this.f31181e.f30513a.b(builder.a()).a();
        a6 a6Var = this.f31181e;
        String route2 = this.f31179c;
        try {
            if (!kotlin.jvm.internal.m.a(a6.b(), dVar.f333b.f387a)) {
                throw new IllegalStateException("Account changed. Please try again.");
            }
            ResponseBody responseBody = responseA.C;
            Object obj2 = null;
            Object obj3 = null;
            Object obj4 = null;
            Object obj5 = null;
            Object obj6 = null;
            Object obj7 = null;
            Object obj8 = null;
            String strM0 = responseBody != null ? responseBody.m0() : null;
            if (strM0 == null) {
                strM0 = "";
            }
            JSONObject jSONObject = new JSONObject(strM0);
            if (responseA.I()) {
                Set set = ef.k.f21006a;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("flags");
                Boolean boolValueOf = jSONObjectOptJSONObject != null ? Boolean.valueOf(jSONObjectOptJSONObject.optBoolean("passFirst", false)) : null;
                if (boolValueOf != null) {
                    a6Var.f30514b = boolValueOf.booleanValue();
                }
                if (jSONObject.has("flags")) {
                    a6Var.f30515c = ef.k.d(jSONObject);
                }
                boolean z10 = a6Var.f30518f;
                kotlin.jvm.internal.m.f(route2, "route");
                if (!z10) {
                    z2 = false;
                } else if ((route2.equals("sync") || route2.equals("run")) && t.e(jSONObject) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                a6Var.f30518f = z2;
                if (route2.equals("sync") || route2.equals("run")) {
                    a6Var.f30516d.j(t.e(jSONObject));
                }
                JSONObject jSONObjectPut = jSONObject.put("verifiedUid", dVar.f333b.f387a);
                responseA.close();
                return jSONObjectPut;
            }
            String strOptString = jSONObject.optString("error");
            kotlin.jvm.internal.m.e(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("error");
            if (strOptString2 != null) {
                switch (strOptString2.hashCode()) {
                    case -2097686630:
                        if (!strOptString2.equals("AD_FALLBACK_LIMIT")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.tm_time_failed);
                                } catch (Throwable th2) {
                                    objI = cf.n5.i(th2);
                                }
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                            break;
                        } else {
                            str = "No ad is available right now. Try again later, or play at home over Wi-Fi.";
                            Context context3 = c.f30553c;
                            if (context3 != null) {
                                try {
                                    objI2 = context3.getString(R.string.win_fallback_used);
                                } catch (Throwable th3) {
                                    objI2 = cf.n5.i(th3);
                                }
                                if (!(objI2 instanceof vf.h)) {
                                    obj7 = objI2;
                                }
                                str2 = (String) obj7;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        break;
                    case -1987808683:
                        if (!strOptString2.equals("UPDATE_REQUIRED")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "Update McHost to the newest version to keep playing over the internet.";
                            Context context4 = c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI3 = context4.getString(R.string.win_update_required);
                                } catch (Throwable th4) {
                                    objI3 = cf.n5.i(th4);
                                }
                                if (!(objI3 instanceof vf.h)) {
                                    obj6 = objI3;
                                }
                                str2 = (String) obj6;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        break;
                    case -1539911115:
                        if (!strOptString2.equals("WINDOW_ACTIVE")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "You can extend in the last 30 minutes.";
                            Context context5 = c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI4 = context5.getString(R.string.win_extend_later);
                                } catch (Throwable th5) {
                                    objI4 = cf.n5.i(th5);
                                }
                                if (!(objI4 instanceof vf.h)) {
                                    obj5 = objI4;
                                }
                                str2 = (String) obj5;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        break;
                    case -199427740:
                        if (!strOptString2.equals("TEST_REWARDS_DISABLED")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "Test ad rewards are not enabled for this account.";
                        }
                        break;
                    case 804150485:
                        if (!strOptString2.equals("SERVER_TIME_REQUIRED")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "Internet play has ended. Open McHost to play again.";
                            Context context6 = c.f30553c;
                            if (context6 != null) {
                                try {
                                    objI5 = context6.getString(R.string.win_time_required);
                                } catch (Throwable th6) {
                                    objI5 = cf.n5.i(th6);
                                }
                                if (!(objI5 instanceof vf.h)) {
                                    obj4 = objI5;
                                }
                                str2 = (String) obj4;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        break;
                    case 1110263064:
                        if (!strOptString2.equals("TEST_REWARD_LIMIT")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "Today’s test reward limit has been reached.";
                        }
                        break;
                    case 1385475801:
                        if (!strOptString2.equals("ADS_NOT_CONFIGURED")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        str = "Server time cannot be verified yet. Please try again later.";
                        context2 = c.f30553c;
                        if (context2 != null) {
                            try {
                                objI6 = context2.getString(R.string.tm_time_unavailable);
                            } catch (Throwable th7) {
                                objI6 = cf.n5.i(th7);
                            }
                            if (objI6 instanceof vf.h) {
                                obj3 = objI6;
                            }
                            str2 = (String) obj3;
                            if (str2 == null) {
                                str = str2;
                            }
                        }
                        break;
                    case 1930067708:
                        if (!strOptString2.equals("TIME_NOT_CONFIGURED")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        str = "Server time cannot be verified yet. Please try again later.";
                        context2 = c.f30553c;
                        if (context2 != null) {
                            objI6 = context2.getString(R.string.tm_time_unavailable);
                            if (objI6 instanceof vf.h) {
                                obj3 = objI6;
                            }
                            str2 = (String) obj3;
                            if (str2 == null) {
                                str = str2;
                            }
                        }
                        break;
                    case 2098355760:
                        if (!strOptString2.equals("HOST_BUSY")) {
                            str = "Could not verify server time. Check your connection and try again.";
                            context = c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.tm_time_failed);
                                if (!(objI instanceof vf.h)) {
                                    obj8 = objI;
                                }
                                str2 = (String) obj8;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        } else {
                            str = "This account is already hosting a server. Wait for that session to end.";
                            Context context7 = c.f30553c;
                            if (context7 != null) {
                                try {
                                    objI7 = context7.getString(R.string.tm_host_busy);
                                } catch (Throwable th8) {
                                    objI7 = cf.n5.i(th8);
                                }
                                if (!(objI7 instanceof vf.h)) {
                                    obj2 = objI7;
                                }
                                str2 = (String) obj2;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        break;
                    default:
                        str = "Could not verify server time. Check your connection and try again.";
                        context = c.f30553c;
                        if (context != null) {
                            objI = context.getString(R.string.tm_time_failed);
                            if (!(objI instanceof vf.h)) {
                                obj8 = objI;
                            }
                            str2 = (String) obj8;
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        break;
                }
            } else {
                str = "Could not verify server time. Check your connection and try again.";
                context = c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.tm_time_failed);
                    if (!(objI instanceof vf.h)) {
                        obj8 = objI;
                    }
                    str2 = (String) obj8;
                    if (str2 != null) {
                        str = str2;
                    }
                }
            }
            throw new b6(strOptString, str);
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                v6.a.e(responseA, th9);
                throw th10;
            }
        }
    }
}
