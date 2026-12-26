package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import io.github.ladysnake.pal.AbilitySource;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m00 extends qe1 implements kt1 {
    public static final Pattern R = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    public final String C;
    public final u50 D;
    public cm1 E;
    public HttpURLConnection F;
    public final ArrayDeque G;
    public InputStream H;
    public boolean I;
    public int J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public final long P;
    public final long Q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10406f;

    public m00(String str, k00 k00Var, int i4, int i10, long j, long j10) {
        super(true);
        iz.l(true ^ TextUtils.isEmpty(str));
        this.C = str;
        this.D = new u50(21);
        this.f10405e = i4;
        this.f10406f = i10;
        this.G = new ArrayDeque();
        this.P = j;
        this.Q = j10;
        if (k00Var != null) {
            m(k00Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws kr1 {
        this.E = cm1Var;
        this.L = 0L;
        long j = cm1Var.f6923c;
        long j10 = cm1Var.f6924d;
        long jMin = this.P;
        if (j10 != -1) {
            jMin = Math.min(jMin, j10);
        }
        this.M = j;
        HttpURLConnection httpURLConnectionP = p(1, j, (jMin + j) - 1);
        this.F = httpURLConnectionP;
        String headerField = httpURLConnectionP.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
            Matcher matcher = R.matcher(headerField);
            if (matcher.find()) {
                try {
                    Long.parseLong(matcher.group(1));
                    long j11 = Long.parseLong(matcher.group(2));
                    long j12 = Long.parseLong(matcher.group(3));
                    if (j10 != -1) {
                        this.K = j10;
                        this.N = Math.max(j11, (this.M + j10) - 1);
                    } else {
                        this.K = j12 - this.M;
                        this.N = j12 - 1;
                    }
                    this.O = j11;
                    this.I = true;
                    g(cm1Var);
                    return this.K;
                } catch (NumberFormatException unused) {
                    String strJ = a4.a.j(new StringBuilder(String.valueOf(headerField).length() + 27), "Unexpected Content-Range [", headerField, "]");
                    int i4 = z7.z.f37050b;
                    a8.m.c(strJ);
                }
            }
        }
        throw new l00("Invalid content range: ".concat(String.valueOf(headerField)), AbilitySource.FREE, 1);
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws kr1 {
        if (i10 == 0) {
            return 0;
        }
        try {
            long j = this.K;
            long j10 = this.L;
            if (j - j10 == 0) {
                return -1;
            }
            long j11 = this.M + j10;
            long j12 = i10;
            long j13 = this.Q;
            long j14 = j11 + j12 + j13;
            long j15 = this.O;
            long j16 = j15 + 1;
            if (j14 > j16) {
                long j17 = this.N;
                if (j15 < j17) {
                    long jMin = Math.min(j17, Math.max(((this.P + j16) - j13) - 1, (j16 + j12) - 1));
                    p(2, j16, jMin);
                    this.O = jMin;
                    j15 = jMin;
                }
            }
            int i11 = this.H.read(bArr, i4, (int) Math.min(j12, ((j15 + 1) - this.M) - this.L));
            if (i11 == -1) {
                throw new EOFException();
            }
            this.L += (long) i11;
            n(i11);
            return i11;
        } catch (IOException e10) {
            throw new kr1(e10, AbilitySource.FREE, 2);
        }
    }

    public final HttpURLConnection p(int i4, long j, long j10) throws kr1 {
        String string = this.E.f6921a.toString();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            httpURLConnection.setConnectTimeout(this.f10405e);
            httpURLConnection.setReadTimeout(this.f10406f);
            for (Map.Entry entry : this.D.r().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 7 + String.valueOf(j10).length());
            sb2.append("bytes=");
            sb2.append(j);
            sb2.append("-");
            sb2.append(j10);
            httpURLConnection.setRequestProperty("Range", sb2.toString());
            httpURLConnection.setRequestProperty("User-Agent", this.C);
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            this.G.add(httpURLConnection);
            String string2 = this.E.f6921a.toString();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                this.J = responseCode;
                if (responseCode < 200 || responseCode > 299) {
                    httpURLConnection.getHeaderFields();
                    q();
                    int i10 = this.J;
                    throw new l00(s.f0.m(i10, "Response code: ", new StringBuilder(String.valueOf(i10).length() + 15)), AbilitySource.FREE, i4);
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (this.H != null) {
                        inputStream = new SequenceInputStream(this.H, inputStream);
                    }
                    this.H = inputStream;
                    return httpURLConnection;
                } catch (IOException e10) {
                    q();
                    throw new kr1(e10, AbilitySource.FREE, i4);
                }
            } catch (IOException e11) {
                q();
                throw new kr1("Unable to connect to ".concat(String.valueOf(string2)), e11, AbilitySource.FREE, i4);
            }
        } catch (IOException e12) {
            throw new kr1("Unable to connect to ".concat(String.valueOf(string)), e12, AbilitySource.FREE, i4);
        }
    }

    public final void q() {
        while (true) {
            ArrayDeque arrayDeque = this.G;
            if (arrayDeque.isEmpty()) {
                this.F = null;
                return;
            }
            try {
                ((HttpURLConnection) arrayDeque.remove()).disconnect();
            } catch (Exception e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Unexpected error while disconnecting", e10);
            }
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
        try {
            InputStream inputStream = this.H;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new kr1(e10, AbilitySource.FREE, 3);
                }
            }
            this.H = null;
            q();
            if (this.I) {
                this.I = false;
                o();
            }
        } catch (Throwable th2) {
            this.H = null;
            q();
            if (this.I) {
                this.I = false;
                o();
            }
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
