package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.core.network.model.HttpRequest;
import io.github.ladysnake.pal.AbilitySource;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ep1 extends qe1 implements kt1 {
    public final int C;
    public final String D;
    public final u50 E;
    public final u50 F;
    public cm1 G;
    public HttpURLConnection H;
    public InputStream I;
    public boolean J;
    public int K;
    public long L;
    public long M;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7693f;

    public /* synthetic */ ep1(String str, int i4, int i10, boolean z2, u50 u50Var) {
        super(true);
        this.D = str;
        this.f7693f = i4;
        this.C = i10;
        this.f7692e = z2;
        this.E = u50Var;
        this.F = new u50(21);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0269  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140 A[Catch: NumberFormatException -> 0x019a, TryCatch #5 {NumberFormatException -> 0x019a, blocks: (B:62:0x013a, B:64:0x0140, B:66:0x014b), top: B:163:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x014b A[Catch: NumberFormatException -> 0x019a, TRY_LEAVE, TryCatch #5 {NumberFormatException -> 0x019a, blocks: (B:62:0x013a, B:64:0x0140, B:66:0x014b), top: B:163:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0162 A[Catch: NumberFormatException -> 0x01a3, TRY_ENTER, TryCatch #1 {NumberFormatException -> 0x01a3, blocks: (B:72:0x0162, B:75:0x019f, B:77:0x01a2), top: B:156:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01cd  */
    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws Throwable {
        ep1 ep1Var;
        HttpURLConnection httpURLConnectionP;
        boolean z2;
        long j;
        boolean z8;
        Throwable th2;
        long j10;
        Matcher matcher;
        String strGroup;
        long j11;
        String strGroup2;
        long j12;
        ep1 ep1Var2 = this;
        cm1 cm1Var2 = cm1Var;
        ep1Var2.G = cm1Var2;
        ep1Var2.M = 0L;
        ep1Var2.L = 0L;
        b(cm1Var);
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            Uri uri = cm1Var2.f6921a;
            long j13 = cm1Var2.f6923c;
            long j14 = cm1Var2.f6924d;
            URL url = new URL(uri.toString());
            long j15 = cm1Var2.f6923c;
            long j16 = cm1Var2.f6924d;
            boolean z10 = false;
            try {
                if (ep1Var2.f7692e) {
                    int i4 = 0;
                    while (true) {
                        int i10 = i4 + 1;
                        if (i4 > 20) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                            sb2.append("Too many redirects: ");
                            sb2.append(i10);
                            throw new kr1(new NoRouteToHostException(sb2.toString()), 2001, 1);
                        }
                        ep1Var = this;
                        HttpURLConnection httpURLConnectionP2 = ep1Var.p(url, j15, j16, z10, false, cm1Var2.f6922b);
                        int responseCode = httpURLConnectionP2.getResponseCode();
                        String headerField = httpURLConnectionP2.getHeaderField("Location");
                        if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                            httpURLConnectionP = httpURLConnectionP2;
                            break;
                        }
                        httpURLConnectionP2.disconnect();
                        url = ep1Var.q(url, headerField);
                        cm1Var2 = cm1Var;
                        i4 = i10;
                        z10 = false;
                    }
                } else {
                    httpURLConnectionP = ep1Var2.p(url, j15, j16, false, true, cm1Var2.f6922b);
                    ep1Var = this;
                }
                ep1Var.H = httpURLConnectionP;
                ep1Var.K = httpURLConnectionP.getResponseCode();
                httpURLConnectionP.getResponseMessage();
                int i11 = ep1Var.K;
                long jMax = -1;
                if (i11 < 200 || i11 > 299) {
                    httpURLConnectionP.getHeaderFields();
                    if (ep1Var.K == 416) {
                        String headerField2 = httpURLConnectionP.getHeaderField("Content-Range");
                        Pattern pattern = vt1.f13988a;
                        if (TextUtils.isEmpty(headerField2)) {
                            z2 = true;
                            j = -1;
                        } else {
                            Matcher matcher2 = vt1.f13989b.matcher(headerField2);
                            if (matcher2.matches()) {
                                z2 = true;
                                String strGroup3 = matcher2.group(1);
                                strGroup3.getClass();
                                j = Long.parseLong(strGroup3);
                            } else {
                                z2 = true;
                                j = -1;
                            }
                        }
                        if (j13 == j) {
                            ep1Var.J = z2;
                            g(cm1Var);
                            if (r18 != -1) {
                                return r18;
                            }
                            return 0L;
                        }
                    }
                    InputStream errorStream = httpURLConnectionP.getErrorStream();
                    try {
                        if (errorStream != null) {
                            l81.a(errorStream);
                        } else {
                            String str = zr0.f15760a;
                        }
                    } catch (IOException unused) {
                        String str2 = zr0.f15760a;
                    }
                    ep1Var.r();
                    throw new ls1(ep1Var.K, ep1Var.K == 416 ? new yk1() : null);
                }
                httpURLConnectionP.getContentType();
                if (ep1Var.K != 200 || j13 == 0) {
                    j13 = 0;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionP.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase) {
                    z8 = zEqualsIgnoreCase;
                    ep1Var.L = r18;
                } else if (r18 != -1) {
                    ep1Var.L = j14;
                    z8 = zEqualsIgnoreCase;
                } else {
                    String headerField3 = httpURLConnectionP.getHeaderField("Content-Length");
                    String headerField4 = httpURLConnectionP.getHeaderField("Content-Range");
                    Pattern pattern2 = vt1.f13988a;
                    if (TextUtils.isEmpty(headerField3)) {
                        th2 = null;
                    } else {
                        try {
                            jMax = Long.parseLong(headerField3);
                            th2 = null;
                        } catch (NumberFormatException unused2) {
                            th2 = null;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(headerField3).length() + 28);
                            sb3.append("Unexpected Content-Length [");
                            sb3.append(headerField3);
                            sb3.append("]");
                            yv0.H("HttpUtil", sb3.toString());
                        }
                        if (TextUtils.isEmpty(headerField4)) {
                            z8 = zEqualsIgnoreCase;
                        } else {
                            matcher = vt1.f13988a.matcher(headerField4);
                            if (matcher.matches()) {
                                try {
                                    strGroup = matcher.group(2);
                                    try {
                                        if (strGroup != null) {
                                            throw th2;
                                        }
                                        j11 = Long.parseLong(strGroup);
                                        strGroup2 = matcher.group(1);
                                        if (strGroup2 != null) {
                                            throw th2;
                                        }
                                        z8 = zEqualsIgnoreCase;
                                        j12 = (j11 - Long.parseLong(strGroup2)) + 1;
                                        if (jMax < 0) {
                                            jMax = j12;
                                        } else if (jMax != j12) {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(headerField3).length() + 25 + String.valueOf(headerField4).length() + 1);
                                            sb4.append("Inconsistent headers [");
                                            sb4.append(headerField3);
                                            sb4.append("] [");
                                            sb4.append(headerField4);
                                            sb4.append("]");
                                            yv0.A("HttpUtil", sb4.toString());
                                            jMax = Math.max(jMax, j12);
                                        }
                                    } catch (NumberFormatException unused3) {
                                        StringBuilder sb5 = new StringBuilder(String.valueOf(headerField4).length() + 27);
                                        sb5.append("Unexpected Content-Range [");
                                        sb5.append(headerField4);
                                        sb5.append("]");
                                        yv0.H("HttpUtil", sb5.toString());
                                    }
                                } catch (NumberFormatException unused4) {
                                    z8 = zEqualsIgnoreCase;
                                }
                            } else {
                                z8 = zEqualsIgnoreCase;
                            }
                        }
                        if (jMax != jMax) {
                            j10 = jMax - j13;
                        } else {
                            j10 = -1;
                        }
                        ep1Var.L = j10;
                    }
                    if (TextUtils.isEmpty(headerField4)) {
                        matcher = vt1.f13988a.matcher(headerField4);
                        if (matcher.matches()) {
                            strGroup = matcher.group(2);
                            if (strGroup != null) {
                                throw th2;
                            }
                            j11 = Long.parseLong(strGroup);
                            strGroup2 = matcher.group(1);
                            if (strGroup2 != null) {
                                throw th2;
                            }
                            z8 = zEqualsIgnoreCase;
                            j12 = (j11 - Long.parseLong(strGroup2)) + 1;
                            if (jMax < 0) {
                                jMax = j12;
                            } else if (jMax != j12) {
                                StringBuilder sb6 = new StringBuilder(String.valueOf(headerField3).length() + 25 + String.valueOf(headerField4).length() + 1);
                                sb6.append("Inconsistent headers [");
                                sb6.append(headerField3);
                                sb6.append("] [");
                                sb6.append(headerField4);
                                sb6.append("]");
                                yv0.A("HttpUtil", sb6.toString());
                                jMax = Math.max(jMax, j12);
                            }
                            StringBuilder sb7 = new StringBuilder(String.valueOf(headerField4).length() + 27);
                            sb7.append("Unexpected Content-Range [");
                            sb7.append(headerField4);
                            sb7.append("]");
                            yv0.H("HttpUtil", sb7.toString());
                        } else {
                            z8 = zEqualsIgnoreCase;
                        }
                    } else {
                        z8 = zEqualsIgnoreCase;
                    }
                    if (jMax != jMax) {
                        j10 = jMax - j13;
                    } else {
                        j10 = -1;
                    }
                    ep1Var.L = j10;
                }
                try {
                    ep1Var.I = httpURLConnectionP.getInputStream();
                    if (z8) {
                        ep1Var.I = new GZIPInputStream(ep1Var.I);
                    }
                    ep1Var.J = true;
                    g(cm1Var);
                    if (j13 != 0) {
                        try {
                            byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                            while (j13 > 0) {
                                int iMin = (int) Math.min(j13, 4096L);
                                InputStream inputStream = ep1Var.I;
                                String str3 = zr0.f15760a;
                                int i12 = inputStream.read(bArr, 0, iMin);
                                if (Thread.currentThread().isInterrupted()) {
                                    throw new kr1(new InterruptedIOException(), AbilitySource.FREE, 1);
                                }
                                if (i12 == -1) {
                                    throw new kr1();
                                }
                                j13 -= (long) i12;
                                ep1Var.n(i12);
                            }
                        } catch (IOException e10) {
                            ep1Var.r();
                            if (e10 instanceof kr1) {
                                throw ((kr1) e10);
                            }
                            throw new kr1(e10, AbilitySource.FREE, 1);
                        }
                    }
                    return ep1Var.L;
                } catch (IOException e11) {
                    ep1Var.r();
                    throw new kr1(e11, AbilitySource.FREE, 1);
                }
            } catch (IOException e12) {
                e = e12;
                ep1Var2 = this;
                ep1Var2.r();
                throw kr1.a(e, 1);
            }
        } catch (IOException e13) {
            e = e13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b A[Catch: IOException -> 0x001e, TRY_LEAVE, TryCatch #0 {IOException -> 0x001e, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:13:0x0020, B:16:0x002b), top: B:20:0x0004 }] */
    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws kr1 {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        try {
            long j = this.L;
            if (j != -1) {
                long j10 = j - this.M;
                if (j10 != 0) {
                    i10 = (int) Math.min(i10, j10);
                    InputStream inputStream = this.I;
                    String str = zr0.f15760a;
                    i11 = inputStream.read(bArr, i4, i10);
                    if (i11 != -1) {
                        this.M += (long) i11;
                        n(i11);
                        return i11;
                    }
                }
            } else {
                InputStream inputStream2 = this.I;
                String str2 = zr0.f15760a;
                i11 = inputStream2.read(bArr, i4, i10);
                if (i11 != -1) {
                    this.M += (long) i11;
                    n(i11);
                    return i11;
                }
            }
            return -1;
        } catch (IOException e10) {
            String str3 = zr0.f15760a;
            throw kr1.a(e10, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    public final HttpURLConnection p(URL url, long j, long j10, boolean z2, boolean z8, Map map) throws IOException {
        StringBuilder sb2;
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f7693f);
        httpURLConnection.setReadTimeout(this.C);
        HashMap map2 = new HashMap();
        map2.putAll(this.E.r());
        map2.putAll(this.F.r());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0) {
            sb2 = new StringBuilder("bytes=");
            sb2.append(j);
            sb2.append("-");
            if (j10 != -1) {
                sb2.append((j + j10) - 1);
            }
            string = sb2.toString();
        } else if (j10 == -1) {
            string = null;
        } else {
            j = 0;
            sb2 = new StringBuilder("bytes=");
            sb2.append(j);
            sb2.append("-");
            if (j10 != -1) {
                sb2.append((j + j10) - 1);
            }
            string = sb2.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str = this.D;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true != z2 ? "identity" : "gzip");
        httpURLConnection.setInstanceFollowRedirects(z8);
        httpURLConnection.setDoOutput(false);
        int i4 = cm1.f6920f;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public final URL q(URL url, String str) throws kr1 {
        if (str == null) {
            throw new kr1("Null location redirect", 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!HttpRequest.DEFAULT_SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new kr1("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), 2001, 1);
            }
            if (this.f7692e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb2 = new StringBuilder(a4.a.c(s.f0.h(40, protocol2), 1, protocol));
            sb2.append("Disallowed cross-protocol redirect (");
            sb2.append(protocol2);
            sb2.append(" to ");
            sb2.append(protocol);
            sb2.append(")");
            throw new kr1(sb2.toString(), 2001, 1);
        } catch (MalformedURLException e10) {
            throw new kr1(e10, 2001, 1);
        }
    }

    public final void r() {
        HttpURLConnection httpURLConnection = this.H;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                yv0.I("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.H;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        cm1 cm1Var = this.G;
        if (cm1Var != null) {
            return cm1Var.f6921a;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void zzd() {
        try {
            InputStream inputStream = this.I;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    String str = zr0.f15760a;
                    throw new kr1(e10, AbilitySource.FREE, 3);
                }
            }
            this.I = null;
            r();
            if (this.J) {
                this.J = false;
                o();
            }
            this.H = null;
            this.G = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            this.I = null;
            r();
            if (this.J) {
                this.J = false;
                o();
            }
            this.H = null;
            this.G = null;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1, com.google.android.gms.internal.ads.kt1
    public final Map zzj() {
        HttpURLConnection httpURLConnection = this.H;
        return httpURLConnection == null ? w71.f14129d : new so1(httpURLConnection.getHeaderFields());
    }
}
