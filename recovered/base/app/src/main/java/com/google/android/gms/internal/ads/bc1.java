package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bc1 implements g3, j51, f2, l2, r2, h7, p7, kc, kp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bc1 f6537b = new bc1(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bc1 f6538c = new bc1(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bc1 f6539d = new bc1(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final bc1 f6540e = new bc1(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final bc1 f6541f = new bc1(6);
    public static final bc1 C = new bc1(7);
    public static final /* synthetic */ bc1 D = new bc1(9);
    public static final /* synthetic */ bc1 E = new bc1(11);
    public static final /* synthetic */ bc1 F = new bc1(12);
    public static final /* synthetic */ bc1 G = new bc1(15);

    public /* synthetic */ bc1(int i4) {
        this.f6542a = i4;
    }

    public static bi.b j(hb hbVar, Map map) throws Throwable {
        String str = hbVar.f8602c;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(hbVar.e());
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int i4 = hbVar.H.f11887b;
        httpURLConnection.setConnectTimeout(i4);
        httpURLConnection.setReadTimeout(i4);
        boolean z2 = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        url.getProtocol();
        try {
            for (String str2 : map2.keySet()) {
                httpURLConnection.setRequestProperty(str2, (String) map2.get(str2));
            }
            if (hbVar.f8601b != 0) {
                httpURLConnection.setRequestMethod("POST");
                byte[] bArrF = hbVar.f();
                if (bArrF != null) {
                    httpURLConnection.setDoOutput(true);
                    if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
                        httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(bArrF);
                    dataOutputStream.close();
                }
            } else {
                httpURLConnection.setRequestMethod("GET");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if ((responseCode >= 100 && responseCode < 200) || responseCode == 204 || responseCode == 304) {
                bi.b bVar = new bi.b(responseCode, p(httpURLConnection.getHeaderFields()), -1, (cf.qf) null);
                httpURLConnection.disconnect();
                return bVar;
            }
            try {
                return new bi.b(responseCode, p(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new cf.qf(httpURLConnection));
            } catch (Throwable th2) {
                th = th2;
                z2 = true;
                if (!z2) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static ld k(final long j) {
        return ld.f(new fd() { // from class: com.google.android.gms.internal.ads.oc
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                try {
                    ((hd) obj).f8613a.d(ld.b(j));
                    return Optional.empty();
                } catch (cd unused) {
                    return Optional.of(ec.f7611b);
                }
            }
        });
    }

    public static final lj l(Context context, jj jjVar) {
        b1.p pVar = new b1.p(context, 3);
        lj ljVar = new lj(pVar);
        zq0 zq0Var = new zq0(6, pVar, jjVar, ljVar, false);
        zu zuVar = new zu((Object) pVar, (Object) ljVar, false);
        synchronized (pVar.f1848c) {
            ij ijVar = new ij(context, u7.k.C.f33325t.n(), zq0Var, zuVar, 0);
            pVar.f1847b = ijVar;
            ijVar.c();
        }
        return ljVar;
    }

    public static final void m(com.google.android.gms.internal.consent_sdk.d dVar, hx hxVar) {
        File externalStorageDirectory;
        Context context = (Context) hxVar.f8823d;
        String str = (String) hxVar.f8824e;
        if (context == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
        String str2 = (String) hxVar.f8821b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) hxVar.f8822c;
        dVar.f15911e = context;
        dVar.f15912f = str;
        dVar.f15910d = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        dVar.f15914h = atomicBoolean;
        atomicBoolean.set(((Boolean) ym.f15331c.o()).booleanValue());
        if (((AtomicBoolean) dVar.f15914h).get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            dVar.f15915i = new File(new File(externalStorageDirectory, "sdk_csi_data.txt").getPath());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((LinkedHashMap) dVar.f15908b).put((String) entry.getKey(), (String) entry.getValue());
        }
        ky.f9963a.execute(new g(dVar, 13));
        HashMap map = (HashMap) dVar.f15909c;
        zl zlVar = zl.f15699c;
        map.put(HandleInvocationsFromAdViewer.KEY_ACTION, zlVar);
        map.put("ad_format", zlVar);
        map.put("e", zl.f15700d);
    }

    public static final SharedPreferences o(Context context) {
        try {
            return context.getSharedPreferences("google_ads_flags", 0);
        } catch (IllegalStateException e10) {
            a8.m.g("", e10);
            return null;
        }
    }

    public static ArrayList p(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new bb((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public static void q(long j, ry0 ry0Var, boolean z2) throws IOException {
        long[] jArr = {2000490107, 1476547902, 1834034217, 268849430, 1839467528, 4368198174L, 449620248, 1652701270, 1629190168};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        long j18 = (((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15) + j16;
        long j19 = j17 % 1629190168;
        long j20 = z2 ? (j + j) ^ (j >> 63) : j;
        int i4 = 1;
        while (true) {
            long j21 = j18 ^ j19;
            long j22 = j20 >>> 7;
            boolean z8 = j22 != 0 || i4 < 0;
            int i10 = (int) (j20 & j21);
            if (z8) {
                i10 = ((i10 | 128) << 24) >> 24;
            }
            ((ByteArrayOutputStream) ry0Var.f12567b).write((byte) i10);
            if (!z8) {
                return;
            }
            i4++;
            j20 = j22;
        }
    }

    public static boolean s(int i4, androidx.datastore.preferences.protobuf.k kVar, Object obj) throws qp1 {
        uo1 uo1Var = (uo1) kVar.f1326e;
        int i10 = kVar.f1323b;
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            kVar.j0(0);
            ((qq1) obj).d(i11 << 3, Long.valueOf(uo1Var.K()));
            return true;
        }
        if (i12 == 1) {
            kVar.j0(1);
            ((qq1) obj).d((i11 << 3) | 1, Long.valueOf(uo1Var.N()));
            return true;
        }
        if (i12 == 2) {
            ((qq1) obj).d((i11 << 3) | 2, kVar.W0());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                if (i4 != 0) {
                    return false;
                }
                throw new qp1("Protocol message end-group tag did not match expected tag.");
            }
            if (i12 != 5) {
                throw new pp1();
            }
            kVar.j0(5);
            ((qq1) obj).d(5 | (i11 << 3), Integer.valueOf(uo1Var.O()));
            return true;
        }
        qq1 qq1VarA = qq1.a();
        int i13 = i11 << 3;
        int i14 = i4 + 1;
        if (i14 >= 100) {
            throw new qp1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (kVar.z0() != Integer.MAX_VALUE && s(i14, kVar, qq1VarA)) {
        }
        if ((i13 | 4) != kVar.f1323b) {
            throw new qp1("Protocol message end-group tag did not match expected tag.");
        }
        if (qq1VarA.f12153e) {
            qq1VarA.f12153e = false;
        }
        ((qq1) obj).d(i13 | 3, qq1VarA);
        return true;
    }

    public static final qq1 t(Object obj) {
        fp1 fp1Var = (fp1) obj;
        qq1 qq1Var = fp1Var.zzt;
        if (qq1Var != qq1.f12148f) {
            return qq1Var;
        }
        qq1 qq1VarA = qq1.a();
        fp1Var.zzt = qq1VarA;
        return qq1VarA;
    }

    public static final void v(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                webView.evaluateJavascript(str, null);
            } catch (IllegalStateException unused) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
                sb2.append("javascript: ");
                sb2.append(str);
                webView.loadUrl(sb2.toString());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void A(c3 c3Var) {
        switch (this.f6542a) {
            case 13:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.r2
    public l3 b(int i4, int i10) {
        switch (this.f6542a) {
            case 13:
                throw new UnsupportedOperationException();
            default:
                return new n2();
        }
    }

    @Override // com.google.android.gms.internal.ads.h7
    public long c(q2 q2Var) {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.kc
    public rc e(rc rcVar, int i4, int i10) {
        byte[] bArr;
        int length;
        byte[] bArr2;
        if (i4 < 0 || i4 > i10 || i10 > (length = (bArr = rcVar.f12374a).length) || i4 > i10 || i10 > length) {
            throw new IndexOutOfBoundsException();
        }
        int i11 = i10 - i4;
        if (i11 == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[i11];
            System.arraycopy(bArr, i4, bArr3, 0, i11);
            bArr2 = bArr3;
        }
        return new rc(bArr2);
    }

    @Override // com.google.android.gms.internal.ads.p7
    public boolean f(jy1 jy1Var) {
        switch (this.f6542a) {
            case 17:
                String str = jy1Var.f9560o;
                return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r4.equals("application/vobsub") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        if (r4.equals("application/x-quicktime-tx3g") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        if (r4.equals("application/x-mp4-vtt") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        if (r4.equals("application/pgs") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0064, code lost:
    
        if (r4.equals("application/dvbsubs") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0067, code lost:
    
        return 2;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.p7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int g(com.google.android.gms.internal.ads.jy1 r4) {
        /*
            r3 = this;
            int r0 = r3.f6542a
            switch(r0) {
                case 17: goto L7;
                default: goto L5;
            }
        L5:
            r4 = 1
            return r4
        L7:
            java.lang.String r4 = r4.f9560o
            if (r4 == 0) goto L68
            int r0 = r4.hashCode()
            r1 = 1
            r2 = 2
            switch(r0) {
                case -1351681404: goto L5e;
                case -1248334819: goto L55;
                case -1026075066: goto L4c;
                case -1004728940: goto L43;
                case 691401887: goto L3a;
                case 822864842: goto L31;
                case 1157994102: goto L27;
                case 1668750253: goto L1e;
                case 1693976202: goto L15;
                default: goto L14;
            }
        L14:
            goto L68
        L15:
            java.lang.String r0 = "application/ttml+xml"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L67
        L1e:
            java.lang.String r0 = "application/x-subrip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L67
        L27:
            java.lang.String r0 = "application/vobsub"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
        L2f:
            r1 = r2
            goto L67
        L31:
            java.lang.String r0 = "text/x-ssa"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L67
        L3a:
            java.lang.String r0 = "application/x-quicktime-tx3g"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L2f
        L43:
            java.lang.String r0 = "text/vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L67
        L4c:
            java.lang.String r0 = "application/x-mp4-vtt"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L2f
        L55:
            java.lang.String r0 = "application/pgs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L2f
        L5e:
            java.lang.String r0 = "application/dvbsubs"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L68
            goto L2f
        L67:
            return r1
        L68:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unsupported MIME type: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bc1.g(com.google.android.gms.internal.ads.jy1):int");
    }

    @Override // com.google.android.gms.internal.ads.kc
    public byte h(rc rcVar, int i4) {
        return rcVar.b(i4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.p7
    public q7 i(jy1 jy1Var) {
        q7 o8Var;
        switch (this.f6542a) {
            case 17:
                String str = jy1Var.f9560o;
                List list = jy1Var.f9563r;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1351681404:
                            if (str.equals("application/dvbsubs")) {
                                y7 y7Var = new y7();
                                bn0 bn0Var = new bn0((byte[]) list.get(0));
                                int iL = bn0Var.L();
                                int iL2 = bn0Var.L();
                                Paint paint = new Paint();
                                y7Var.f14784a = paint;
                                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                                paint.setPathEffect(null);
                                Paint paint2 = new Paint();
                                y7Var.f14785b = paint2;
                                paint2.setStyle(Paint.Style.FILL);
                                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                                paint2.setPathEffect(null);
                                y7Var.f14786c = new Canvas();
                                int i4 = 719;
                                y7Var.f14787d = new t7(i4, 575, 0, i4, 0, 575);
                                y7Var.f14788e = new s7(0, new int[]{0, -1, -16777216, -8421505}, y7.g(), y7.j());
                                y7Var.f14789f = new sh.a(iL, iL2, 1);
                                o8Var = y7Var;
                                return o8Var;
                            }
                            break;
                        case -1248334819:
                            if (str.equals("application/pgs")) {
                                return new hx(3);
                            }
                            break;
                        case -1026075066:
                            if (str.equals("application/x-mp4-vtt")) {
                                return new dl0(5);
                            }
                            break;
                        case -1004728940:
                            if (str.equals("text/vtt")) {
                                return new oa0(16);
                            }
                            break;
                        case 691401887:
                            if (str.equals("application/x-quicktime-tx3g")) {
                                o8Var = new o8(list);
                                return o8Var;
                            }
                            break;
                        case 822864842:
                            if (str.equals("text/x-ssa")) {
                                o8Var = new a8(list);
                                return o8Var;
                            }
                            break;
                        case 1157994102:
                            if (str.equals("application/vobsub")) {
                                o8Var = new q8(list);
                                return o8Var;
                            }
                            break;
                        case 1668750253:
                            if (str.equals("application/x-subrip")) {
                                return new f8();
                            }
                            break;
                        case 1693976202:
                            if (str.equals("application/ttml+xml")) {
                                return new k8();
                            }
                            break;
                    }
                }
                throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(str)));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    public long n() {
        return SystemClock.elapsedRealtime();
    }

    public aq0 r(Looper looper, Handler.Callback callback) {
        return new aq0(new Handler(looper, callback));
    }

    public String toString() {
        switch (this.f6542a) {
            case 1:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    public void u(WebView webView, String str, Object... objArr) {
        if (webView != null) {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("if(window.omidBridge!==undefined){omidBridge.");
            sb2.append(str);
            sb2.append("(");
            for (Object obj : objArr) {
                if (obj == null) {
                    sb2.append("null");
                } else if (obj instanceof String) {
                    String string = obj.toString();
                    if (string.startsWith("{")) {
                        sb2.append(string);
                    } else {
                        sb2.append('\"');
                        sb2.append(string);
                        sb2.append('\"');
                    }
                } else {
                    sb2.append(obj);
                }
                sb2.append(",");
            }
            sb2.setLength(sb2.length() - 1);
            sb2.append(")}");
            String string2 = sb2.toString();
            Handler handler = webView.getHandler();
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            if (Looper.myLooper() == handler.getLooper()) {
                v(webView, string2);
            } else {
                handler.post(new qv0(this, webView, string2, 0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void z() {
        switch (this.f6542a) {
            case 13:
                throw new UnsupportedOperationException();
            default:
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Constructor mo48zza() throws IllegalAccessException, InvocationTargetException {
        switch (this.f6542a) {
            case 11:
                int[] iArr = m2.f10437c;
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(p2.class).getConstructor(null);
            default:
                int[] iArr2 = m2.f10437c;
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(p2.class).getConstructor(Integer.TYPE);
                }
                return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.kc
    /* JADX INFO: renamed from: zzc, reason: collision with other method in class */
    public kc mo35zzc() {
        return new bc1(false);
    }

    public /* synthetic */ bc1(boolean z2) {
        this.f6542a = 20;
    }

    @Override // com.google.android.gms.internal.ads.h7
    public c3 zzc() {
        return new t2(-9223372036854775807L, 0L);
    }

    public bc1(mf mfVar, iw0 iw0Var) {
        this.f6542a = 23;
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        int i4 = e1.f7500a;
        try {
            return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    private final void w() {
    }

    private final void x(c3 c3Var) {
    }

    @Override // com.google.android.gms.internal.ads.f2
    public long a(long j) {
        return j;
    }

    @Override // com.google.android.gms.internal.ads.h7
    public void d(long j) {
    }
}
