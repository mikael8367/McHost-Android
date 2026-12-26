package cf;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5135b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context, ag.c cVar) {
        super(2, cVar);
        this.f5135b = context;
    }

    public static final byte[] j(OkHttpClient okHttpClient, String str, int i4) {
        Object objI;
        ResponseBody responseBody;
        try {
            Request.Builder builder = new Request.Builder();
            builder.g("https://api.mchostapp.com/compat/" + str);
            Response responseA = okHttpClient.b(builder.a()).a();
            try {
                if (responseA.I() && (responseBody = responseA.C) != null && responseBody.Q() <= i4) {
                    InputStream inputStreamK = responseBody.k();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i10 = inputStreamK.read(bArr);
                            if (i10 < 0) {
                                objI = byteArrayOutputStream.toByteArray();
                                inputStreamK.close();
                                responseA.close();
                                break;
                            }
                            if (byteArrayOutputStream.size() + i10 > i4) {
                                inputStreamK.close();
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                v6.a.e(responseA, th);
                                throw th2;
                            }
                        }
                        return (byte[]) (objI instanceof vf.h ? null : objI);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(inputStreamK, th3);
                            throw th4;
                        }
                    }
                }
                responseA.close();
                return null;
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        w0 w0Var = new w0(this.f5135b, cVar);
        w0Var.f5134a = obj;
        return w0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        w0Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        Context context = this.f5135b;
        SharedPreferences sharedPreferences = context.getSharedPreferences("compat_lists", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - sharedPreferences.getLong("checkedAt", 0L);
        if (0 > j || j >= 43200000) {
            sharedPreferences.edit().putLong("checkedAt", jCurrentTimeMillis).apply();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builder.c(20L, timeUnit);
            builder.d(60L, timeUnit);
            builder.f28991h = false;
            builder.f28992i = false;
            OkHttpClient okHttpClient = new OkHttpClient(builder);
            x0 x0Var = x0.f5228a;
            x0.a(context).mkdirs();
            for (String str : x0.f5229b) {
                try {
                    byte[] bArrJ = j(okHttpClient, str + ".sig", CodedOutputStream.DEFAULT_BUFFER_SIZE);
                    if (bArrJ != null) {
                        x0 x0Var2 = x0.f5228a;
                        Charset charset = sg.a.f32172a;
                        v0 v0VarC = x0.c(new String(bArrJ, charset));
                        if (v0VarC != null) {
                            vf.g gVarD = x0Var2.d(context, str);
                            v0 v0Var = gVarD != null ? (v0) gVarD.f34446b : null;
                            if (v0Var == null || v0VarC.f5047b > v0Var.f5047b) {
                                byte[] bArrJ2 = j(okHttpClient, str, 25165824);
                                if (bArrJ2 != null && x0.e(x0Var2, str, bArrJ2, v0VarC)) {
                                    new JSONObject(new String(bArrJ2, charset));
                                    File file = new File(x0.a(context), str + ".tmp");
                                    File file2 = new File(x0.a(context), str + ".sig.tmp");
                                    hg.l.G(file, bArrJ2);
                                    String string = new JSONObject().put(MediationMetaData.KEY_NAME, v0VarC.f5046a).put("generatedAt", v0VarC.f5047b).put("sha256", v0VarC.f5048c).put(InAppPurchaseMetaData.KEY_SIGNATURE, v0VarC.f5049d).toString();
                                    kotlin.jvm.internal.m.e(string, "toString(...)");
                                    hg.l.H(file2, string);
                                    new File(x0.a(context), str + ".sig").delete();
                                    File file3 = new File(x0.a(context), str);
                                    file3.delete();
                                    if (file.renameTo(file3)) {
                                        if (file2.renameTo(new File(x0.a(context), str + ".sig"))) {
                                            Log.i("McHost", "Compatibility list " + str + " updated (" + v0VarC.f5047b + ").");
                                        }
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable th2) {
                    n5.i(th2);
                }
            }
        }
        return vf.r.f34459a;
    }
}
