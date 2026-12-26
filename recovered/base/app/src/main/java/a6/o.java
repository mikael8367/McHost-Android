package a6;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import bf.x0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import dd.o0;
import dd.p0;
import g2.b0;
import g2.d0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kb.g0;
import kb.i1;
import kb.j0;
import kb.k1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements bc.a, bb.e, g.b, a7.g, OnFailureListener, a7.e, e1.h, d0, Continuation, yb.a, k7.g, lb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f201a;

    public /* synthetic */ o(int i4) {
        this.f201a = i4;
    }

    @Override // g2.d0
    public b0 a(a2.g gVar) {
        return new b0(gVar, g2.n.f21858a);
    }

    @Override // a7.e, k7.g
    public Object apply(Object obj) {
        switch (this.f201a) {
            case 10:
                String strE = p0.f19663b.e((o0) obj);
                kotlin.jvm.internal.m.e(strE, "encode(...)");
                dd.n nVar = dd.n.SESSION_START;
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = strE.getBytes(sg.a.f32172a);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                return bytes;
            case 24:
                jc.e eVar = (jc.e) obj;
                x0 x0Var = ic.r.f23803a;
                x0Var.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    x0Var.m(eVar, byteArrayOutputStream);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
            default:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        ze.f fVarA = d7.i.a();
                        fVarA.x(cursorRawQuery.getString(1));
                        fVarA.f37298d = n7.a.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        fVarA.f37297c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(fVarA.b());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
        }
    }

    @Override // lb.b
    public Object c(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        switch (this.f201a) {
            case 27:
                jsonReader.beginObject();
                String strNextString2 = null;
                String strNextString3 = null;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "libraryName":
                            strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                throw new NullPointerException("Null libraryName");
                            }
                            break;
                            break;
                        case "arch":
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                throw new NullPointerException("Null arch");
                            }
                            break;
                            break;
                        case "buildId":
                            strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null buildId");
                            }
                            break;
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (strNextString != null && strNextString2 != null && strNextString3 != null) {
                    return new g0(strNextString, strNextString2, strNextString3);
                }
                StringBuilder sb2 = new StringBuilder();
                if (strNextString == null) {
                    sb2.append(" arch");
                }
                if (strNextString2 == null) {
                    sb2.append(" libraryName");
                }
                if (strNextString3 == null) {
                    sb2.append(" buildId");
                }
                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
            case 28:
                jsonReader.beginObject();
                byte[] bArrDecode = null;
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("filename")) {
                        String strNextString4 = jsonReader.nextString();
                        if (strNextString4 == null) {
                            throw new NullPointerException("Null filename");
                        }
                        strNextString = strNextString4;
                    } else if (strNextName2.equals("contents")) {
                        bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            throw new NullPointerException("Null contents");
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (strNextString != null && bArrDecode != null) {
                    return new j0(strNextString, bArrDecode);
                }
                StringBuilder sb3 = new StringBuilder();
                if (strNextString == null) {
                    sb3.append(" filename");
                }
                if (bArrDecode == null) {
                    sb3.append(" contents");
                }
                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb3));
            default:
                i1 i1Var = new i1();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName3 = jsonReader.nextName();
                    strNextName3.getClass();
                    switch (strNextName3) {
                        case "parameterKey":
                            String strNextString5 = jsonReader.nextString();
                            if (strNextString5 == null) {
                                throw new NullPointerException("Null parameterKey");
                            }
                            i1Var.f25674b = strNextString5;
                            break;
                            break;
                        case "templateVersion":
                            i1Var.f25676d = jsonReader.nextLong();
                            i1Var.f25677e = (byte) (i1Var.f25677e | 1);
                            break;
                        case "rolloutVariant":
                            jsonReader.beginObject();
                            String strNextString6 = null;
                            String strNextString7 = null;
                            while (jsonReader.hasNext()) {
                                String strNextName4 = jsonReader.nextName();
                                strNextName4.getClass();
                                if (strNextName4.equals("variantId")) {
                                    strNextString7 = jsonReader.nextString();
                                    if (strNextString7 == null) {
                                        throw new NullPointerException("Null variantId");
                                    }
                                } else if (strNextName4.equals("rolloutId")) {
                                    strNextString6 = jsonReader.nextString();
                                    if (strNextString6 == null) {
                                        throw new NullPointerException("Null rolloutId");
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (strNextString6 != null && strNextString7 != null) {
                                i1Var.f25673a = new k1(strNextString6, strNextString7);
                                break;
                            } else {
                                StringBuilder sb4 = new StringBuilder();
                                if (strNextString6 == null) {
                                    sb4.append(" rolloutId");
                                }
                                if (strNextString7 == null) {
                                    sb4.append(" variantId");
                                }
                                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb4));
                            }
                            break;
                        case "parameterValue":
                            String strNextString8 = jsonReader.nextString();
                            if (strNextString8 == null) {
                                throw new NullPointerException("Null parameterValue");
                            }
                            i1Var.f25675c = strNextString8;
                            break;
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return i1Var.a();
        }
    }

    @Override // e1.h
    public double d(double d10) {
        double d11;
        switch (this.f201a) {
            case 14:
                double dPow = d10 < 0.0d ? -d10 : d10;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d11 = 0.9478672985781991d;
                } else {
                    d11 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d11, d10);
            case 15:
                double d12 = d10 < 0.0d ? -d10 : d10;
                return Math.copySign(d12 >= 0.04045d ? Math.pow((0.9478672985781991d * d12) + 0.05213270142180095d, 2.4d) : d12 * 0.07739938080495357d, d10);
            default:
                return d10;
        }
    }

    @Override // bb.e
    public Object h(v7.n nVar) {
        switch (this.f201a) {
            case 2:
                return (ScheduledExecutorService) ExecutorsRegistrar.f18345a.get();
            case 3:
                return (ScheduledExecutorService) ExecutorsRegistrar.f18347c.get();
            case 4:
                return (ScheduledExecutorService) ExecutorsRegistrar.f18346b.get();
            case 5:
                bb.p pVar = ExecutorsRegistrar.f18345a;
                return cb.l.f3122a;
            case 6:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(nVar);
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                return FirebasePerfRegistrar.providesFirebasePerformance(nVar);
            case 12:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(nVar);
            case 13:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(nVar);
        }
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        FullScreenWebViewDisplay.startForResult$lambda$12((g.a) obj);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean z2;
        int i4;
        switch (this.f201a) {
            case 20:
                if (task.isSuccessful()) {
                    hb.a aVar = (hb.a) task.getResult();
                    eb.d dVar = eb.d.f20844a;
                    dVar.b("Crashlytics report successfully enqueued to DataTransport: " + aVar.f23250b);
                    File file = aVar.f23251c;
                    z2 = true;
                    if (file.delete()) {
                        dVar.b("Deleted report file: " + file.getPath());
                    } else {
                        dVar.f("Crashlytics could not delete report file: " + file.getPath(), null);
                    }
                } else {
                    Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 21:
                i4 = 403;
                break;
            default:
                i4 = -1;
                break;
        }
        return Integer.valueOf(i4);
    }

    public /* synthetic */ o(Object obj, int i4) {
        this.f201a = i4;
    }

    @Override // a7.g
    public void b(Exception exc) {
    }

    @Override // bc.a
    public void e(bc.b bVar) {
    }
}
