package zb;

import af.h0;
import android.util.Base64OutputStream;
import cf.n5;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import ue.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f37136b;

    public /* synthetic */ b(c cVar, int i4) {
        this.f37135a = i4;
        this.f37136b = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f37135a) {
            case 0:
                c cVar = this.f37136b;
                synchronized (cVar) {
                    try {
                        h hVar = (h) cVar.f37137a.get();
                        ArrayList arrayListA = hVar.a();
                        synchronized (hVar) {
                            hVar.f37150a.a(new u(hVar, 7));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i4 = 0; i4 < arrayListA.size(); i4++) {
                            a aVar = (a) arrayListA.get(i4);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", aVar.f37133a);
                            jSONObject.put("dates", new JSONArray((Collection) aVar.f37134b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th2) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return string;
            default:
                c cVar2 = this.f37136b;
                synchronized (cVar2) {
                    h hVar2 = (h) cVar2.f37137a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strA = ((xc.b) cVar2.f37139c.get()).a();
                    synchronized (hVar2) {
                        hVar2.f37150a.a(new h0(hVar2, h.b(jCurrentTimeMillis), strA, n5.x(strA)));
                    }
                }
                return null;
        }
    }
}
