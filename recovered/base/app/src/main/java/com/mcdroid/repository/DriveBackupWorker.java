package com.mcdroid.repository;

import af.t2;
import af.w0;
import ag.c;
import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import cf.ji;
import cf.l3;
import cf.n5;
import cf.p3;
import cf.t3;
import cf.u3;
import com.google.android.gms.common.api.e;
import com.google.android.gms.tasks.Task;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import org.json.JSONArray;
import org.json.JSONObject;
import pg.f;
import pg.g;
import ph.a0;
import ph.d;
import r5.i;
import r5.s;
import r5.t;
import s5.r;
import sg.k;
import v6.a;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DriveBackupWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f18726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18727b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveBackupWorker(Context context, WorkerParameters params) {
        super(context, params);
        m.f(context, "context");
        m.f(params, "params");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.c(30L, TimeUnit.SECONDS);
        TimeUnit unit = TimeUnit.MINUTES;
        m.f(unit, "unit");
        builder.f29007y = Util.b(10L, unit);
        builder.d(2L, unit);
        this.f18726a = new OkHttpClient(builder);
        this.f18727b = "https://www.googleapis.com/drive/v3";
    }

    public final String a(String str) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        StringBuilder sb2 = new StringBuilder();
        String str2 = this.f18727b;
        sb2.append(str2);
        sb2.append("/files?spaces=drive&fields=files(id)&q=");
        sb2.append(URLEncoder.encode("name='McHost backups' and mimeType='application/vnd.google-apps.folder' and trashed=false", "UTF-8"));
        JSONArray jSONArrayOptJSONArray = b(str, sb2.toString()).optJSONArray("files");
        if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (strOptString = jSONObjectOptJSONObject.optString("id")) != null) {
            if (k.s0(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                return strOptString;
            }
        }
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = new JSONObject().put(MediationMetaData.KEY_NAME, "McHost backups").put("mimeType", "application/vnd.google-apps.folder").toString();
        m.e(string, "toString(...)");
        MediaType.f28972c.getClass();
        MediaType mediaTypeA = MediaType.Companion.a("application/json");
        companion.getClass();
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaTypeA);
        Request.Builder builder = new Request.Builder();
        builder.g(str2 + "/files?fields=id");
        StringBuilder sb3 = new StringBuilder("Bearer ");
        sb3.append(str);
        builder.d("Authorization", sb3.toString());
        builder.f(requestBody$Companion$toRequestBody$2B);
        Response responseA = this.f18726a.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException(("Drive folder " + responseA.f29035d).toString());
            }
            ResponseBody responseBody = responseA.C;
            m.c(responseBody);
            String string2 = new JSONObject(responseBody.m0()).getString("id");
            responseA.close();
            m.e(string2, "use(...)");
            return string2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                a.e(responseA, th2);
                throw th3;
            }
        }
    }

    public final JSONObject b(String str, String str2) {
        Request.Builder builder = new Request.Builder();
        builder.g(str2);
        builder.d("Authorization", "Bearer " + str);
        Response responseA = this.f18726a.b(builder.a()).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException(("Drive " + responseA.f29035d).toString());
            }
            ResponseBody responseBody = responseA.C;
            m.c(responseBody);
            JSONObject jSONObject = new JSONObject(responseBody.m0());
            responseA.close();
            return jSONObject;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                a.e(responseA, th2);
                throw th3;
            }
        }
    }

    public final p3 c(String str, int i4, String str2) throws Exception {
        int iIntValue;
        String strOptString;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18727b);
        sb2.append("/files?spaces=drive&orderBy=createdTime%20desc&pageSize=100&fields=files(id)&q=");
        sb2.append(URLEncoder.encode("appProperties has { key='mchostServer' and value='" + str2 + "' } and trashed=false", "UTF-8"));
        JSONArray jSONArrayOptJSONArray = b(str, sb2.toString()).optJSONArray("files");
        int i10 = 0;
        if (jSONArrayOptJSONArray == null) {
            return new p3(0, 0, 0);
        }
        g gVarL = l3.L(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.nextInt());
            String str3 = null;
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("id")) != null && b.f("[A-Za-z0-9_-]{10,100}", "compile(...)", strOptString)) {
                str3 = strOptString;
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        t3 t3Var = t3.f4887a;
        t2 t2Var = new t2(9, this, str);
        Iterator it2 = wf.m.g0(i4, arrayList).iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            try {
                iIntValue = ((Number) t2Var.invoke((String) it2.next())).intValue();
            } catch (Exception e10) {
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
                iIntValue = -1;
            }
            if ((200 > iIntValue || iIntValue >= 300) && iIntValue != 404) {
                i11++;
            } else {
                i10++;
            }
        }
        return new p3(Math.min(i4, arrayList.size()), i10, i11);
    }

    public final void d(String str, String str2, String str3, String str4, final File file) {
        RequestBody.Companion companion = RequestBody.f29026a;
        String string = new JSONObject().put(MediationMetaData.KEY_NAME, str3).put("parents", new JSONArray().put(str2)).put("appProperties", new JSONObject().put("mchostServer", str4)).toString();
        m.e(string, "toString(...)");
        MediaType.f28972c.getClass();
        MediaType mediaTypeA = MediaType.Companion.a("application/json; charset=UTF-8");
        companion.getClass();
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaTypeA);
        Request.Builder builder = new Request.Builder();
        builder.g("https://www.googleapis.com/upload/drive/v3/files?uploadType=resumable");
        builder.d("Authorization", "Bearer " + str);
        builder.d("X-Upload-Content-Type", "application/zip");
        builder.f(requestBody$Companion$toRequestBody$2B);
        Request requestA = builder.a();
        OkHttpClient okHttpClient = this.f18726a;
        Response responseA = okHttpClient.b(requestA).a();
        try {
            if (!responseA.I()) {
                throw new IllegalStateException(("Drive session " + responseA.f29035d).toString());
            }
            String strK = Response.k("Location", responseA);
            if (strK == null) {
                throw new IllegalStateException("Required value was null.");
            }
            responseA.close();
            Request.Builder builder2 = new Request.Builder();
            builder2.g(strK);
            builder2.d("Authorization", "Bearer " + str);
            final MediaType mediaTypeA2 = MediaType.Companion.a("application/zip");
            builder2.e("PUT", new RequestBody() { // from class: okhttp3.RequestBody$Companion$asRequestBody$1
                @Override // okhttp3.RequestBody
                public final long a() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                public final MediaType b() {
                    return mediaTypeA2;
                }

                @Override // okhttp3.RequestBody
                public final void d(a0 a0Var) throws IOException {
                    d dVarI = ph.b.i(file);
                    while (dVarI.y(8192L, a0Var.f29964b) != -1) {
                        try {
                            a0Var.k();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                a.e(dVarI, th2);
                                throw th3;
                            }
                        }
                    }
                    dVarI.close();
                }
            });
            Response responseA2 = okHttpClient.b(builder2.a()).a();
            try {
                if (responseA2.I()) {
                    responseA2.close();
                } else {
                    throw new IllegalStateException(("Drive upload " + responseA2.f29035d).toString());
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    a.e(responseA2, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                a.e(responseA, th4);
                throw th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(c cVar) throws Exception {
        u3 u3Var;
        Context context;
        String str;
        File file;
        e eVar;
        String strE;
        p8.a aVar;
        String str2;
        Object rVar;
        String str3;
        p3 p3VarC;
        if (cVar instanceof u3) {
            u3Var = (u3) cVar;
            int i4 = u3Var.f4976f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u3Var.f4976f = i4 - Integer.MIN_VALUE;
            } else {
                u3Var = new u3(this, (cg.c) cVar);
            }
        } else {
            u3Var = new u3(this, (cg.c) cVar);
        }
        Object objD = u3Var.f4974d;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = u3Var.f4976f;
        String str4 = "";
        if (i10 == 0) {
            n5.y(objD);
            Context applicationContext = getApplicationContext();
            m.e(applicationContext, "getApplicationContext(...)");
            t3 t3Var = t3.f4887a;
            if (!t3.c(applicationContext)) {
                Log.i("McHostDrive", "Skipped: Drive backup is off");
                return t.a();
            }
            String strB = getInputData().b("id");
            if (strB == null) {
                s sVarA = t.a();
                Log.w("McHostDrive", "Skipped: no server in the request");
                return sVarA;
            }
            String strB2 = getInputData().b("dir");
            if (strB2 == null) {
                s sVarA2 = t.a();
                Log.w("McHostDrive", "Skipped: no backup in the request");
                return sVarA2;
            }
            File file2 = new File(strB2);
            if (!file2.isDirectory()) {
                Log.w("McHostDrive", "Skipped: the backup is no longer on the phone");
                return t.a();
            }
            try {
                Task taskD = r.j(applicationContext).d(t3.g());
                m.e(taskD, "authorize(...)");
                u3Var.f4971a = applicationContext;
                u3Var.f4972b = strB;
                u3Var.f4973c = file2;
                u3Var.f4976f = 1;
                objD = r.d(taskD, u3Var);
                if (objD == aVar2) {
                    return aVar2;
                }
                context = applicationContext;
                str = strB;
                file = file2;
            } catch (Exception e10) {
                e = e10;
                context = applicationContext;
                str = strB;
                file = file2;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                if (e instanceof e) {
                    eVar = (e) e;
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    strE = "";
                } else {
                    strE = "";
                }
                Log.w("McHostDrive", "Not uploaded: Google sign-in failed (" + e.getClass().getSimpleName() + strE + ')');
                aVar = null;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = u3Var.f4973c;
            str = u3Var.f4972b;
            context = u3Var.f4971a;
            try {
                n5.y(objD);
            } catch (Exception e11) {
                e = e11;
                if (!(e instanceof CancellationException)) {
                    throw e;
                }
                if (e instanceof e) {
                    eVar = (e) e;
                } else {
                    eVar = null;
                }
                if (eVar != null || (strE = l.c.e(eVar.getStatusCode(), " ")) == null) {
                    strE = "";
                }
                Log.w("McHostDrive", "Not uploaded: Google sign-in failed (" + e.getClass().getSimpleName() + strE + ')');
                aVar = null;
            }
        }
        aVar = (p8.a) objD;
        Context context2 = context;
        String str5 = str;
        if (aVar != null && aVar.f29779f != null) {
            Log.w("McHostDrive", "Not uploaded: Drive access must be allowed again in the server settings");
        }
        if (aVar != null) {
            p8.a aVar3 = aVar.f29779f != null ? null : aVar;
            if (aVar3 != null && (str2 = aVar3.f29775b) != null) {
                File cacheDir = context2.getCacheDir();
                StringBuilder sb2 = new StringBuilder("drive-");
                sb2.append(k.T0(12, str5));
                char c10 = '-';
                sb2.append('-');
                sb2.append(System.nanoTime());
                sb2.append(".zip");
                File file3 = new File(cacheDir, sb2.toString());
                try {
                    try {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            try {
                                cf.d.q(file, fileOutputStream, new w0(8));
                                fileOutputStream.close();
                                File file4 = file;
                                String strA = a(str2);
                                StringBuilder sb3 = new StringBuilder();
                                t3 t3Var2 = t3.f4887a;
                                sb3.append(t3.i(getInputData().b(MediationMetaData.KEY_NAME)));
                                sb3.append('-');
                                sb3.append(file4.getName());
                                sb3.append(".zip");
                                c10 = 0;
                                try {
                                    d(str2, strA, sb3.toString(), str5, file3);
                                    context2.getSharedPreferences("drive_backup", 0).edit().putLong("last", System.currentTimeMillis()).apply();
                                    i inputData = getInputData();
                                    Object obj = Boolean.FALSE;
                                    Object obj2 = inputData.f31462a.get("premium");
                                    if (obj2 instanceof Boolean) {
                                        obj = obj2;
                                    }
                                    try {
                                        p3VarC = c(str2, ((Boolean) obj).booleanValue() ? 10 : 3, str5);
                                        str3 = "McHostDrive";
                                    } catch (Exception e12) {
                                        if (e12 instanceof CancellationException) {
                                            throw e12;
                                        }
                                        str3 = "McHostDrive";
                                        Log.w(str3, "Older copies not checked: " + ji.a(e12));
                                        p3VarC = null;
                                    }
                                    StringBuilder sb4 = new StringBuilder("Uploaded ");
                                    sb4.append(file3.length());
                                    sb4.append(" bytes");
                                    if (p3VarC != null) {
                                        String str6 = " · kept " + p3VarC.f4555a + ", removed " + p3VarC.f4556b + ", failed " + p3VarC.f4557c;
                                        if (str6 != null) {
                                            str4 = str6;
                                        }
                                    }
                                    sb4.append(str4);
                                    Log.i(str3, sb4.toString());
                                    rVar = t.a();
                                } catch (Exception e13) {
                                    e = e13;
                                    str2 = "McHostDrive";
                                    if (e instanceof CancellationException) {
                                        throw e;
                                    }
                                    char c11 = getRunAttemptCount() < 3 ? (char) 1 : c10;
                                    StringBuilder sb5 = new StringBuilder("Upload failed (attempt ");
                                    sb5.append(getRunAttemptCount() + 1);
                                    sb5.append("): ");
                                    sb5.append(ji.a(e));
                                    sb5.append(c11 != 0 ? "; retrying later" : "; giving up");
                                    Log.w(str2, sb5.toString());
                                    rVar = c11 != 0 ? new r5.r() : t.a();
                                }
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    a.e(fileOutputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        str2 = "McHostDrive";
                        c10 = 0;
                    }
                    file3.delete();
                    return rVar;
                } catch (Throwable th4) {
                    file3.delete();
                    throw th4;
                }
            }
        }
        s sVarA3 = t.a();
        if (aVar != null && aVar.f29779f == null) {
            Log.w("McHostDrive", "Not uploaded: no access token");
        }
        return sVarA3;
    }
}
