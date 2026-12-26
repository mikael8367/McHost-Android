package lb;

import a7.e;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import bb.u;
import com.google.android.gms.internal.ads.qy0;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.mcdroid.MainActivity;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Set;
import kb.a1;
import kb.u2;
import kb.x0;
import p7.n;
import wc.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements b, e, ja.a, bb.e, g.b, n, SuccessContinuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26603a;

    public /* synthetic */ a(int i4) {
        this.f26603a = i4;
    }

    @Override // p7.n
    public void a(qy0 qy0Var) {
        Log.d("MChostAds", "banner_paid micros=" + qy0Var.f12195b + " currency=" + qy0Var.f12194a);
    }

    @Override // a7.e, k7.g
    public Object apply(Object obj) {
        switch (this.f26603a) {
            case 3:
                ob.a.f28580b.getClass();
                return c.f26604a.e((u2) obj).getBytes(Charset.forName("UTF-8"));
            default:
                return ((f0) obj).toByteArray();
        }
    }

    @Override // ja.a
    public void b(ja.c cVar) {
        Log.w("MChostAds", "consent_prefetch_error code=" + cVar.f24908a);
    }

    @Override // lb.b
    public Object c(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        int i4 = 2;
        switch (this.f26603a) {
            case 0:
                jsonReader.beginObject();
                List listD = null;
                byte b10 = 0;
                int iNextInt = 0;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "frames":
                            listD = c.d(jsonReader, new a(i4));
                            if (listD == null) {
                                throw new NullPointerException("Null frames");
                            }
                            continue;
                            break;
                            break;
                        case "name":
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                throw new NullPointerException("Null name");
                            }
                            break;
                        case "importance":
                            iNextInt = jsonReader.nextInt();
                            b10 = (byte) (b10 | 1);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (b10 == 1 && strNextString != null && listD != null) {
                    return new a1(strNextString, iNextInt, listD);
                }
                StringBuilder sb2 = new StringBuilder();
                if (strNextString == null) {
                    sb2.append(" name");
                }
                if ((b10 & 1) == 0) {
                    sb2.append(" importance");
                }
                if (listD == null) {
                    sb2.append(" frames");
                }
                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
            case 1:
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                byte b11 = 0;
                long jNextLong = 0;
                long jNextLong2 = 0;
                while (true) {
                    if (!jsonReader.hasNext()) {
                        jsonReader.endObject();
                        if (b11 == 3 && str != null) {
                            return new x0(jNextLong, jNextLong2, str, str2);
                        }
                        StringBuilder sb3 = new StringBuilder();
                        if ((b11 & 1) == 0) {
                            sb3.append(" baseAddress");
                        }
                        if ((b11 & 2) == 0) {
                            sb3.append(" size");
                        }
                        if (str == null) {
                            sb3.append(" name");
                        }
                        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb3));
                    }
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "name":
                            String strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                throw new NullPointerException("Null name");
                            }
                            str = strNextString2;
                            break;
                            break;
                        case "size":
                            b11 = (byte) (b11 | 2);
                            jNextLong2 = jsonReader.nextLong();
                            break;
                        case "uuid":
                            str2 = new String(Base64.decode(jsonReader.nextString(), 2), u2.f25857a);
                            break;
                        case "baseAddress":
                            b11 = (byte) (b11 | 1);
                            jNextLong = jsonReader.nextLong();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                break;
            default:
                return c.a(jsonReader);
        }
    }

    @Override // bb.e
    public Object h(v7.n nVar) {
        switch (this.f26603a) {
            case 9:
                return TransportRegistrar.lambda$getComponents$0(nVar);
            case 10:
                return TransportRegistrar.lambda$getComponents$1(nVar);
            case 11:
                return TransportRegistrar.lambda$getComponents$2(nVar);
            case 12:
            default:
                Set setE = nVar.e(u.a(xc.a.class));
                xc.c cVar = xc.c.f35908c;
                if (cVar == null) {
                    synchronized (xc.c.class) {
                        try {
                            cVar = xc.c.f35908c;
                            if (cVar == null) {
                                cVar = new xc.c(0);
                                xc.c.f35908c = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return new xc.b(setE, cVar);
            case 13:
                return AbtRegistrar.lambda$getComponents$0(nVar);
        }
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        ((Boolean) obj).booleanValue();
        int i4 = MainActivity.F;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return Tasks.forResult(null);
    }
}
