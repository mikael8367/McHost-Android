package pc;

import a6.j;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.YuvImage;
import android.util.Log;
import android.util.LongSparseArray;
import cf.n5;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.sb;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.unity3d.ads.adplayer.g;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.di.k;
import gf.l2;
import gf.y0;
import id.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import org.json.JSONObject;
import qf.d5;
import se.v;
import sg.r;
import t1.b0;
import t1.e0;
import vf.h;
import wc.l;
import wc.o0;
import wc.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29915c;

    public /* synthetic */ b(int i4, Object obj, Object obj2) {
        this.f29913a = i4;
        this.f29914b = obj;
        this.f29915c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objI;
        String absolutePath;
        int i4 = 3;
        int i10 = 0;
        switch (this.f29913a) {
            case 0:
                ((AppStartTrace) this.f29914b).f18371b.c((r0) ((o0) this.f29915c).build(), l.FOREGROUND_BACKGROUND);
                return;
            case 1:
                x xVar = (x) this.f29914b;
                d5 d5Var = (d5) this.f29915c;
                if (xVar.f26132a) {
                    return;
                }
                d5Var.f30595d.invoke("Ad closed before the end.");
                return;
            case 2:
                ServerSocket serverSocket = (ServerSocket) this.f29914b;
                rf.d dVar = (rf.d) this.f29915c;
                while (!serverSocket.isClosed()) {
                    try {
                        ((ExecutorService) dVar.f31591d).execute(new b(i4, dVar, serverSocket.accept()));
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 3:
                rf.d dVar2 = (rf.d) this.f29914b;
                Socket socket = (Socket) this.f29915c;
                m.c(socket);
                try {
                    try {
                        socket.setSoTimeout(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION);
                        InetAddress inetAddress = socket.getInetAddress();
                        OutputStream outputStream = socket.getOutputStream();
                        if (inetAddress.isSiteLocalAddress() || inetAddress.isLoopbackAddress()) {
                            InputStream inputStream = socket.getInputStream();
                            m.e(inputStream, "getInputStream(...)");
                            rf.b bVarP = f9.f.p(inputStream);
                            if (bVarP != null) {
                                String str = bVarP.f31585b;
                                String str2 = bVarP.f31584a;
                                String str3 = bVarP.f31587d;
                                Pattern patternCompile = Pattern.compile("(\\d{1,3}\\.){3}\\d{1,3}(:\\d{1,5})?");
                                m.e(patternCompile, "compile(...)");
                                if (patternCompile.matcher(str3).matches()) {
                                    if (m.a(str2, "GET") && str.equals("/")) {
                                        byte[] bytes = ((String) ((k) dVar2.f31589b).invoke()).getBytes(sg.a.f32172a);
                                        m.e(bytes, "getBytes(...)");
                                        outputStream.write(f9.f.q(200, "text/html; charset=utf-8", bytes));
                                    } else if (m.a(str2, "POST") && r.Y(str, "/api/", false)) {
                                        try {
                                            objI = new JSONObject(bVarP.f31586c);
                                        } catch (Throwable th2) {
                                            objI = n5.i(th2);
                                        }
                                        JSONObject jSONObject = (JSONObject) (objI instanceof h ? null : objI);
                                        if (jSONObject != null) {
                                            sb sbVar = (sb) dVar2.f31592e;
                                            String hostAddress = inetAddress.getHostAddress();
                                            if (hostAddress == null) {
                                                hostAddress = "";
                                            }
                                            String strOptString = jSONObject.optString("code");
                                            m.e(strOptString, "optString(...)");
                                            String str4 = ((g) dVar2.f31588a).f18807b;
                                            Set set = l2.Q1;
                                            if (sbVar.a(hostAddress, strOptString, str4)) {
                                                JSONObject jSONObject2 = (JSONObject) ((y0) dVar2.f31590c).invoke(sg.k.B0(bVarP.f31585b, "/api/"), jSONObject);
                                                if (jSONObject2 != null) {
                                                    rf.d.b(outputStream, 200, jSONObject2);
                                                } else {
                                                    JSONObject jSONObjectPut = new JSONObject().put("error", "unknown");
                                                    m.e(jSONObjectPut, "put(...)");
                                                    rf.d.b(outputStream, 404, jSONObjectPut);
                                                }
                                            } else {
                                                JSONObject jSONObjectPut2 = new JSONObject().put("error", "code");
                                                m.e(jSONObjectPut2, "put(...)");
                                                rf.d.b(outputStream, 403, jSONObjectPut2);
                                            }
                                        } else {
                                            JSONObject jSONObjectPut3 = new JSONObject().put("error", "code");
                                            m.e(jSONObjectPut3, "put(...)");
                                            rf.d.b(outputStream, 403, jSONObjectPut3);
                                        }
                                    } else {
                                        JSONObject jSONObjectPut4 = new JSONObject().put("error", "unknown");
                                        m.e(jSONObjectPut4, "put(...)");
                                        rf.d.b(outputStream, 404, jSONObjectPut4);
                                    }
                                    outputStream.flush();
                                } else {
                                    JSONObject jSONObjectPut5 = new JSONObject().put("error", "host");
                                    m.e(jSONObjectPut5, "put(...)");
                                    rf.d.b(outputStream, 403, jSONObjectPut5);
                                }
                                break;
                            }
                        } else {
                            JSONObject jSONObjectPut6 = new JSONObject().put("error", "lan");
                            m.e(jSONObjectPut6, "put(...)");
                            rf.d.b(outputStream, 403, jSONObjectPut6);
                        }
                        socket.close();
                        return;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(socket, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    n5.i(th5);
                    return;
                }
            case 4:
                s5.c cVar = (s5.c) this.f29914b;
                j jVar = (j) this.f29915c;
                synchronized (cVar.f31995k) {
                    try {
                        ArrayList arrayList = cVar.j;
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList.get(i11);
                            i11++;
                            ((s5.a) obj).d(jVar, false);
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                return;
            case 5:
                n6.d dVar3 = (n6.d) this.f29914b;
                se.a aVar = (se.a) this.f29915c;
                id.m mVar = aVar.f32111a;
                se.j jVar2 = (se.j) dVar3.f28400a;
                CaptureActivity captureActivity = jVar2.f32130a;
                if (jVar2.f32133d) {
                    v vVar = aVar.f32112b;
                    od.c cVar2 = vVar.f32163a;
                    int i12 = vVar.f32165c;
                    Rect rect = new Rect(0, 0, cVar2.f28610a, cVar2.f28612c);
                    YuvImage yuvImage = new YuvImage(cVar2.f28611b, vVar.f32164b, cVar2.f28610a, cVar2.f28612c, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    if (i12 != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(i12);
                        bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
                    }
                    try {
                        File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", captureActivity.getCacheDir());
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        absolutePath = fileCreateTempFile.getAbsolutePath();
                    } catch (IOException e10) {
                        Log.w("j", "Unable to create temporary file and store bitmap! " + e10);
                        absolutePath = null;
                    }
                    break;
                } else {
                    absolutePath = null;
                }
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.addFlags(524288);
                intent.putExtra("SCAN_RESULT", mVar.f23862a);
                intent.putExtra("SCAN_RESULT_FORMAT", mVar.f23865d.toString());
                byte[] bArr = mVar.f23863b;
                if (bArr != null && bArr.length > 0) {
                    intent.putExtra("SCAN_RESULT_BYTES", bArr);
                }
                Map map = mVar.f23866e;
                if (map != null) {
                    n nVar = n.C;
                    if (map.containsKey(nVar)) {
                        intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", map.get(nVar).toString());
                    }
                    Number number = (Number) map.get(n.f23867a);
                    if (number != null) {
                        intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
                    }
                    String str5 = (String) map.get(n.f23869c);
                    if (str5 != null) {
                        intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str5);
                    }
                    Iterable iterable = (Iterable) map.get(n.f23868b);
                    if (iterable != null) {
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i10, (byte[]) it.next());
                            i10++;
                        }
                    }
                }
                if (absolutePath != null) {
                    intent.putExtra("SCAN_RESULT_IMAGE_PATH", absolutePath);
                }
                captureActivity.setResult(-1, intent);
                jVar2.a();
                return;
            case 6:
                b0.a((e0) this.f29914b, (LongSparseArray) this.f29915c);
                return;
            case 7:
                ((s1.v) ((nr) this.f29914b).f10975c).j((s5.h) this.f29915c, 3);
                return;
            case 8:
                uc.f fVar = (uc.f) this.f29914b;
                uc.b bVar = (uc.b) this.f29915c;
                fVar.getClass();
                fVar.d(bVar.f33394a, bVar.f33395b);
                return;
            case 9:
                ((ug.m) this.f29914b).B((vg.d) this.f29915c);
                return;
            case 10:
                ((bi.b) this.f29914b).i((Typeface) this.f29915c);
                return;
            default:
                List list = (List) this.f29914b;
                y5.e eVar = (y5.e) this.f29915c;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((x5.a) it2.next()).a(eVar.f36507e);
                }
                return;
        }
    }
}
