package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.core.network.model.HttpRequest;
import io.github.ladysnake.pal.AbilitySource;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e00 extends qe1 implements kt1 {
    public static final Pattern P = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public static final AtomicReference Q = new AtomicReference();
    public final int C;
    public final String D;
    public final u50 E;
    public HttpURLConnection F;
    public InputStream G;
    public boolean H;
    public int I;
    public long J;
    public long K;
    public long L;
    public long M;
    public int N;
    public final ConcurrentHashMap.KeySetView O;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d00 f7489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7490f;

    public e00(String str, k00 k00Var, int i4, int i10, int i11) {
        super(true);
        this.f7489e = new d00(this);
        this.O = ConcurrentHashMap.newKeySet();
        iz.l(true ^ TextUtils.isEmpty(str));
        this.D = str;
        this.E = new u50(21);
        this.f7490f = i4;
        this.C = i10;
        this.N = i11;
        if (k00Var != null) {
            m(k00Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0230  */
    /* JADX WARN: Code duplicated, block: B:91:0x025d A[Catch: IOException -> 0x003d, TryCatch #3 {IOException -> 0x003d, blocks: (B:3:0x000c, B:4:0x001e, B:6:0x0026, B:8:0x0034, B:11:0x0040, B:12:0x0058, B:14:0x005e, B:22:0x0088, B:24:0x00ab, B:26:0x00d1, B:27:0x00d6, B:40:0x010c, B:89:0x0250, B:91:0x025d, B:93:0x026e, B:96:0x0277, B:97:0x0284, B:99:0x028b, B:100:0x0292, B:101:0x0293, B:102:0x02b0), top: B:111:0x000c }] */
    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws kr1 {
        long j;
        int responseCode;
        String headerField;
        String protocol;
        int responseCode2;
        ls1 ls1Var;
        long jMax;
        long j10 = 0;
        this.M = 0L;
        this.L = 0L;
        try {
            Uri uri = cm1Var.f6921a;
            long j11 = cm1Var.f6923c;
            long j12 = cm1Var.f6924d;
            URL url = new URL(uri.toString());
            int i4 = 0;
            while (true) {
                int i10 = i4 + 1;
                long j13 = j10;
                if (i4 > 20) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                    sb2.append("Too many redirects: ");
                    sb2.append(i10);
                    throw new NoRouteToHostException(sb2.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f7489e);
                }
                httpURLConnection.setConnectTimeout(this.f7490f);
                httpURLConnection.setReadTimeout(this.C);
                for (Map.Entry entry : this.E.r().entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                if (j11 == j13) {
                    if (j12 != -1) {
                        j = j13;
                    }
                    httpURLConnection.setRequestProperty("User-Agent", this.D);
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.connect();
                    responseCode = httpURLConnection.getResponseCode();
                    if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        this.F = httpURLConnection;
                        try {
                            responseCode2 = httpURLConnection.getResponseCode();
                            this.I = responseCode2;
                            if (responseCode2 >= 200 || responseCode2 > 299) {
                                this.F.getHeaderFields();
                                p();
                                int i11 = this.I;
                                String str = zr0.f15760a;
                                ls1Var = new ls1(i11, null);
                                if (this.I == 416) {
                                    throw ls1Var;
                                }
                                ls1Var.initCause(new yk1());
                                throw ls1Var;
                            }
                            if (responseCode2 != 200 || j11 == j13) {
                                j11 = j13;
                            }
                            this.J = j11;
                            if (j12 != -1) {
                                this.K = j12;
                            } else {
                                HttpURLConnection httpURLConnection2 = this.F;
                                String headerField2 = httpURLConnection2.getHeaderField("Content-Length");
                                if (TextUtils.isEmpty(headerField2)) {
                                    jMax = -1;
                                } else {
                                    try {
                                        jMax = Long.parseLong(headerField2);
                                    } catch (NumberFormatException unused) {
                                        String strJ = a4.a.j(new StringBuilder(String.valueOf(headerField2).length() + 28), "Unexpected Content-Length [", headerField2, "]");
                                        int i12 = z7.z.f37050b;
                                        a8.m.c(strJ);
                                        jMax = -1;
                                    }
                                }
                                String headerField3 = httpURLConnection2.getHeaderField("Content-Range");
                                if (!TextUtils.isEmpty(headerField3)) {
                                    Matcher matcher = P.matcher(headerField3);
                                    if (matcher.find()) {
                                        try {
                                            long j14 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                                            if (jMax < j13) {
                                                jMax = j14;
                                            } else if (jMax != j14) {
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 25 + String.valueOf(headerField3).length() + 1);
                                                sb3.append("Inconsistent headers [");
                                                sb3.append(headerField2);
                                                sb3.append("] [");
                                                sb3.append(headerField3);
                                                sb3.append("]");
                                                String string = sb3.toString();
                                                int i13 = z7.z.f37050b;
                                                a8.m.f(string);
                                                jMax = Math.max(jMax, j14);
                                            }
                                        } catch (NumberFormatException unused2) {
                                            String strJ2 = a4.a.j(new StringBuilder(String.valueOf(headerField3).length() + 27), "Unexpected Content-Range [", headerField3, "]");
                                            int i14 = z7.z.f37050b;
                                            a8.m.c(strJ2);
                                        }
                                    }
                                }
                                this.K = jMax != -1 ? jMax - this.J : -1L;
                            }
                            try {
                                this.G = this.F.getInputStream();
                                this.H = true;
                                g(cm1Var);
                                return this.K;
                            } catch (IOException e10) {
                                p();
                                throw new kr1(e10, AbilitySource.FREE, 1);
                            }
                        } catch (IOException e11) {
                            p();
                            throw new kr1("Unable to connect to ".concat(cm1Var.f6921a.toString()), e11, AbilitySource.FREE, 1);
                        }
                    }
                    headerField = httpURLConnection.getHeaderField("Location");
                    httpURLConnection.disconnect();
                    if (headerField != null) {
                        throw new ProtocolException("Null location redirect");
                    }
                    URL url2 = new URL(url, headerField);
                    protocol = url2.getProtocol();
                    if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                    }
                    url = url2;
                    i4 = i10;
                    j10 = j13;
                } else {
                    j = j11;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 7);
                sb4.append("bytes=");
                long j15 = j;
                sb4.append(j15);
                sb4.append("-");
                String string2 = sb4.toString();
                if (j12 != -1) {
                    long j16 = (j15 + j12) - 1;
                    StringBuilder sb5 = new StringBuilder(string2.length() + String.valueOf(j16).length());
                    sb5.append(string2);
                    sb5.append(j16);
                    string2 = sb5.toString();
                }
                httpURLConnection.setRequestProperty("Range", string2);
                httpURLConnection.setRequestProperty("User-Agent", this.D);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setDoOutput(false);
                httpURLConnection.connect();
                responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 300) {
                    this.F = httpURLConnection;
                    responseCode2 = httpURLConnection.getResponseCode();
                    this.I = responseCode2;
                    if (responseCode2 >= 200) {
                    }
                    this.F.getHeaderFields();
                    p();
                    int i15 = this.I;
                    String str2 = zr0.f15760a;
                    ls1Var = new ls1(i15, null);
                    if (this.I == 416) {
                        throw ls1Var;
                    }
                    ls1Var.initCause(new yk1());
                    throw ls1Var;
                }
                headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                if (headerField != null) {
                    throw new ProtocolException("Null location redirect");
                }
                URL url3 = new URL(url, headerField);
                protocol = url3.getProtocol();
                if (!HttpRequest.DEFAULT_SCHEME.equals(protocol)) {
                    throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(protocol)));
                }
                url = url3;
                i4 = i10;
                j10 = j13;
            }
        } catch (IOException e12) {
            throw new kr1("Unable to connect to ".concat(cm1Var.f6921a.toString()), e12, AbilitySource.FREE, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: IOException -> 0x001b, TryCatch #0 {IOException -> 0x001b, blocks: (B:2:0x0000, B:23:0x0058, B:25:0x0060, B:28:0x006a, B:29:0x0070, B:31:0x0078, B:34:0x007f, B:35:0x0084, B:36:0x0085, B:5:0x000b, B:7:0x0016, B:10:0x001e, B:12:0x0026, B:15:0x003c, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:40:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: IOException -> 0x001b, TryCatch #0 {IOException -> 0x001b, blocks: (B:2:0x0000, B:23:0x0058, B:25:0x0060, B:28:0x006a, B:29:0x0070, B:31:0x0078, B:34:0x007f, B:35:0x0084, B:36:0x0085, B:5:0x000b, B:7:0x0016, B:10:0x001e, B:12:0x0026, B:15:0x003c, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:40:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: IOException -> 0x001b, TRY_LEAVE, TryCatch #0 {IOException -> 0x001b, blocks: (B:2:0x0000, B:23:0x0058, B:25:0x0060, B:28:0x006a, B:29:0x0070, B:31:0x0078, B:34:0x007f, B:35:0x0084, B:36:0x0085, B:5:0x000b, B:7:0x0016, B:10:0x001e, B:12:0x0026, B:15:0x003c, B:16:0x0046, B:17:0x004b, B:18:0x004c, B:19:0x0051, B:20:0x0052), top: B:40:0x0000 }] */
    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws kr1 {
        int i11;
        try {
            if (this.L != this.J) {
                AtomicReference atomicReference = Q;
                byte[] bArr2 = (byte[]) atomicReference.getAndSet(null);
                if (bArr2 == null) {
                    bArr2 = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                }
                while (true) {
                    long j = this.L;
                    long j10 = this.J;
                    if (j == j10) {
                        atomicReference.set(bArr2);
                        break;
                    }
                    int i12 = this.G.read(bArr2, 0, (int) Math.min(j10 - j, bArr2.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i12 == -1) {
                        throw new EOFException();
                    }
                    this.L += (long) i12;
                    n(i12);
                }
            }
            if (i10 == 0) {
                return 0;
            }
            long j11 = this.K;
            if (j11 != -1) {
                long j12 = j11 - this.M;
                if (j12 != 0) {
                    i10 = (int) Math.min(i10, j12);
                    i11 = this.G.read(bArr, i4, i10);
                    if (i11 == -1) {
                        this.M += (long) i11;
                        n(i11);
                        return i11;
                    }
                    if (this.K != -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i11 = this.G.read(bArr, i4, i10);
                if (i11 == -1) {
                    this.M += (long) i11;
                    n(i11);
                    return i11;
                }
                if (this.K != -1) {
                    throw new EOFException();
                }
            }
            return -1;
        } catch (IOException e10) {
            throw new kr1(e10, AbilitySource.FREE, 2);
        }
    }

    public final void p() {
        HttpURLConnection httpURLConnection = this.F;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (RuntimeException e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Unexpected error while disconnecting", e10);
            }
            this.F = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.F;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void zzd() {
        ConcurrentHashMap.KeySetView keySetView = this.O;
        try {
            InputStream inputStream = this.G;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new kr1(e10, AbilitySource.FREE, 3);
                }
            }
            this.G = null;
            p();
            if (this.H) {
                this.H = false;
                o();
            }
            keySetView.clear();
        } catch (Throwable th2) {
            this.G = null;
            p();
            if (this.H) {
                this.H = false;
                o();
            }
            keySetView.clear();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1, com.google.android.gms.internal.ads.kt1
    public final Map zzj() {
        HttpURLConnection httpURLConnection = this.F;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }
}
